package com.codewithmohammad.store.specifications;

import com.codewithmohammad.store.entities.Address;
import org.springframework.data.jpa.domain.Specification;

/**
 * Specifications for Address entity queries using JpaSpecificationExecutor
 * Specifications provide a type-safe way to build dynamic queries
 */
public class AddressSpecifications {
    
    // Specification to find addresses by city
    public static Specification<Address> hasCity(String city) {
        return (root, query, criteriaBuilder) -> {
            if (city == null || city.isEmpty()) {
                return criteriaBuilder.conjunction(); // Returns true (no filter)
            }
            return criteriaBuilder.equal(root.get("city"), city);
        };
    }
    
    // Specification to find addresses by state
    public static Specification<Address> hasState(String state) {
        return (root, query, criteriaBuilder) -> {
            if (state == null || state.isEmpty()) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.equal(root.get("state"), state);
        };
    }
    
    // Specification to find addresses by zipcode
    public static Specification<Address> hasZipcode(String zipcode) {
        return (root, query, criteriaBuilder) -> {
            if (zipcode == null || zipcode.isEmpty()) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.equal(root.get("zipcode"), zipcode);
        };
    }
    
    // Specification to find addresses where street contains a value
    public static Specification<Address> streetContains(String streetName) {
        return (root, query, criteriaBuilder) -> {
            if (streetName == null || streetName.isEmpty()) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.like(
                criteriaBuilder.lower(root.get("street")), 
                "%" + streetName.toLowerCase() + "%"
            );
        };
    }
    
    // Specification to find addresses in multiple cities
    public static Specification<Address> cityIn(String... cities) {
        return (root, query, criteriaBuilder) -> {
            if (cities == null || cities.length == 0) {
                return criteriaBuilder.conjunction();
            }
            return root.get("city").in((Object[]) cities);
        };
    }
    
    // Specification to find addresses in multiple states
    public static Specification<Address> stateIn(String... states) {
        return (root, query, criteriaBuilder) -> {
            if (states == null || states.length == 0) {
                return criteriaBuilder.conjunction();
            }
            return root.get("state").in((Object[]) states);
        };
    }
    
    // Specification to find addresses by user ID
    public static Specification<Address> belongsToUser(Long userId) {
        return (root, query, criteriaBuilder) -> {
            if (userId == null) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.equal(root.get("user").get("id"), userId);
        };
    }
    
    // Specification to find addresses where city starts with a prefix
    public static Specification<Address> cityStartsWith(String prefix) {
        return (root, query, criteriaBuilder) -> {
            if (prefix == null || prefix.isEmpty()) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.like(
                criteriaBuilder.lower(root.get("city")), 
                prefix.toLowerCase() + "%"
            );
        };
    }
    
    // Specification for addresses in specific zipcodes range
    public static Specification<Address> zipcodeBetween(String minZip, String maxZip) {
        return (root, query, criteriaBuilder) -> {
            if (minZip == null || maxZip == null) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.between(root.get("zipcode"), minZip, maxZip);
        };
    }
}
