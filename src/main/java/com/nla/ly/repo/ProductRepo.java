package com.nla.ly.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nla.ly.modal.Product;

public interface ProductRepo extends JpaRepository<Product, Long>{

}
