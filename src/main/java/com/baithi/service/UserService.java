package com.baithi.service;

import com.baithi.model.User;

import java.util.List;

public interface UserService {
    boolean login(String email, String password);

    User getUserByEmail(String email);

    List<User> getAllEmployee();

    List<User> getAllManager();

    User createEmployee(String fullName, String email, String proSkill, Integer projectId);

    List<User> getEmployeesByProjectId(Integer projectId);
}
