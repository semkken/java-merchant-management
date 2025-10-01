package com.merchant.application;

import com.merchant.domain.Merchant;
import com.merchant.domain.exceptions.InvalidMerchantDataException;
import com.merchant.domain.exceptions.MerchantAlreadyExistsException;
import lombok.RequiredArgsConstructor;

import java.util.Objects;
import java.util.UUID;

@RequiredArgsConstructor
public class CreateMerchantUseCase {

    private final MerchantRepository repository;

    public CreateMerchantResponse execute(CreateMerchantRequest request) {
        validate(request);

        repository.findByEmail(request.getEmail())
                  .ifPresent(m -> { throw new MerchantAlreadyExistsException("Email already registered"); });

        Merchant merchant = Merchant.builder()
                .id(UUID.randomUUID())
                .name(request.getName().trim())
                .email(request.getEmail().trim().toLowerCase())
                .phone(request.getPhone())
                .active(true)
                .build();

        Merchant saved = repository.save(merchant);

        return CreateMerchantResponse.builder()
                .id(saved.getId())
                .name(saved.getName())
                .email(saved.getEmail())
                .phone(saved.getPhone())
                .active(saved.isActive())
                .build();
    }

    private void validate(CreateMerchantRequest req) {
        if (req == null) throw new InvalidMerchantDataException("Request is null");
        if (isBlank(req.getName())) throw new InvalidMerchantDataException("Name is required");
        if (isBlank(req.getEmail()) || !req.getEmail().contains("@"))
            throw new InvalidMerchantDataException("Valid email is required");
        if (isBlank(req.getPhone())) throw new InvalidMerchantDataException("Phone is required");
    }

    private boolean isBlank(String s) { return s == null || s.trim().isEmpty(); }
}
