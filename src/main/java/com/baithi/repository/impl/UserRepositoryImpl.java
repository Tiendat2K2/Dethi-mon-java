package com.baithi.repository.impl;
import com.baithi.model.Employee;
import com.baithi.model.Manager;
import com.baithi.model.User;
import com.baithi.repository.UserRepository;
import com.baithi.utils.JdbcUtis;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
public class UserRepositoryImpl implements UserRepository {
    @Override
    public Boolean login(String email, String password) {
        String sql = "SELECT * FROM `User` WHERE email = ? AND password = ?";
        try (Connection connection = JdbcUtis.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException | IOException e) {
            throw new RuntimeException("Lỗi khi đăng nhập: " + e.getMessage(), e);
        }
    }
    @Override
    public User getUserByEmail(String email) {
        String sql = "SELECT * FROM `User` WHERE email = ?";
        try (Connection connection = JdbcUtis.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToUser(rs);
                }
            }
        } catch (SQLException | IOException e) {
            throw new RuntimeException("Lỗi khi lấy user theo email: " + e.getMessage(), e);
        }
        return null;
    }
    @Override
    public List<User> getAllEmployee() {
        String sql = "SELECT * FROM `User` WHERE role = 'EMPLOYEE'";
        List<User> employees = new ArrayList<>();
        try (Connection connection = JdbcUtis.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                employees.add(mapResultSetToUser(rs));
            }
        } catch (SQLException | IOException e) {
            throw new RuntimeException("Lỗi khi lấy danh sách Employee: " + e.getMessage(), e);
        }

        return employees;
    }
    @Override
    public List<User> getAllManager() {
        String sql = "SELECT * FROM `User` WHERE role = 'MANAGER'";
        List<User> manager = new ArrayList<>();
        try (Connection connection = JdbcUtis.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                manager.add(mapResultSetToUser(rs));
            }
        } catch (SQLException | IOException e) {
            throw new RuntimeException("Lỗi khi lấy danh sách Employee: " + e.getMessage(), e);
        }
        return manager;
    }
    @Override
    public User createEmployee(String fullName, String email, String proSkill, Integer projectId) {
        String sql = "INSERT INTO `User` (full_name, email, password, role, pro_skill, project_id) VALUES (?, ?, ?, 'EMPLOYEE', ?, ?)";
        String defaultPassword = "123456"; // mật khẩu mặc định
        try (Connection connection = JdbcUtis.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, fullName);
            ps.setString(2, email);
            ps.setString(3, defaultPassword);
            ps.setString(4, proSkill);
            ps.setInt(5, projectId);
            int rows = ps.executeUpdate();
            if (rows == 0) {
                throw new RuntimeException("Tạo Employee thất bại!");
            }
            // Lấy ID tự tăng
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    Employee employee = new Employee();
                    employee.setId(id);
                    employee.setFullName(fullName);
                    employee.setEmail(email);
                    employee.setPassword(defaultPassword);
                    employee.setProSkill(proSkill);
                    employee.setProjectId(projectId);
                    employee.setRole("EMPLOYEE");
                    return employee;
                } else {
                    throw new RuntimeException("Không lấy được ID sau khi tạo Employee!");
                }
            }
        } catch (SQLException | IOException e) {
            throw new RuntimeException("Lỗi khi tạo Employee: " + e.getMessage(), e);
        }
    }
    @Override
    public List<User> getEmployeesByProjectId(Integer projectId) {
        List<User> employees = new ArrayList<>();
        String sql = "SELECT * FROM `User` WHERE role = 'EMPLOYEE' AND project_id = ?";
        try (Connection connection = JdbcUtis.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, projectId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    employees.add(mapResultSetToUser(rs));
                }
            }

        } catch (SQLException | IOException e) {
            throw new RuntimeException("Lỗi khi lấy danh sách Employee theo projectId: " + e.getMessage(), e);
        }

        return employees;
    }
    // Map ResultSet sang User (Employee hoặc Manager)
    private User mapResultSetToUser(ResultSet rs) throws SQLException {
        String role = rs.getString("role");
        if ("EMPLOYEE".equalsIgnoreCase(role)) {
            Employee e = new Employee();
            e.setId(rs.getInt("id"));
            e.setFullName(rs.getString("full_name"));
            e.setEmail(rs.getString("email"));
            e.setPassword(rs.getString("password"));
            e.setProSkill(rs.getString("pro_skill"));
            e.setProjectId(rs.getInt("project_id"));
            e.setRole(role);
            return e;
        } else if ("MANAGER".equalsIgnoreCase(role)) {
            Manager m = new Manager();
            m.setId(rs.getInt("id"));
            m.setFullName(rs.getString("full_name"));
            m.setEmail(rs.getString("email"));
            m.setPassword(rs.getString("password"));
            m.setProjectId(rs.getInt("project_id"));
            m.setExpInYear(rs.getInt("exp_in_year"));
            m.setRole(role);
            return m;
        } else {
            User u = new User(); // fallback nếu role lạ
            u.setId(rs.getInt("id"));
            u.setFullName(rs.getString("full_name"));
            u.setEmail(rs.getString("email"));
            u.setPassword(rs.getString("password"));
            u.setProjectId(rs.getInt("project_id"));
            u.setRole(role);
            return u;
        }
    }
}
