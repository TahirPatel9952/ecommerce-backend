package com.ecommerce.product.service;

import com.ecommerce.product.entity.PriceTier;
import com.ecommerce.product.repository.PriceTierRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

/**
 * Price tier service
 * Calculates pricing based on quantity tiers for wholesalers
 */
@Service
@RequiredArgsConstructor
public class PriceTierService {
    
    private final PriceTierRepository priceTierRepository;
    
    /**
     * Get applicable price for a given quantity
     * Returns the price from the highest matching tier
     */
    public Optional<BigDecimal> getPriceForQuantity(Long variantId, Integer quantity) {
        return priceTierRepository.findApplicableTier(variantId, quantity)
                .map(PriceTier::getUnitPrice);
    }
}

