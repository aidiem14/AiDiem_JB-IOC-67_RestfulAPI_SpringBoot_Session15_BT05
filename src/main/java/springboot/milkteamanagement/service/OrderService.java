package springboot.milkteamanagement.service;

import springboot.milkteamanagement.model.dto.request.OrderRequest;
import springboot.milkteamanagement.model.dto.response.OrderResponse;

import java.util.List;

public interface OrderService {
    OrderResponse createOrder(OrderRequest request, String email);
    List<OrderResponse> getMyOrderHistory(String email);
    List<OrderResponse> getAllOrders();
    OrderResponse updateOrderStatus(Long orderId, String status);
}
