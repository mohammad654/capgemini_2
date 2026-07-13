package com.codewithmohammad.store.service;

import com.codewithmohammad.store.repositories.AddressRepository;
import com.codewithmohammad.store.repositories.ProfileRepository;
import com.codewithmohammad.store.repositories.UserRepository;

import jakarta.transaction.Transactional;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
@Transactional

public class UserService {
    private UserRepository userRepository;
    private ProfileRepository profileRepository;
    private AddressRepository addressRepository;

    public void showUsers() {
        System.out.println("===========================================================");
        userRepository.findAll().forEach(user -> {
            System.out.println("User: " + user.getName());
            System.out.println("Addresses: " + user.getAddress().size());
            System.out.println("Tags: " + user.getTags().size());
            System.out.println("Favorite Products: " + user.getFavoriteProducts().size());
            System.out.println("Profile: " + (user.getProfile() != null ? "Exists" : "Not Exists"));
            System.out.println("-------------------------------------------------------");
        }); 
        System.out.println("===========================================================");
    }
    public void showProfiles() {
        System.out.println("===========================================================");
        profileRepository.findAll().forEach(profile -> {
            System.out.println("Profile Bio: " + profile.getBio());
            System.out.println("User Name: " + profile.getUser().getName());
            System.out.println("-------------------------------------------------------");
        }); 
        System.out.println("===========================================================");
    }  
 
    
    public void showAddresses   () {
        System.out.println("===========================================================");
        addressRepository.findAll().forEach(address -> {
            System.out.println("Address: " + address.getStreet() + ", " + address.getCity());
            System.out.println("User Name: " + address.getUser().getName());
            System.out.println("-------------------------------------------------------");
        }); 
        System.out.println("===========================================================");
    }

    public void updateUserName(Long id, String newName) {
        userRepository.updateUserNameById(newName, id);
    }
    @Transactional
    public void getUserById(Long id) {
        var user = userRepository.findById(id).orElseThrow();
        System.out.println("User: " + user.getName());
    }
    public void getUserIdAndName(Long id) {
        var user = userRepository.findById(id).orElseThrow();
        System.out.println("User ID: " + user.getId() + ", Name: " + user.getName());
    }

    public void findUserByEmail(String email) {
        var userOpt = userRepository.findUserByEmail(email);
        if (userOpt.isPresent()) {
            var user = userOpt.get();
            System.out.println("User: " + user.getName());
            System.out.println("Addresses: " + user.getAddress().size());
            System.out.println("Tags: " + user.getTags().size());
            System.out.println("Favorite Products: " + user.getFavoriteProducts().size());
            System.out.println("Profile: " + (user.getProfile() != null ? "Exists" : "Not Exists"));
        } else {
            System.out.println("User not found with email: " + email);
        }
    }
    public void fetchUserOneQuery() {
        userRepository.findAll().forEach(user -> {
            System.out.println("User: " + user.getName());
            System.out.println("Addresses: " + user.getAddress().size());
        });
    }
        
    @Transactional
    public void showRelatedEntities() {
        System.out.println("===========================================================");
        userRepository.findAll().forEach(user -> {
            System.out.println("User: " + user.getName());
            System.out.println("Addresses: " + user.getAddress().size());
            System.out.println("Tags: " + user.getTags().size());
            System.out.println("Favorite Products: " + user.getFavoriteProducts().size());
            System.out.println("Profile: " + (user.getProfile() != null ? "Exists" : "Not Exists"));
            System.out.println("-------------------------------------------------------");
        }); 
        System.out.println("===========================================================");

    }
}
