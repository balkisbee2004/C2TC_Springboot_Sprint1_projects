package com.tnsif.ShopOwner.service;

import com.tnsif.ShopOwner.entity.ShopOwner;
import com.tnsif.ShopOwner.repository.ShopOwnerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ShopOwnerService {

    @Autowired
    private ShopOwnerRepository shopOwnerRepository;

    // CREATE
    public ShopOwner createShopOwner(ShopOwner shopOwner) {
        return shopOwnerRepository.save(shopOwner);
    }

    // READ (All)
    public List<ShopOwner> getAllShopOwners() {
        return shopOwnerRepository.findAll();
    }

    // READ (By ID)
    public Optional<ShopOwner> getShopOwnerById(int id) {
        return shopOwnerRepository.findById(id);
    }

    // UPDATE
    public ShopOwner updateShopOwner(int id, ShopOwner shopOwnerDetails) {
        Optional<ShopOwner> optionalOwner = shopOwnerRepository.findById(id);
        if (optionalOwner.isPresent()) {
            ShopOwner existingOwner = optionalOwner.get();
            existingOwner.setOwnerName(shopOwnerDetails.getOwnerName());
            existingOwner.setEmail(shopOwnerDetails.getEmail());
            existingOwner.setPhoneNumber(shopOwnerDetails.getPhoneNumber());
            existingOwner.setShopName(shopOwnerDetails.getShopName());
            existingOwner.setShopAddress(shopOwnerDetails.getShopAddress());
            existingOwner.setCity(shopOwnerDetails.getCity());
            existingOwner.setState(shopOwnerDetails.getState());
            existingOwner.setCountry(shopOwnerDetails.getCountry());
            return shopOwnerRepository.save(existingOwner);
        } else {
            return null; // or throw custom exception
        }
    }

    // DELETE
    public boolean deleteShopOwner(int id) {
        if (shopOwnerRepository.existsById(id)) {
            shopOwnerRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
}
