package com.spring.pro.SpringJDBC.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.pro.SpringJDBC.model.Product;
import com.spring.pro.SpringJDBC.repo.ProductRepo;

@Service
public class ProductService {
	
	private ProductRepo repo;

	public void addProduct(Product p) {
		// TODO Auto-generated method stub
		repo.save(p);
		System.out.println("Product added");
	}

	public ProductRepo getRepo() {
		return repo;
	}

	@Autowired
	public void setRepo(ProductRepo repo) {
		this.repo = repo;
	}

	public List<Product> getProducts() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

}
