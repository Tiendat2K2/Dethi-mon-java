package com.baithi.frontend;
import com.baithi.controller.UserController;
import com.baithi.model.User;
import com.baithi.utils.ScannerUtis;
import java.util.List;
public class Program {

    public static void menu(UserController userController,User currentUser) {
        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Xem Employee theo projectId");
            System.out.println("2. Xem danh sách Employee");
            if (!"EMPLOYEE".equalsIgnoreCase(currentUser.getRole())) {
                System.out.println("3. Xem danh sách Manager");
                System.out.println("4. Tạo mới Employee");
            }
            System.out.println("5. Thoát chương trình");

            int choice = ScannerUtis.inputInt("Chọn chức năng");
            switch (choice) {
                case 1:
                    int projectId = ScannerUtis.inputProjectId("Nhập projectId");
                    try {
                        List<User> employeesByProject = userController.getEmployeesByProjectId(projectId);
                        if (employeesByProject.isEmpty()) {
                            System.out.println("Không có Employee nào trong projectId " + projectId);
                        } else {
                            employeesByProject.forEach(System.out::println);
                        }
                    } catch (Exception e) {
                        System.out.println("Lỗi: " + e.getMessage());
                    }
                    break;

                case 2:
                    try {
                        List<User> allEmployees = userController.getAllEmployee();
                        if (allEmployees.isEmpty()) {
                            System.out.println("Chưa có Employee nào.");
                        } else {
                            allEmployees.forEach(System.out::println);
                        }
                    } catch (Exception e) {
                        System.out.println("Lỗi: " + e.getMessage());
                    }
                    break;

                case 3:
                    try {
                        List<User> allManagers = userController.getAllManager();
                        if (allManagers.isEmpty()) {
                            System.out.println("Chưa có Manager nào.");
                        } else {
                            allManagers.forEach(System.out::println);
                        }
                    } catch (Exception e) {
                        System.out.println("Lỗi: " + e.getMessage());
                    }
                    break;

                case 4:
                    try {
                        String fullName = ScannerUtis.inputFullName("Nhập fullName");
                        String email = ScannerUtis.inputEmail("Nhập email");
                        String proSkill = ScannerUtis.inputProSkill("Nhập proSkill");
                        int projId = ScannerUtis.inputProjectId("Nhập projectId");
                        User newEmployee = userController.createEmployee(fullName, email, proSkill, projId);
                        System.out.println("Tạo Employee thành công: " + newEmployee);
                    } catch (Exception e) {
                        System.out.println("Lỗi khi tạo Employee: " + e.getMessage());
                    }
                    break;
                case 5:
                    System.out.println("Thoát chương trình.");
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng thử lại.");
            }
        }
    }
    public static void login(UserController userController) {
        String email = ScannerUtis.inputEmail("Nhập email");
        String password = ScannerUtis.inputPassword("Nhập password");
        try {
            boolean isLogin = userController.login(email, password);
            if (isLogin) {
                System.out.println("Đăng nhập thành công!");
                User currentUser = userController.getUserByEmail(email);
                menu(userController, currentUser);
            }
        } catch (Exception e) {
            System.out.println("Đăng nhập thất bại: " + e.getMessage());
        }
    }
    public static void main(String[] args) {
        UserController userController = new UserController();
        login(userController);
    }
}
