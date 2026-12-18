package com.ShoppingCartManagementSystem;

import java.util.HashMap;
import java.util.Map;

public class ShoppingCart 
{
	 private HashMap<Integer, CartItem> cart = new HashMap<>();
	 
	 public void addProduct(Product product, int quantity)
	 {
		 int id = product.getProductId();
		 
		 if(cart.containsKey(id))
		 {
			 CartItem item = cart.get(id);
			 
			 item.setQuantity(item.getQuantity() + quantity);
		 }
		 else
		 {
			 cart.put(id, new CartItem(product, quantity));
		 }
	 }
	 
	 public void displayCart()
	 {
		 for(Map.Entry<Integer, CartItem> entry : cart.entrySet())
		 {
			 CartItem item = entry.getValue();
			 
			 System.out.println( item.getProduct().getProductName()
		                + " Quantity: " + item.getQuantity()
		                + " Total: " + item.getTotalPrice());
		 }
	 }
	 
		public double calculateTotal() {

			double total = 0;

			for (CartItem item : cart.values()) {

				total += item.getTotalPrice();
			}

			return total;
		}

		public void removeProduct(int productId) {
			cart.remove(productId);
		}
}
