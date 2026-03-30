package dao;

import domain.DiscountProduct;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DiscountProductDAO {

    private Connection getConnection() throws SQLException {
        return new DbConnectionBuilder().getConnection();
    }

    public List<DiscountProduct> findAll() {
        List<DiscountProduct> list = new ArrayList<>();

        String sql = """
                SELECT dp.*,
                       p.name_product,
                       dt.discount_type_name,
                       ds.discount_status_name
                FROM discount_product dp
                JOIN product p ON dp.product_id = p.product_id
                JOIN discount_type dt ON dp.discount_type_id = dt.discount_type_id
                JOIN discount_status ds ON dp.discount_status_id = ds.discount_status_id
                """;

        try (Connection conn = getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                DiscountProduct d = new DiscountProduct();

                d.setDiscountProductId(rs.getInt("discount_product_id"));
                d.setProductId(rs.getInt("product_id"));
                d.setDiscountTypeId(rs.getInt("discount_type_id"));
                d.setDiscountStatusId(rs.getInt("discount_status_id"));
                d.setStartDate(rs.getDate("start_date"));
                d.setFinishDate(rs.getDate("finish_date"));

           
                d.setProductName(rs.getString("name_product"));
                d.setDiscountTypeName(rs.getString("discount_type_name"));
                d.setDiscountStatusName(rs.getString("discount_status_name"));

                list.add(d);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public void insert(DiscountProduct d) {
        String sql = "INSERT INTO discount_product(product_id, discount_type_id, discount_status_id, start_date, finish_date) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, d.getProductId());
            ps.setInt(2, d.getDiscountTypeId());
            ps.setInt(3, d.getDiscountStatusId());
            ps.setDate(4, d.getStartDate());
            ps.setDate(5, d.getFinishDate());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM discount_product WHERE discount_product_id=?")) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public DiscountProduct findById(int id) {
        DiscountProduct d = null;

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM discount_product WHERE discount_product_id=?")) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                d = new DiscountProduct();
                d.setDiscountProductId(rs.getInt("discount_product_id"));
                d.setProductId(rs.getInt("product_id"));
                d.setDiscountTypeId(rs.getInt("discount_type_id"));
                d.setDiscountStatusId(rs.getInt("discount_status_id"));
                d.setStartDate(rs.getDate("start_date"));
                d.setFinishDate(rs.getDate("finish_date"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return d;
    }

    public void update(DiscountProduct d) {
        String sql = "UPDATE discount_product SET product_id=?, discount_type_id=?, discount_status_id=?, start_date=?, finish_date=? WHERE discount_product_id=?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, d.getProductId());
            ps.setInt(2, d.getDiscountTypeId());
            ps.setInt(3, d.getDiscountStatusId());
            ps.setDate(4, d.getStartDate());
            ps.setDate(5, d.getFinishDate());
            ps.setInt(6, d.getDiscountProductId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}