package com.merchant.adapters;

import com.merchant.adapters.entities.MerchantEntity;
import com.merchant.application.MerchantRepository;
import com.merchant.domain.Merchant;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
interface SpringDataMerchantJpa extends JpaRepository<MerchantEntity, UUID> {
    Optional<MerchantEntity> findByEmail(String email);
}

@Component
@RequiredArgsConstructor
public class JpaMerchantRepository implements MerchantRepository {

    private final SpringDataMerchantJpa jpa;

    private Merchant toDomain(MerchantEntity e) {
        return Merchant.builder()
                .id(e.getId())
                .name(e.getName())
                .email(e.getEmail())
                .phone(e.getPhone())
                .active(e.isActive())
                .build();
    }

    private MerchantEntity toEntity(Merchant m) {
        return MerchantEntity.builder()
                .id(m.getId())
                .name(m.getName())
                .email(m.getEmail())
                .phone(m.getPhone())
                .active(m.isActive())
                .build();
    }

    @Override
    public Merchant save(Merchant merchant) {
        MerchantEntity saved = jpa.save(toEntity(merchant));
        return toDomain(saved);
    }

    @Override
    public Optional<Merchant> findByEmail(String email) {
        return jpa.findByEmail(email).map(this::toDomain);
    }

    @Override
    public Optional<Merchant> findById(UUID id) {
        return jpa.findById(id).map(this::toDomain);
    }
}
