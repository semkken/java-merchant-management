package com.merchant.adapters;

import com.merchant.application.CreateMerchantRequest;
import com.merchant.application.CreateMerchantResponse;
import com.merchant.application.CreateMerchantUseCase;
import com.merchant.application.MerchantRepository;
import com.merchant.domain.exceptions.MerchantAlreadyExistsException;
import com.merchant.domain.exceptions.InvalidMerchantDataException;
import com.merchant.domain.exceptions.MerchantNotFoundException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/merchants")
@Tag(name = "Merchants")
@RequiredArgsConstructor
public class MerchantController {

    private final MerchantRepository repository;

    @PostMapping
    @Operation(summary = "Create merchant")
    public ResponseEntity<?> create(@RequestBody CreateMerchantRequest req) {
        try {
            CreateMerchantUseCase useCase = new CreateMerchantUseCase(repository);
            CreateMerchantResponse res = useCase.execute(req);
            return ResponseEntity.status(HttpStatus.CREATED).body(res);
        } catch (InvalidMerchantDataException | MerchantAlreadyExistsException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Unexpected error");
        }
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get merchant by id")
    public ResponseEntity<?> get(@PathVariable UUID id) {
        return repository.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body("Merchant not found"));
    }
}
