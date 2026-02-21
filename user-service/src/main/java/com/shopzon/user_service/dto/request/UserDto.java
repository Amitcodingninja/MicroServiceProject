package com.shopzon.user_service.dto.request;

import com.shopzon.user_service.dto.response.AddressResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDto {
    private Long id;
    private String email;
    private String firstName;
    private String lastName;
    private String phone;
    private Set<String > roles;
    private  Boolean isActive;
    private List<AddressResponse> addresses;
    private LocalDateTime createdAt;
}
