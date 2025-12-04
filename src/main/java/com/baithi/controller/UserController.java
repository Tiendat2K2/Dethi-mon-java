package com.baithi.controller;
import com.baithi.model.User;
import com.baithi.service.UserService;
import com.baithi.service.impl.UserServiceImpl;
import java.util.List;
public class UserController {
    UserService userService = new UserServiceImpl();
    public boolean login(String email, String password) {
        return userService.login(email, password);
    }
    public User getUserByEmail(String email) {
        return userService.getUserByEmail(email);
    }
    public List<User> getEmployeesByProjectId(Integer projectId){
        return userService.getEmployeesByProjectId(projectId);
    }
    public List<User> getAllEmployee() {
        return userService.getAllEmployee();
    }

    public List<User> getAllManager() {
        return userService.getAllManager();
    }

    public User createEmployee(String fullName, String email, String proSkill, Integer projectId) {
        return userService.createEmployee(fullName, email, proSkill, projectId);
    }
}
