package com.ShoppingCartManagementSystem;

public class ShoppingCartMain {

	public static void main(String[] args) {
	
		ShoppingCart cart = new ShoppingCart();
		
		Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Mobile", 20000);
        Product p3 = new Product(103, "Headphones", 2000);
        
        cart.addProduct(p1, 2);
        cart.addProduct(p2, 1);
        cart.addProduct(p3, 3);
        
        System.out.println("Shopping Cart:");

        cart.displayCart();

        System.out.println("Grand Total: " + cart.calculateTotal());

        cart.removeProduct(102);

        System.out.println("After Removing Mobile:");

        cart.displayCart();

	}

}
