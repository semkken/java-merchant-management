package com.merchant.application;

import lombok.*;
import java.util.UUID;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CreateMerchantResponse {
    private UUID id;
    private String name;
    private String email;
    private String phone;
    private boolean active;
}
