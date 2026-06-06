package springboot.milkteamanagement.service.impl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import springboot.milkteamanagement.model.dto.request.OrderRequest;
import springboot.milkteamanagement.model.dto.response.OrderItemResponse;
import springboot.milkteamanagement.model.dto.response.OrderResponse;
import springboot.milkteamanagement.model.entity.Order;
import springboot.milkteamanagement.model.entity.OrderItem;
import springboot.milkteamanagement.model.entity.Product;
import springboot.milkteamanagement.model.entity.User;
import springboot.milkteamanagement.repository.OrderItemRepository;
import springboot.milkteamanagement.repository.OrderRepository;
import springboot.milkteamanagement.repository.ProductRepository;
import springboot.milkteamanagement.repository.UserRepository;
import springboot.milkteamanagement.service.OrderService;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public OrderServiceImpl(OrderRepository orderRepository, OrderItemRepository orderItemRepository,
                            UserRepository userRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    @Override
    @Transactional
    public OrderResponse createOrder(OrderRequest request, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy thông tin tài khoản"));
        Order order = Order.builder()
                .user(user)
                .createdDate(LocalDateTime.now())
                .status("PENDING")
                .totalMoney(BigDecimal.ZERO)
                .build();
        Order savedOrder = orderRepository.save(order);

        BigDecimal finalTotal = BigDecimal.ZERO;
        List<OrderItemResponse> itemResponses = new ArrayList<>();

        for (var itemReq : request.getItems()) {
            Product product = productRepository.findById(itemReq.getProductId())
                    .orElseThrow(() -> new RuntimeException("Sản phẩm ID " + itemReq.getProductId() + " không tồn tại"));

            BigDecimal priceBuy = product.getPrice();
            BigDecimal subTotal = priceBuy.multiply(BigDecimal.valueOf(itemReq.getQuantity()));
            finalTotal = finalTotal.add(subTotal);

            OrderItem orderItem = OrderItem.builder()
                    .order(savedOrder)
                    .product(product)
                    .quantity(itemReq.getQuantity())
                    .priceBuy(priceBuy)
                    .build();
            orderItemRepository.save(orderItem);

            itemResponses.add(OrderItemResponse.builder()
                    .productId(product.getId())
                    .productName(product.getName())
                    .quantity(itemReq.getQuantity())
                    .priceBuy(priceBuy)
                    .build());
        }

        savedOrder.setTotalMoney(finalTotal);
        orderRepository.save(savedOrder);

        return convertToResponse(savedOrder, itemResponses);
    }

    @Override
    public List<OrderResponse> getMyOrderHistory(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Tài khoản không tồn tại"));

        return orderRepository.findByUserOrderByCreatedDateDesc(user).stream()
                .map(this::mapToOrderResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(this::mapToOrderResponse)
                .collect(Collectors.toList());
    }

    @Override
    public OrderResponse updateOrderStatus(Long orderId, String status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy đơn hàng"));
        order.setStatus(status);
        return mapToOrderResponse(orderRepository.save(order));
    }

    private OrderResponse mapToOrderResponse(Order order) {
        List<OrderItemResponse> items = orderItemRepository.findByOrder(order).stream()
                .map(item -> OrderItemResponse.builder()
                        .productId(item.getProduct().getId())
                        .productName(item.getProduct().getName())
                        .quantity(item.getQuantity())
                        .priceBuy(item.getPriceBuy())
                        .build())
                .collect(Collectors.toList());
        return convertToResponse(order, items);
    }

    private OrderResponse convertToResponse(Order order, List<OrderItemResponse> items) {
        return OrderResponse.builder()
                .orderId(order.getId())
                .customerEmail(order.getUser().getEmail())
                .createdDate(order.getCreatedDate())
                .status(order.getStatus())
                .totalMoney(order.getTotalMoney())
                .items(items)
                .build();
    }
}
