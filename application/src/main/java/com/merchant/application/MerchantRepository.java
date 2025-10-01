package com.merchant.application;

import com.merchant.domain.Merchant;
import java.util.Optional;
import java.util.UUID;

public interface MerchantRepository {
    Merchant save(Merchant merchant);
    Optional<Merchant> findByEmail(String email);
    Optional<Merchant> findById(UUID id);
}
