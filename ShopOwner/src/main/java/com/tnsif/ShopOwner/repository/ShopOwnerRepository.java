package com.tnsif.ShopOwner.repository;

import com.tnsif.ShopOwner.entity.ShopOwner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShopOwnerRepository extends JpaRepository<ShopOwner, Integer> {
   
}
