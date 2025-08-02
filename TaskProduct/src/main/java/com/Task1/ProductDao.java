package com.Task1;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;

import org.springframework.stereotype.Component;

@Component
public class ProductDao {
	
	//@Autowired
	EntityManager em;
	//Parameterized Constructor for Dapendency Injection of EntityManager Bean
	public ProductDao(EntityManager em) {
		// TODO Auto-generated constructor stub
		this.em = em;
		System.out.println("Constructor Dependency of EntityManager");
	}
	
	public void saveProduct(Product p) {
		EntityTransaction et = em.getTransaction();
		et.begin();
		em.persist(p);
		et.commit();
	}
	
	public void selectAllProduct() {
		EntityTransaction et = em.getTransaction();
		
		Query query = em.createQuery("select product from Product product");
		List<Product> li = query.getResultList();
		System.out.println(li);
		
		for(Product p : li) {
			System.out.println(p.getP_id()+" "+p.getP_name()+" "+p.getP_price());
		}
	}
	
	public void selectById(int id) {
		EntityTransaction et = em.getTransaction();

		Product p = em.find(Product.class, id);
		System.out.println(p.getP_id()+" "+p.getP_name()+" "+p.getP_price());
		
	}
	
	public void deleteById(int id) {
		EntityTransaction et = em.getTransaction();
		
		et.begin();
		Product p = em.find(Product.class, id);
		em.remove(p);
		et.commit();
	}
	
	public void updateById(int id, String name, double price, Product p) {
		EntityTransaction et = em.getTransaction();
		
		et.begin();
		em.find(Product.class, id);
		p.setP_name(name);
		p.setP_price(price);
		em.merge(p);
		et.commit();
	}
}
