package com.baithi.utils;
import java.util.Scanner;
public class ScannerUtis {
    private static final Scanner scanner = new Scanner(System.in);
    public static int inputInt(String message) {
        int number;
        while (true) {
            try {
                System.out.print(message + ": ");
                number = Integer.parseInt(scanner.nextLine().trim());
                return number;
            } catch (NumberFormatException e) {
                System.out.println("Bạn phải nhập một số nguyên. Vui lòng thử lại!");
            }
        }
    }
    public static String inputFullName(String message) {
        String input;
        while (true) {
            System.out.print(message + ": ");
            input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            } else {
                System.out.println("FullName không được để trống!");
            }
        }
    }
    public static String inputEmail(String message) {
        String input;
        while (true) {
            System.out.print(message + ": ");
            input = scanner.nextLine().trim();
            if (!input.isEmpty() && input.contains("@")) {
                return input;
            } else {
                System.out.println("Email không hợp lệ. Phải chứa ký tự '@'. Vui lòng thử lại!");
            }
        }
    }
    public static String inputProSkill(String message) {
        String input;
        while (true) {
            System.out.print(message + ": ");
            input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            } else {
                System.out.println("ProSkill không được để trống!");
            }
        }
    }
    public static String inputPassword(String message) {
        String input;
        while (true) {
            System.out.print(message + ": ");
            input = scanner.nextLine().trim();
            if (input.length() >= 6 && input.length() <= 12) {
                return input;
            } else {
                System.out.println("Password phải từ 6 đến 12 ký tự. Vui lòng thử lại!");
            }
        }
    }
    public static int inputProjectId(String message) {
        return inputInt(message);
    }
}
