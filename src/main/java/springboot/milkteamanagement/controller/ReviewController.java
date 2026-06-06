package springboot.milkteamanagement.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import springboot.milkteamanagement.model.dto.request.ReviewRequest;
import springboot.milkteamanagement.model.dto.response.ReviewResponse;
import springboot.milkteamanagement.service.ReviewService;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ReviewController {
    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @PostMapping("/reviews")
    @ResponseStatus(HttpStatus.CREATED)
    public ReviewResponse createReview(@RequestBody ReviewRequest request, Principal principal) {
        return reviewService.addReview(request, principal.getName());
    }

    @GetMapping("/products/{id}/reviews")
    public List<ReviewResponse> getProductReviews(@PathVariable Long id) {
        return reviewService.getReviewsByProduct(id);
    }
}
