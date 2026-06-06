package springboot.milkteamanagement.service;

import springboot.milkteamanagement.model.dto.request.ReviewRequest;
import springboot.milkteamanagement.model.dto.response.ReviewResponse;

import java.util.List;

public interface ReviewService {
    ReviewResponse addReview(ReviewRequest request, String email);
    List<ReviewResponse> getReviewsByProduct(Long productId);
}
