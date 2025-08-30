package com.tnsif.ShopOwner.controller;

import com.tnsif.ShopOwner.entity.ShopOwner;
import com.tnsif.ShopOwner.service.ShopOwnerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/shopowners")
public class ShopOwnerController {

    @Autowired
    private ShopOwnerService shopOwnerService;

    // CREATE
    @PostMapping
    public ShopOwner createShopOwner(@RequestBody ShopOwner shopOwner) {
        return shopOwnerService.createShopOwner(shopOwner);
    }

    // READ (All)
    @GetMapping
    public List<ShopOwner> getAllShopOwners() {
        return shopOwnerService.getAllShopOwners();
    }

    // READ (By ID)
    @GetMapping("/{id}")
    public Optional<ShopOwner> getShopOwnerById(@PathVariable("id") int id) {
        return shopOwnerService.getShopOwnerById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ShopOwner updateShopOwner(@PathVariable("id") int id, @RequestBody ShopOwner shopOwner) {
        return shopOwnerService.updateShopOwner(id, shopOwner);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteShopOwner(@PathVariable("id") int id) {
        boolean deleted = shopOwnerService.deleteShopOwner(id);
        return deleted ? "ShopOwner deleted successfully!" : "ShopOwner not found!";
    }
    
}
