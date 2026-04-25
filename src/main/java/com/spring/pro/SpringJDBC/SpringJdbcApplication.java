package com.spring.pro.SpringJDBC;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.spring.pro.SpringJDBC.model.Product;
import com.spring.pro.SpringJDBC.service.ProductService;

@SpringBootApplication
public class SpringJdbcApplication {

	public static void main(String[] args) {
		ApplicationContext ctx= SpringApplication.run(SpringJdbcApplication.class, args);
		
		Product p=ctx.getBean(Product.class);
		
		p.setProductId(104);
		p.setName("Laptop");
		p.setPrice(50000);
		
		ProductService service = ctx.getBean(ProductService.class);
		service.addProduct(p);
		
		List<Product> products =service.getProducts();
		System.out.println(products);
	}

}
