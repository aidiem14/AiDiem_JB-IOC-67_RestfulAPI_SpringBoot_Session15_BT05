package springboot.milkteamanagement.model.dto.response;

import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReviewResponse {
    private Long id;
    private String customerEmail;
    private String productName;
    private Integer rating;
    private String comment;
    private LocalDateTime createdDate;
}
