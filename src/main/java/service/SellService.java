package service;
import org.example.dao.ProductDAO;
import org.example.model.Product;

import java.sql.SQLException;
import java.util.*;

public class SellService {
    private ProductDAO productDAO = new ProductDAO();
    private ArrayList<Product> products = new ArrayList<>();


    public void register(Product product){
        try {
            productDAO.registerProduct(product);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public ArrayList<Product> list(){
        ArrayList<Product> products = productDAO.listProducts();
        return products;
    }
    public Product find(int id){
        if(productDAO.find(id)==null){
            return null;
        }
        return productDAO.find(id);
    }
    public void delete(int id){
        productDAO.delete(id);
    }
    public void update(int id, int quantity){
        productDAO.update(id,quantity);
    }
}
