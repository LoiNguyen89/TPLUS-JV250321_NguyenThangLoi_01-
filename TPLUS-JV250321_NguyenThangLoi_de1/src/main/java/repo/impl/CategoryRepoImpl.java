package repo.impl;

import entity.Category;
import repo.CategoryRepo;
import util.ConnectionDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoryRepoImpl implements CategoryRepo {

    private Category mapResultSetToCategory(ResultSet rs) throws SQLException {
        return new Category(
                rs.getInt("category_id"),
                rs.getString("category_name"),
                rs.getString("description"),
                rs.getBoolean("status")
        );
    }

    @Override
    public List<Category> getAll() {
        List<Category> list = new ArrayList<>();
        try (Connection conn = ConnectionDB.openConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_getAllCategory()}");
             ResultSet rs = cs.executeQuery()) {

            while (rs.next()) {
                list.add(mapResultSetToCategory(rs));
            }

        } catch (SQLException e) {
            System.out.println("Lỗi khi lấy danh sách category: " + e.getMessage());
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean add(Category category) {
        try (Connection conn = ConnectionDB.openConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_addCategory(?,?)}")) {

            cs.setString(1, category.getCategoryName());
            cs.setString(2, category.getDescription());
            return cs.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Lỗi khi thêm category: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Category getById(int id) {
        Category category = null;
        try (Connection conn = ConnectionDB.openConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_getCategoryById(?)}")) {

            cs.setInt(1, id);
            try (ResultSet rs = cs.executeQuery()) {
                if (rs.next()) {
                    category = mapResultSetToCategory(rs);
                }
            }

        } catch (SQLException e) {
            System.out.println("Lỗi khi lấy category theo ID: " + e.getMessage());
            e.printStackTrace();
        }
        return category;
    }

    @Override
    public void update(Category category) {
        try (Connection conn = ConnectionDB.openConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_updateCategory(?,?,?,?)}")) {

            cs.setInt(1, category.getCategoryId());
            cs.setString(2, category.getCategoryName());
            cs.setString(3, category.getDescription());
            cs.setBoolean(4, category.isStatus());
            cs.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Lỗi khi cập nhật category: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public List<Category> search(String keyword) {
        List<Category> list = new ArrayList<>();
        try (Connection conn = ConnectionDB.openConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_searchCategory(?)}")) {

            cs.setString(1, keyword);
            try (ResultSet rs = cs.executeQuery()) {
                while (rs.next()) {
                    list.add(mapResultSetToCategory(rs));
                }
            }

        } catch (SQLException e) {
            System.out.println("Lỗi khi tìm kiếm category: " + e.getMessage());
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void delete(int id) {
        try (Connection conn = ConnectionDB.openConnection();
             CallableStatement cs = conn.prepareCall("{CALL sp_deleteCategory(?)}")) {

            cs.setInt(1, id);
            cs.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Lỗi khi xóa category: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
