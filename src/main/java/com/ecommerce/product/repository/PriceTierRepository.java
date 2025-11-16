package com.ecommerce.product.repository;

import com.ecommerce.product.entity.PriceTier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PriceTierRepository extends JpaRepository<PriceTier, Long> {
    
    List<PriceTier> findByProductVariantIdAndIsActiveTrueOrderByMinQtyAsc(Long productVariantId);
    
    @Query("SELECT pt FROM PriceTier pt WHERE pt.productVariant.id = :variantId " +
           "AND pt.isActive = true AND pt.minQty <= :quantity " +
           "AND (pt.maxQty IS NULL OR pt.maxQty >= :quantity) " +
           "ORDER BY pt.minQty DESC")
    Optional<PriceTier> findApplicableTier(@Param("variantId") Long variantId, @Param("quantity") Integer quantity);
}

