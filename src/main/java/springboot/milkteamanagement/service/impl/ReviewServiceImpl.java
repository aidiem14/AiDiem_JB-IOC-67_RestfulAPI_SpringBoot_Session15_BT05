package springboot.milkteamanagement.service.impl;

import org.springframework.stereotype.Service;
import springboot.milkteamanagement.model.dto.request.ReviewRequest;
import springboot.milkteamanagement.model.dto.response.ReviewResponse;
import springboot.milkteamanagement.model.entity.Order;
import springboot.milkteamanagement.model.entity.Product;
import springboot.milkteamanagement.model.entity.Review;
import springboot.milkteamanagement.model.entity.User;
import springboot.milkteamanagement.repository.*;
import springboot.milkteamanagement.service.ReviewService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;

    public ReviewServiceImpl(ReviewRepository reviewRepository, UserRepository userRepository,
                             ProductRepository productRepository, OrderRepository orderRepository,
                             OrderItemRepository orderItemRepository) {
        this.reviewRepository = reviewRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
    }

    @Override
    public ReviewResponse addReview(ReviewRequest request, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Tài khoản không tồn tại."));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại."));

        List<Order> userOrders = orderRepository.findByUserOrderByCreatedDateDesc(user);
        boolean hasBought = userOrders.stream()
                .anyMatch(order -> orderItemRepository.findByOrder(order).stream()
                        .anyMatch(item -> item.getProduct().getId().equals(request.getProductId())));

        if (!hasBought) {
            throw new RuntimeException("Lỗi: Bạn không thể đánh giá sản phẩm khi chưa mua hàng!");
        }

        Review review = Review.builder()
                .user(user)
                .product(product)
                .rating(request.getRating())
                .comment(request.getComment())
                .createdDate(LocalDateTime.now())
                .build();

        return mapToResponse(reviewRepository.save(review));
    }

    @Override
    public List<ReviewResponse> getReviewsByProduct(Long productId) {
        return reviewRepository.findByProductIdOrderByCreatedDateDesc(productId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private ReviewResponse mapToResponse(Review review) {
        return ReviewResponse.builder()
                .id(review.getId())
                .customerEmail(review.getUser().getEmail())
                .productName(review.getProduct().getName())
                .rating(review.getRating())
                .comment(review.getComment())
                .createdDate(review.getCreatedDate())
                .build();
    }
}
