package com.merchant.application;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CreateMerchantRequest {
    private String name;
    private String email;
    private String phone;
}
