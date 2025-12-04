package com.baithi.service.impl;
import com.baithi.exception.BusinessException;
import com.baithi.model.User;
import com.baithi.repository.UserRepository;
import com.baithi.repository.impl.UserRepositoryImpl;
import com.baithi.service.UserService;

import java.util.List;

public class UserServiceImpl implements UserService {
    private UserRepository userRepository = new UserRepositoryImpl();
   //sử lý logic đăng nhập ở đây
    @Override
    public boolean login(String email, String password) {
        // Kiểm tra input trống
        if (email == null || email.trim().isEmpty()) {
            throw new BusinessException("Bạn chưa nhập email!");
        }
        if (password == null || password.trim().isEmpty()) {
            throw new BusinessException("Bạn chưa nhập mật khẩu!");
        }

        // Kiểm tra email tồn tại
        User user = userRepository.getUserByEmail(email);
        if (user == null) {
            throw new BusinessException("Email không tồn tại!");
        }

        // Kiểm tra mật khẩu đúng
        if (!user.getPassword().equals(password)) {
            throw new BusinessException("Sai mật khẩu!");
        }

        return true; // login thành công
    }


    @Override
    public User getUserByEmail(String email) {
        User user = userRepository.getUserByEmail(email);
        if (user == null) {
            throw new BusinessException("Không tìm thấy user với email: " + email);
        }
        return user;
    }

    @Override
    public List<User> getAllEmployee() {
        return userRepository.getAllEmployee();
    }

    @Override
    public List<User> getAllManager() {
        return userRepository.getAllManager();
    }
    @Override
    public User createEmployee(String fullName, String email, String proSkill, Integer projectId) {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new BusinessException("Bạn chưa nhập fullName!");
        }
        if (email == null || email.trim().isEmpty()) {
            throw new BusinessException("Bạn chưa nhập email!");
        }
        if (proSkill == null || proSkill.trim().isEmpty()) {
            throw new BusinessException("Bạn chưa nhập proSkill!");
        }
        if (projectId == null) {
            throw new BusinessException("Bạn chưa nhập projectId!");
        }
        // 2. Kiểm tra email đã tồn tại
        if (userRepository.getUserByEmail(email) != null) {
            throw new BusinessException("Email đã tồn tại!");
        }
        return ((UserRepositoryImpl) userRepository)
                .createEmployee(fullName, email, proSkill, projectId);
    }

    @Override
    public List<User> getEmployeesByProjectId(Integer projectId) {
        // 1. Kiểm tra projectId hợp lệ
        if (projectId == null) {
            throw new BusinessException("Bạn chưa nhập projectId!");
        }

        // 2. Gọi repository để lấy danh sách Employee theo projectId
        List<User> employees = ((UserRepositoryImpl) userRepository)
                .getEmployeesByProjectId(projectId);

        // 3. Kiểm tra danh sách rỗng
        if (employees.isEmpty()) {
            System.out.println("Không có Employee nào thuộc projectId = " + projectId);
        }

        // 4. Trả về danh sách
        return employees;
    }

}
