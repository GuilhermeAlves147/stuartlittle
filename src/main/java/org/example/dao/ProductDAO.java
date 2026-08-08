package org.example.dao;

import org.example.connection.Conexao;
import org.example.model.Product;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProductDAO {

    public void registerProduct(Product product) throws SQLException {
        String sql = "INSERT INTO products (name,value,quantity) VALUES (?,?,?)";

        PreparedStatement ps = null;

        try {
            ps = Conexao.getConnection().prepareStatement(sql);
            ps.setString(1, product.getName());
            ps.setDouble(2, product.getValue());
            ps.setInt(3, product.getQuantity());

            ps.execute();
            ps.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public ArrayList<Product> listProducts(){
        ArrayList<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products";

        PreparedStatement ps = null;

        try {
            ps = Conexao.getConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {

                Product product = new Product(
                        rs.getString("name"),
                        rs.getDouble("value"),
                        rs.getInt("quantity"),
                        rs.getInt("id")
                );

                products.add(product);
            }

            ps.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return products;
    }
    public Product find(int id){
        String sql = "SELECT * FROM products WHERE id = ?";
        PreparedStatement ps = null;
        try {
            ps = Conexao.getConnection().prepareStatement(sql);

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                return new Product(
                        rs.getString("name"),
                        rs.getDouble("value"),
                        rs.getInt("quantity"),
                        rs.getInt("id")
                );
            }
            ps.close();
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }
    public void delete(int id){
        String sql = "DELETE FROM products WHERE id = ?";

        PreparedStatement ps = null;
        try {
            ps=Conexao.getConnection().prepareStatement(sql);

            ps.setInt(1,id);
            ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public void update(int id, int quantity){
        String sql = "UPDATE products SET quantity = quantity + ? WHERE id = ?";

        PreparedStatement ps = null;
        try {
            ps=Conexao.getConnection().prepareStatement(sql);

            ps.setInt(1,quantity);
            ps.setInt(2,id);
            ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
