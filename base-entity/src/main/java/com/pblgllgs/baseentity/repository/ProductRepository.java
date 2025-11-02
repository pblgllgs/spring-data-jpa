package com.pblgllgs.baseentity.repository;

import com.pblgllgs.baseentity.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {
}
