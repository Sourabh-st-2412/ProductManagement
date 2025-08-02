package com.Task1;

import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext ioc = new AnnotationConfigApplicationContext(ConfigurationClass.class);
		
		Product p = ioc.getBean(Product.class);
		ProductDao dao = ioc.getBean(ProductDao.class);

		
//		p.setP_id(104);
//		p.setP_name("Pencil");
//		p.setP_price(2500);	
		
		
		//Insert (persist)
//		dao.saveProduct(p);

		//DisplayAll (jpql)
//		dao.selectAllProduct();
		
		//Find Query (find)
//		dao.selectById(101);
		
		//Update Query (merge)
//		Product updateP = p;
//		updateP.setP_id(103);
//		updateP.setP_name("Pendrive");
//		updateP.setP_price(2000);
//		dao.updateById(103, "Pendrive", 900, p);
		
		//Delete Query (remove)
//		dao.deleteById(103);
		
		
		System.out.println("Select an Operation to Perform on Product Table : ");
		Scanner sc = new Scanner(System.in);
		int choice;

		do {
		    System.out.println("\n===== Product Management Menu =====");
		    System.out.println("Press 1 : To Insert Product");
		    System.out.println("Press 2 : To Update Product");
		    System.out.println("Press 3 : To Display All Products");
		    System.out.println("Press 4 : To Display Product by ID");
		    System.out.println("Press 5 : To Delete Product by ID");
		    System.out.println("Press 0 : To Exit");
		    System.out.print("Enter your choice: ");
		    choice = sc.nextInt();

		    switch (choice) {
		        case 1: {
		            System.out.println("You have Selected Insert Operation");
		            System.out.print("Enter the Id no: ");
		            p.setP_id(sc.nextInt());
		            System.out.print("Enter the Product Name: ");
		            p.setP_name(sc.next());
		            System.out.print("Enter the Product Price: ");
		            p.setP_price(sc.nextDouble());
		            dao.saveProduct(p); // Assuming there's a method to insert
		            break;
		        }
		        
		        case 2: {
		            System.out.println("You have Selected Update Operation");
		            System.out.print("Enter the Id no: ");
		            int id = sc.nextInt();
		            System.out.print("Enter Name to be Updated: ");
		            String name = sc.next();
		            System.out.print("Enter the Price to be set: ");
		            double price = sc.nextDouble();
		            dao.updateById(id, name, price, p);
		            break;
		        }
		        
		        case 3: {
		            System.out.println("You have Selected to Display All Records");
		            dao.selectAllProduct();
		            break;
		        }
		        
		        case 4: {
		            System.out.println("You have Selected to Display Record by ID");
		            System.out.print("Enter the Id no: ");
		            int id = sc.nextInt();
		            dao.selectById(id);
		            break;
		        }
		        
		        case 5: {
		            System.out.println("You have Selected to Delete Record by ID");
		            System.out.print("Enter the Id no: ");
		            int id = sc.nextInt();
		            dao.deleteById(id);
		            break;
		        }
		        
		        case 0: {
		            System.out.println("Exiting the program...");
		            break;
		        }
		        
		        default:
		            System.out.println("You have entered an invalid choice.");
		    }

		} while (choice != 0);
	}

}
