package com.rs.cmsbe.persistence.specification;

import com.rs.cmsbe.persistence.entity.CustomerOrder;
import com.rs.cmsbe.persistence.entity.MenuItem;
import com.rs.cmsbe.persistence.entity.OrderItem;
import org.springframework.data.jpa.domain.Specification;

import java.time.OffsetDateTime;

public class FilterSpecification {

    public static Specification<MenuItem> search(String name,
                                                 String description,
                                                 Integer priceEurCentsFrom,
                                                 Integer priceEurCentsTo,
                                                 boolean activeOnly) {
        return (root, query, criteriaBuilder) -> {
            var predicates = criteriaBuilder.conjunction();

            if (name != null && !name.isEmpty()) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.like(criteriaBuilder.lower(root.get("name")), "%" + name.toLowerCase() + "%"));
            }

            if (description != null && !description.isEmpty()) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.like(criteriaBuilder.lower(root.get("description")), "%" + description.toLowerCase() + "%"));
            }

            if (priceEurCentsFrom != null) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.greaterThanOrEqualTo(root.get("priceEurCents"), priceEurCentsFrom));
            }
            if (priceEurCentsTo != null) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.lessThanOrEqualTo(root.get("priceEurCents"), priceEurCentsTo));
            }

            if (activeOnly) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.isTrue(root.get("active")));
            }
            // Exclude deleted items
            predicates = criteriaBuilder.and(predicates,
                    criteriaBuilder.isFalse(root.get("deleted")));

            return predicates;
        };
    }

    public static Specification<CustomerOrder> search(String customerName,
                                                      String customerEmail,
                                                      String customerPhoneNumber,
                                                      OffsetDateTime createdAtFrom,
                                                      OffsetDateTime createdAtTo,
                                                      String deliveryAddress,
                                                      String specialInstructions,
                                                      Integer totalPriceEurCentsFrom,
                                                      Integer totalPriceEurCentsTo,
                                                      Boolean finished) {
        return (root, query, criteriaBuilder) -> {
            var predicates = criteriaBuilder.conjunction();
            if (customerName != null && !customerName.isEmpty()) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.like(criteriaBuilder.lower(root.get("customerName")), "%" + customerName.toLowerCase() + "%"));
            }
            if (customerEmail != null && !customerEmail.isEmpty()) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.like(criteriaBuilder.lower(root.get("customerEmail")), "%" + customerEmail.toLowerCase() + "%"));
            }
            if (customerPhoneNumber != null && !customerPhoneNumber.isEmpty()) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.like(criteriaBuilder.lower(root.get("customerPhoneNumber")), "%" + customerPhoneNumber.toLowerCase() + "%"));
            }
            if (createdAtFrom != null) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.greaterThanOrEqualTo(root.get("createdAt"), createdAtFrom));
            }
            if (createdAtTo != null) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.lessThanOrEqualTo(root.get("createdAt"), createdAtTo));
            }
            if (deliveryAddress != null && !deliveryAddress.isEmpty()) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.like(criteriaBuilder.lower(root.get("deliveryAddress")), "%" + deliveryAddress.toLowerCase() + "%"));
            }
            if (specialInstructions != null && !specialInstructions.isEmpty()) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.like(criteriaBuilder.lower(root.get("specialInstructions")), "%" + specialInstructions.toLowerCase() + "%"));
            }
            if (totalPriceEurCentsFrom != null) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.greaterThanOrEqualTo(root.get("totalPriceEurCents"), totalPriceEurCentsFrom));
            }
            if (totalPriceEurCentsTo != null) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.lessThanOrEqualTo(root.get("totalPriceEurCents"), totalPriceEurCentsTo));
            }
            if (finished != null) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.equal(root.get("finished"), finished));
            }
            return predicates;
        };
    }

    public static Specification<OrderItem> search(String productName, Integer quantityFrom, Integer quantityTo) {
        return (root, query, criteriaBuilder) -> {
            var predicates = criteriaBuilder.conjunction();
            if (productName != null && !productName.isEmpty()) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.like(criteriaBuilder.lower(root.get("productName")), "%" + productName.toLowerCase() + "%"));
            }

            if (quantityFrom != null) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.greaterThanOrEqualTo(root.get("quantity"), quantityFrom));
            }
            if (quantityTo != null) {
                predicates = criteriaBuilder.and(predicates,
                        criteriaBuilder.lessThanOrEqualTo(root.get("quantity"), quantityTo));
            }

            return predicates;
        };
    }
}
