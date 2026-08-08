package service;
import org.example.model.Product;

import java.util.*;
public class CartService {
    private double totalValue = 0.0;
    private int itemQuantity= 0;
    private ArrayList<Product> cartProducts = new ArrayList<>();

    public int getItemQuantity() {
        return itemQuantity;
    }

    public void setItemQuantity(int itemQuantity) {
        this.itemQuantity = itemQuantity;
    }

    public Double getTotalValue() {
        return totalValue;
    }

    public void setTotalValue(Double totalValue) {
        this.totalValue = totalValue;
    }
    public Product find(int id){
        for(Product product : cartProducts){
            if(id == product.getId()){
                return product;
            }
        }
        return null;
    }
    public void register(Product product){
        cartProducts.add(product);
        itemQuantity++;
        totalValue+=product.getValue();
    }
    public void delete(Product product){
        if(cartProducts.remove(product)) {
            itemQuantity--;
            totalValue-=product.getValue();
        }
    }
    public ArrayList<Product> list(){
        return cartProducts;
    }
}
