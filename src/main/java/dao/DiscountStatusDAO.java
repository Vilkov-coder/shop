package dao;

import domain.DiscountStatus;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DiscountStatusDAO {

    private Connection getConnection() throws SQLException {
        return new DbConnectionBuilder().getConnection();
    }

    public List<DiscountStatus> findAll() {
        List<DiscountStatus> list = new ArrayList<>();

        try (Connection conn = getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM discount_status")) {

            while (rs.next()) {
                DiscountStatus d = new DiscountStatus();
                d.setDiscountStatusId(rs.getInt("discount_status_id"));
                d.setDiscountStatusName(rs.getString("discount_status_name"));

                list.add(d);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public void insert(DiscountStatus d) {
        String sql = "INSERT INTO discount_status(discount_status_name) VALUES (?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, d.getDiscountStatusName());
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM discount_status WHERE discount_status_id=?")) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public DiscountStatus findById(int id) {
        DiscountStatus d = null;

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM discount_status WHERE discount_status_id=?")) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                d = new DiscountStatus();
                d.setDiscountStatusId(rs.getInt("discount_status_id"));
                d.setDiscountStatusName(rs.getString("discount_status_name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return d;
    }

    public void update(DiscountStatus d) {
        String sql = "UPDATE discount_status SET discount_status_name=? WHERE discount_status_id=?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, d.getDiscountStatusName());
            ps.setInt(2, d.getDiscountStatusId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}