package example;

import java.util.Scanner;

public class Exercise03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] plates = new String[0];
        int numberPlates = 0;

        while (true) {
            System.out.println("\n****************** QUẢN LÝ BIỂN SỐ XE ******************");
            System.out.println("1. Thêm các biển số xe");
            System.out.println("2. Hiển thị danh sách biển số xe");
            System.out.println("3. Tìm kiếm biển số xe");
            System.out.println("4. Tìm biển số xe theo mã tỉnh");
            System.out.println("5. Sắp xếp biển số xe tăng dần");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            int choice = Integer.parseInt(scanner.nextLine());
            System.out.println();

            switch (choice) {
                case 1:
                    System.out.print("Nhập số lượng biển số cần thêm: ");
                    int n = Integer.parseInt(scanner.nextLine());

                    String[] newPlates = new String[numberPlates + n];

                    // if (numberPlates >= 0) System.arraycopy(plates, 0, newPlates, 0, numberPlates);
                    for (int i = 0; i < numberPlates; i++) {
                        newPlates[i] = plates[i];
                    }

                    for (int i = numberPlates; i < numberPlates + n; i++) {
                        while (true) {
                            System.out.print("Nhập biển số thứ " + (i + 1) + ": ");
                            String plate = scanner.nextLine().trim().toUpperCase();

                            String regex = "^\\d{2}[A-Z]-\\d{3}\\.\\d{2}$";
                            if (plate.matches(regex)) {
                                newPlates[i] = plate;
                                break;
                            }
                            System.err.println("Biển số không đúng định dạng (VD: 30F-123.45), vui lòng nhập lại.");
                            System.out.println();
                        }
                    }

                    plates = newPlates;
                    numberPlates += n;
                    break;

                case 2:
                    if (numberPlates == 0) {
                        System.out.println("Danh sách rỗng.");
                    } else {
                        System.out.println("Danh sách biển số:");
                        for (int i = 0; i < numberPlates; i++) {
                            System.out.println((i + 1) + ". " + plates[i]);
                        }
                    }
                    break;

                case 3:
                    if (numberPlates == 0) {
                        System.out.println("Danh sách rỗng.");
                    } else {
                        String target;
                        while (true) {
                            System.out.print("Nhập biển số cần tìm: ");
                            target = scanner.nextLine().trim().toUpperCase();

                            String numberRegex = "\\d{3}\\.\\d{2}$";

                            if (target.matches(numberRegex)) {
                                break;
                            }
                            System.err.println("Biển nhập vào số không đúng định dạng (VD: 123.45), vui lòng nhập lại.");
                            System.out.println();
                        }

                        boolean found = false;

                        for (int i = 0; i < numberPlates; i++) {
                            if (plates[i].substring(4).equals(target)) {
                                System.out.println("Đã tìm thấy biển số: " + plates[i]);
                                found = true;
                                break;
                            }
                        }

                        if (!found) {
                            System.out.println("Không tìm thấy biển số.");
                        }
                    }
                    break;

                case 4:
                    if (numberPlates == 0) {
                        System.out.println("Danh sách rỗng.");
                    } else {
                        String codeRegex = "^\\d{2}$";
                        String[] provinces;
                        String province;
                        while (true) {
                            System.out.print("Nhập mã tỉnh: ");
                            province = scanner.nextLine().trim();

                            provinces = province.split(",");
                            boolean matchAll = true;
                            for (String item : provinces) {
                                if (!item.trim().matches(codeRegex)) {
                                    matchAll = false;
                                    break;
                                }
                            }
                            if (matchAll) {
                                break;
                            }
                            System.err.println("Mã tỉnh nhập vào số không đúng định dạng (VD: 29, 30 – Hà Nội, 51,52 – HCM, 16-Thái Bình…), vui lòng nhập lại.");
                            System.out.println();
                        }

                        boolean found = false;

                        System.out.println("Các biển số thuộc mã tỉnh " + province + ":");

                        for (int i = 0; i < numberPlates; i++) {
                            for (String item : provinces) {
                                if (plates[i].startsWith(item.trim())) {
                                    System.out.println(plates[i]);
                                    found = true;
                                    break;
                                }

                            }
                        }

                        if (!found) {
                            System.out.println("Không có biển số nào.");
                        }
                    }
                    break;

                case 5:
                    if (numberPlates == 0) {
                        System.out.println("Danh sách rỗng.");
                    } else {
                        // Insertion Sort: Best suitable
                        for (int i = 1; i < numberPlates; i++) {
                            String key = plates[i];
                            String keyNumber = key.substring(4);
                            int j = i - 1;

                            while (j >= 0 && plates[j].substring(4).compareTo(keyNumber) > 0) {
                                plates[j + 1] = plates[j];
                                j--;
                            }

                            plates[j + 1] = key;
                        }

                        System.out.println("Đã sắp xếp tăng dần.");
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
