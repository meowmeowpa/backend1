package com.example.backend1.Service;
import com.example.backend1.DBConnection;
import com.example.backend1.Homestay;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HomestayService {

    public List<Homestay> getAllHomestays() {
        List<Homestay> list = new ArrayList<>();
        String sql = "SELECT h.id, h.name, h.bedrooms, h.bathrooms, h.price, h.description, c.name AS city_name " +
                "FROM homestay h JOIN city c ON h.city_id = c.id";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Homestay h = new Homestay(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("city_name"),
                        rs.getInt("bedrooms"),
                        rs.getDouble("price"),
                        rs.getInt("bathrooms"),
                        rs.getString("description")
                );
                list.add(h);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public void displayAll() {
        List<Homestay> list = getAllHomestays();
        System.out.println("\n--- Danh sách homestay ---");
        for (Homestay h : list) {
            System.out.println(h);
        }
    }

    public void searchByCity(String cityName) {
        List<Homestay> list = getAllHomestays();
        System.out.println("\n--- Kết quả tìm kiếm ---");
        boolean found = false;
        for (Homestay h : list) {
            if (h.getCityName().equalsIgnoreCase(cityName)) {
                System.out.println(h);
                found = true;
            }
        }
        if (!found) System.out.println("Không tìm thấy homestay nào ở " + cityName);
    }
    public boolean deleteHomestay(int id) {
        String sql = "DELETE FROM homestay WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            int affected = ps.executeUpdate();
            if (affected > 0) {
                System.out.println("Xóa homestay có ID " + id + " thành công!");
                return true;
            } else {
                System.out.println("Không tìm thấy homestay có ID " + id);
                return false;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }

    }


}

