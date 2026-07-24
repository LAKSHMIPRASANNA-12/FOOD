package com.tap.model;

import java.util.HashMap;
import java.util.Map;

public class Cart {

	Map<Integer,CartItem> items;

	public Cart() {
		
 items	=	new HashMap<Integer,CartItem>();
		
		
	}

	public Map<Integer, CartItem> getItems() {
		return items;
	}

	public void addItem(CartItem cartItem) {
		int menuId=cartItem.getMenuId();
	if(items.containsKey(menuId)) {
		CartItem existingCartItem=items.get(menuId);
		existingCartItem.setQty(existingCartItem.getQty());
	}else {
		items.put(menuId, cartItem);
	}
		
	}

	public void updateItem(int menuId, int quantity) {
		// TODO Auto-generated method stub
		if(items.containsKey(menuId)) {
			CartItem cartItem=items.get(menuId);
			if(quantity<1) {
				items.remove(menuId);
			}
			else {
			cartItem.setQty(quantity);
			items.put(menuId, cartItem);
			}
		}
	}

	

	public void removeItem(int menuId) {
		// TODO Auto-generated method stub
		   items.remove(menuId);
	}
	
	
}
