package com.codewithmohammad.store;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.codewithmohammad.store.service.AddressService;
import com.codewithmohammad.store.service.ProductService;
import com.codewithmohammad.store.service.TagService;
import com.codewithmohammad.store.service.UserService;

@SpringBootApplication
public class StoreApplication {

    public static void main(String[] args) {
        var context = SpringApplication.run(StoreApplication.class, args);

        var service = context.getBean(UserService.class);
        // service.showUsers();
        // service.showProfiles();
        // service.showAddresses();
        // service.updateUserName(1L, "Mohammad TEST");
   
        // service.getUserById(1L);
        // service.getUserIdAndName(1L);
        // service.findUserByEmail("test@example.com");
        // service.fetchUserOneQuery();
        // service.showRelatedEntities();
        // var productService = context.getBean(ProductService.class);
        
        // // Using stored procedure
        // productService.showProductsByPriceRange(50.0, 150.0);
        
        // // Query by Example demonstrations
        // productService.findProductsByNameExample("Laptop");
        // productService.demonstrateQBEMatchers();
        
        // // Criteria Query demonstrations for Tags
        // var tagService = context.getBean(TagService.class);
        // tagService.findAllTagsUsingCriteria();
        // tagService.findTagsByNameContains("Member");
        // tagService.findTagByExactName("Premium Member");
        // tagService.findTagsWithOrConditions("Premium", "VIP");
        // tagService.findTagsOrderedByName();
        // tagService.findTagsDynamic("Tech", 2, 8);
        // tagService.countTagsUsingCriteria();
        // tagService.findTagsWithPagination(0, 3);
        
        // // JpaSpecificationExecutor demonstrations for Addresses
        // var addressService = context.getBean(AddressService.class);
        // addressService.findAllAddresses();
        // addressService.findAddressesByCity("New York");
        // addressService.findAddressesByState("CA");
        // addressService.findAddressesByStreetContains("Main");
        // addressService.findAddressesWithMultipleConditions("Houston", "TX");
        // addressService.findAddressesInMultipleCities("New York", "Los Angeles", "Chicago");
        // addressService.findAddressesByUserId(1L);
        // addressService.findAddressesSorted("city");
        // addressService.findAddressesWithPagination(0, 5);
        // addressService.dynamicSearch("Phoenix", "AZ", null);
        // addressService.findAddressesInStates("TX", "CA", "NY");
        // addressService.complexSearch("San", "CA", "TX");

        System.out.println("Application Started Successfully!");

    }


}