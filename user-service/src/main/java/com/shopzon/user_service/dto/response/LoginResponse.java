package com.shopzon.user_service.dto.response;

import com.shopzon.user_service.dto.request.UserDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponse {
    private String accessToken;
    private String refreshToken;
    @Builder.Default
    private String tokenType = "Bearer";

    private Long expiresIn; // Token expiration time in milliseconds
    private UserDto userDto;
}
