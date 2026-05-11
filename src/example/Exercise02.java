package example;

import java.util.Scanner;

public class Exercise02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String fullName = "";
        String email = "";
        String phone = "";
        String password = "";

        while (true){
            System.out.println("\n*************** QUẢN LÝ NGƯỜI DÙNG ***************");
            System.out.println("1. Nhập thông tin người dùng");
            System.out.println("2. Chuẩn hóa họ tên");
            System.out.println("3. Kiểm tra email hợp lệ");
            System.out.println("4. Kiểm tra số điện thoại hợp lệ");
            System.out.println("5. Kiểm tra mật khẩu hợp lệ");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            int choice = Integer.parseInt(scanner.nextLine());
            System.out.println();

            switch (choice) {
                case 1:
                    System.out.print("Nhập họ tên: ");
                    fullName = scanner.nextLine();

                    System.out.print("Nhập email: ");
                    email = scanner.nextLine();

                    System.out.print("Nhập số điện thoại: ");
                    phone = scanner.nextLine();

                    System.out.print("Nhập mật khẩu: ");
                    password = scanner.nextLine();
                    break;

                case 2:
                    if (fullName.isEmpty()) {
                        System.out.println("Chưa có dữ liệu họ tên.");
                    } else {
                        fullName = fullName.trim().replaceAll("\\s+", " ");

                        String[] words = fullName.split(" ");
                        StringBuilder nameBuilder = new StringBuilder();

                        for (String word : words) {
                            if (!word.isEmpty()) {
                                nameBuilder.append(Character.toUpperCase(word.charAt(0)))
                                        .append(word.substring(1).toLowerCase())
                                        .append(" ");
                            }
                        }

                        fullName = nameBuilder.toString().trim();
                        System.out.println("Họ tên sau chuẩn hóa: " + fullName);
                    }
                    break;

                case 3:
                    if (email.isEmpty()) {
                        System.out.println("Chưa có email.");
                    } else {
                        String emailRegex = "^[A-Za-z0-9._]+@[A-Za-z0-9.]+\\.[A-Za-z]{2,6}$";

                        if (email.matches(emailRegex)) {
                            System.out.println("Email hợp lệ");
                        } else {
                            System.out.println("Email không hợp lệ");
                        }
                    }
                    break;

                case 4:
                    if (phone.isEmpty()) {
                        System.out.println("Chưa có số điện thoại.");
                    } else {
                        String phoneRegex = "^(03|05|07|08|09)\\d{8}$";

                        if (phone.matches(phoneRegex)) {
                            System.out.println("Số điện thoại hợp lệ");
                        } else {
                            System.out.println("Số điện thoại không hợp lệ");
                        }
                    }
                    break;

                case 5:
                    if (password.isEmpty()) {
                        System.out.println("Chưa có mật khẩu.");
                    } else {
                        String passwordRegex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$!%]).{8,}$";

                        if (password.matches(passwordRegex)) {
                            System.out.println("Mật khẩu hợp lệ");
                        } else {
                            System.out.println("Mật khẩu không hợp lệ");
                        }
                    }
                    break;

                case 6:
                    System.out.println("Thoát chương trình.");
                    System.exit(0);

                default:
                    System.err.println("Lựa chọn không hợp lệ, vui lòng chọn từ 1 đến 6.");
                    System.out.println();
            }
        }

    }
}
