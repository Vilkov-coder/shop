package dao;

import domain.DiscountType;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DiscountTypeDAO {

    private Connection getConnection() throws SQLException {
        return new DbConnectionBuilder().getConnection();
    }

    public List<DiscountType> findAll() {
        List<DiscountType> list = new ArrayList<>();

        try (Connection conn = getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM discount_type")) {

            while (rs.next()) {
                DiscountType d = new DiscountType();
                d.setDiscountTypeId(rs.getInt("discount_type_id"));
                d.setDiscountTypeName(rs.getString("discount_type_name"));
                d.setDiscountPercent(rs.getInt("discount_percent"));
                d.setDescription(rs.getString("description"));

                list.add(d);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public void insert(DiscountType d) {
        String sql = "INSERT INTO discount_type(discount_type_name, discount_percent, description) VALUES (?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, d.getDiscountTypeName());
            ps.setInt(2, d.getDiscountPercent());
            ps.setString(3, d.getDescription());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM discount_type WHERE discount_type_id=?")) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public DiscountType findById(int id) {
        DiscountType d = null;

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM discount_type WHERE discount_type_id=?")) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                d = new DiscountType();
                d.setDiscountTypeId(rs.getInt("discount_type_id"));
                d.setDiscountTypeName(rs.getString("discount_type_name"));
                d.setDiscountPercent(rs.getInt("discount_percent"));
                d.setDescription(rs.getString("description"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return d;
    }

    public void update(DiscountType d) {
        String sql = "UPDATE discount_type SET discount_type_name=?, discount_percent=?, description=? WHERE discount_type_id=?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, d.getDiscountTypeName());
            ps.setInt(2, d.getDiscountPercent());
            ps.setString(3, d.getDescription());
            ps.setInt(4, d.getDiscountTypeId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}