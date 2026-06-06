package springboot.milkteamanagement.model.dto.response;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponse {
    private Long orderId;
    private String customerEmail;
    private LocalDateTime createdDate;
    private String status;
    private BigDecimal totalMoney;
    private List<OrderItemResponse> items;
}
