package springboot.milkteamanagement.model.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TokenResponse {
    private String email;
    private String type;
    private String accessToken;
    private String refreshToken;
}
