package com.merchant.domain;

import lombok.*;
import java.util.UUID;

@Getter @Setter @ToString
@NoArgsConstructor @AllArgsConstructor @Builder
public class Merchant {
    private UUID id;
    private String name;
    private String email;
    private String phone;
    private boolean active;
}
