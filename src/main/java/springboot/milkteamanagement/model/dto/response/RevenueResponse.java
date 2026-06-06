package springboot.milkteamanagement.model.dto.response;

import lombok.*;
import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RevenueResponse {
    private String period;
    private BigDecimal totalRevenue;
}
