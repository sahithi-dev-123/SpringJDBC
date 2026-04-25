package com.spring.pro.SpringJDBC.repo;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.spring.pro.SpringJDBC.model.Product;

@Repository
public class ProductRepo {

	private JdbcTemplate jdbc;
	
	public JdbcTemplate getJdbc() {
		return jdbc;
	}

	@Autowired
	public void setJdbc(JdbcTemplate jdbc) {
		this.jdbc = jdbc;
	}

	public void save(Product p) {
		// TODO Auto-generated method stub
		
		String queryQ = "insert into product (productid, name, price) values (?,?,?)";
		int r=jdbc.update(queryQ, p.getProductId(), p.getName(), p.getPrice());
		
		System.out.println("Rows Affected "+r);
	}

	public List<Product> findAll() {
		// TODO Auto-generated method stub
		
		String queryQ = "select * from product";
		
		RowMapper<Product> rm= new RowMapper<Product>() {
			public Product mapRow(ResultSet rs, int rn) throws SQLException {
				Product p= new Product();
				p.setProductId(rs.getInt("productid"));
				p.setName(rs.getString("name"));
				p.setPrice(rs.getInt("price"));
				
				return p;
			}
		};
		List<Product> products = jdbc.query(queryQ, rm);
		
		return products;
		
	}
	
	
}
