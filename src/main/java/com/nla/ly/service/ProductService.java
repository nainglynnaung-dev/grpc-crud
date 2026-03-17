package com.nla.ly.service;
import org.springframework.grpc.server.service.GrpcService;

import com.nla.ly.repo.ProductRepo;

@GrpcService
public class ProductService {
	
	private final ProductRepo repo;
	
	public ProductService(ProductRepo repo) {
		this.repo=repo;
	}
	
	

}
