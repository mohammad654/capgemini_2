package com.codewithmohammad.store.service;

import com.codewithmohammad.store.entities.Address;
import com.codewithmohammad.store.repositories.AddressRepository;
import com.codewithmohammad.store.specifications.AddressSpecifications;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AddressService {
    
    private final AddressRepository addressRepository;
    
    public AddressService(AddressRepository addressRepository) {
        this.addressRepository = addressRepository;
    }
    
    // Find all addresses using Specification
    @Transactional(readOnly = true)
    public void findAllAddresses() {
        System.out.println("\n=========== JpaSpecificationExecutor: Find All Addresses ===========");
        
        List<Address> addresses = addressRepository.findAll();
        
        addresses.forEach(address -> {
            System.out.println("Address ID: " + address.getId() + 
                ", Street: " + address.getStreet() + 
                ", City: " + address.getCity() + 
                ", State: " + address.getState());
        });
        System.out.println("Total addresses: " + addresses.size());
        System.out.println("==========================================================");
    }
    
    // Find addresses by city using Specification
    @Transactional(readOnly = true)
    public void findAddressesByCity(String city) {
        System.out.println("\n=========== JpaSpecificationExecutor: Find by City '" + city + "' ===========");
        
        Specification<Address> spec = AddressSpecifications.hasCity(city);
        List<Address> addresses = addressRepository.findAll(spec);
        
        addresses.forEach(address -> {
            System.out.println("Address: " + address.getStreet() + ", " + address.getCity() + ", " + address.getState());
        });
        System.out.println("Total addresses found: " + addresses.size());
        System.out.println("==========================================================");
    }
    
    // Find addresses by state using Specification
    @Transactional(readOnly = true)
    public void findAddressesByState(String state) {
        System.out.println("\n=========== JpaSpecificationExecutor: Find by State '" + state + "' ===========");
        
        Specification<Address> spec = AddressSpecifications.hasState(state);
        List<Address> addresses = addressRepository.findAll(spec);
        
        addresses.forEach(address -> {
            System.out.println("Address: " + address.getStreet() + ", " + address.getCity() + ", " + address.getState());
        });
        System.out.println("Total addresses found: " + addresses.size());
        System.out.println("==========================================================");
    }
    
    // Find addresses where street contains a value
    @Transactional(readOnly = true)
    public void findAddressesByStreetContains(String streetName) {
        System.out.println("\n=========== JpaSpecificationExecutor: Street Contains '" + streetName + "' ===========");
        
        Specification<Address> spec = AddressSpecifications.streetContains(streetName);
        List<Address> addresses = addressRepository.findAll(spec);
        
        addresses.forEach(address -> {
            System.out.println("Address: " + address.getStreet() + ", " + address.getCity());
        });
        System.out.println("Total addresses found: " + addresses.size());
        System.out.println("==========================================================");
    }
    
    // Combine multiple specifications with AND
    @Transactional(readOnly = true)
    public void findAddressesWithMultipleConditions(String city, String state) {
        System.out.println("\n=========== JpaSpecificationExecutor: Multiple Conditions (AND) ===========");
        System.out.println("City: " + city + ", State: " + state);
        
        Specification<Address> spec = Specification
                .where(AddressSpecifications.hasCity(city))
                .and(AddressSpecifications.hasState(state));
        
        List<Address> addresses = addressRepository.findAll(spec);
        
        addresses.forEach(address -> {
            System.out.println("Address: " + address.getStreet() + ", " + address.getCity() + ", " + address.getState());
        });
        System.out.println("Total addresses found: " + addresses.size());
        System.out.println("==========================================================");
    }
    
    // Combine multiple specifications with OR
    @Transactional(readOnly = true)
    public void findAddressesInMultipleCities(String... cities) {
        System.out.println("\n=========== JpaSpecificationExecutor: Multiple Cities (OR) ===========");
        System.out.println("Cities: " + String.join(", ", cities));
        
        Specification<Address> spec = AddressSpecifications.cityIn(cities);
        List<Address> addresses = addressRepository.findAll(spec);
        
        addresses.forEach(address -> {
            System.out.println("Address: " + address.getStreet() + ", " + address.getCity() + ", " + address.getState());
        });
        System.out.println("Total addresses found: " + addresses.size());
        System.out.println("==========================================================");
    }
    
    // Find addresses by user ID
    @Transactional(readOnly = true)
    public void findAddressesByUserId(Long userId) {
        System.out.println("\n=========== JpaSpecificationExecutor: Find by User ID " + userId + " ===========");
        
        Specification<Address> spec = AddressSpecifications.belongsToUser(userId);
        List<Address> addresses = addressRepository.findAll(spec);
        
        addresses.forEach(address -> {
            System.out.println("Address: " + address.getStreet() + ", " + address.getCity() + 
                ", User ID: " + (address.getUser() != null ? address.getUser().getId() : "N/A"));
        });
        System.out.println("Total addresses found: " + addresses.size());
        System.out.println("==========================================================");
    }
    
    // Find addresses with sorting
    @Transactional(readOnly = true)
    public void findAddressesSorted(String sortBy) {
        System.out.println("\n=========== JpaSpecificationExecutor: Sorted by " + sortBy + " ===========");
        
        Sort sort = Sort.by(Sort.Direction.ASC, sortBy);
        List<Address> addresses = addressRepository.findAll(sort);
        
        addresses.forEach(address -> {
            System.out.println("Address: " + address.getStreet() + ", " + address.getCity() + ", " + address.getState());
        });
        System.out.println("Total addresses: " + addresses.size());
        System.out.println("==========================================================");
    }
    
    // Find addresses with pagination and sorting
    @Transactional(readOnly = true)
    public void findAddressesWithPagination(int pageNumber, int pageSize) {
        System.out.println("\n=========== JpaSpecificationExecutor: Pagination (Page " + pageNumber + ", Size " + pageSize + ") ===========");
        
        PageRequest pageRequest = PageRequest.of(pageNumber, pageSize, Sort.by("city"));
        Page<Address> page = addressRepository.findAll(pageRequest);
        
        page.getContent().forEach(address -> {
            System.out.println("Address: " + address.getStreet() + ", " + address.getCity() + ", " + address.getState());
        });
        
        System.out.println("Page " + page.getNumber() + " of " + page.getTotalPages());
        System.out.println("Total elements: " + page.getTotalElements());
        System.out.println("==========================================================");
    }
    
    // Dynamic search with multiple optional filters
    @Transactional(readOnly = true)
    public void dynamicSearch(String city, String state, String streetContains) {
        System.out.println("\n=========== JpaSpecificationExecutor: Dynamic Search ===========");
        System.out.println("Filters - City: " + city + ", State: " + state + ", Street contains: " + streetContains);
        
        Specification<Address> spec = Specification.where(null);
        
        if (city != null && !city.isEmpty()) {
            spec = spec.and(AddressSpecifications.hasCity(city));
        }
        
        if (state != null && !state.isEmpty()) {
            spec = spec.and(AddressSpecifications.hasState(state));
        }
        
        if (streetContains != null && !streetContains.isEmpty()) {
            spec = spec.and(AddressSpecifications.streetContains(streetContains));
        }
        
        List<Address> addresses = addressRepository.findAll(spec);
        
        addresses.forEach(address -> {
            System.out.println("Address: " + address.getStreet() + ", " + address.getCity() + ", " + address.getState());
        });
        System.out.println("Total addresses found: " + addresses.size());
        System.out.println("==========================================================");
    }
    
    // Find addresses in multiple states with sorting
    @Transactional(readOnly = true)
    public void findAddressesInStates(String... states) {
        System.out.println("\n=========== JpaSpecificationExecutor: Multiple States ===========");
        System.out.println("States: " + String.join(", ", states));
        
        Specification<Address> spec = AddressSpecifications.stateIn(states);
        Sort sort = Sort.by(Sort.Direction.ASC, "state", "city");
        List<Address> addresses = addressRepository.findAll(spec, sort);
        
        addresses.forEach(address -> {
            System.out.println("Address: " + address.getCity() + ", " + address.getState() + " - " + address.getStreet());
        });
        System.out.println("Total addresses found: " + addresses.size());
        System.out.println("==========================================================");
    }
    
    // Complex specification - Cities starting with prefix in specific states
    @Transactional(readOnly = true)
    public void complexSearch(String cityPrefix, String... states) {
        System.out.println("\n=========== JpaSpecificationExecutor: Complex Search ===========");
        System.out.println("City starts with: " + cityPrefix + ", States: " + String.join(", ", states));
        
        Specification<Address> spec = Specification
                .where(AddressSpecifications.cityStartsWith(cityPrefix))
                .and(AddressSpecifications.stateIn(states));
        
        List<Address> addresses = addressRepository.findAll(spec);
        
        addresses.forEach(address -> {
            System.out.println("Address: " + address.getStreet() + ", " + address.getCity() + ", " + address.getState());
        });
        System.out.println("Total addresses found: " + addresses.size());
        System.out.println("==========================================================");
    }
}
