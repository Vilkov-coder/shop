package dao;

import domain.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    private Connection getConnection() throws SQLException {
        return new DbConnectionBuilder().getConnection();
    }

    public List<Product> findAll() {
        List<Product> list = new ArrayList<>();

        try (Connection conn = getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM product")) {

            while (rs.next()) {
                Product p = new Product();
                p.setProductId(rs.getInt("product_id"));
                p.setNameProduct(rs.getString("name_product"));
                p.setTrademark(rs.getString("trademark"));
                p.setCount(rs.getInt("count"));
                p.setCost(rs.getDouble("cost"));

                list.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public void insert(Product p) {
        String sql = "INSERT INTO product(name_product, trademark, count, cost) VALUES (?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNameProduct());
            ps.setString(2, p.getTrademark());
            ps.setInt(3, p.getCount());
            ps.setDouble(4, p.getCost());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM product WHERE product_id=?")) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Product findById(int id) {
        Product p = null;

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM product WHERE product_id=?")) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                p = new Product();
                p.setProductId(rs.getInt("product_id"));
                p.setNameProduct(rs.getString("name_product"));
                p.setTrademark(rs.getString("trademark"));
                p.setCount(rs.getInt("count"));
                p.setCost(rs.getDouble("cost"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return p;
    }

    public void update(Product p) {
        String sql = "UPDATE product SET name_product=?, trademark=?, count=?, cost=? WHERE product_id=?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNameProduct());
            ps.setString(2, p.getTrademark());
            ps.setInt(3, p.getCount());
            ps.setDouble(4, p.getCost());
            ps.setInt(5, p.getProductId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}