package example;

import java.util.Scanner;

public class Exercise01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double[] scores = new double[0];
        int n = 0;

        while (true) {
            System.out.println("\n***************QUẢN LÝ ĐIỂM SV***************");
            System.out.println("1. Nhập danh sách điểm sinh viên");
            System.out.println("2. In danh sách điểm");
            System.out.println("3. Tính điểm trung bình của các sinh viên");
            System.out.println("4. Tìm điểm cao nhất và thấp nhất");
            System.out.println("5. Đếm số lượng sinh viên đạt và trượt");
            System.out.println("6. Sắp xếp điểm tăng dần");
            System.out.println("7. Thống kê số lượng sinh viên giỏi và xuất sắc");
            System.out.println("8. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            int choice = Integer.parseInt(scanner.nextLine());
            System.out.println();

            switch (choice) {
                case 1:
                    System.out.print("Nhập số lượng sinh viên: ");
                    n = Integer.parseInt(scanner.nextLine());

                    scores = new double[n];

                    for (int i = 0; i < n; i++) {
                        do {
                            System.out.print("Nhập điểm sinh viên thứ " + (i + 1) + ": ");
                            scores[i] = Double.parseDouble(scanner.nextLine());
                            if (scores[i] >= 0 && scores[i] <= 10) {
                                break;
                            }
                            System.err.println("Điểm không hợp lệ, vui lòng nhập điểm trong khoảng từ 0 đến 10\n");
                        } while (true);
                    }
                    break;

                case 2:
                    if (n == 0) {
                        System.out.println("Chưa có dữ liệu.");
                    } else {
                        System.out.println("Danh sách điểm:");
                        for (int i = 0; i < scores.length; i++) {
                            System.out.println("SV " + (i + 1) + ": " + scores[i]);
                        }
                    }
                    break;

                case 3:
                    if (n == 0) {
                        System.out.println("Chưa có dữ liệu.");
                    } else {
                        double sum = 0;
                        for (double score : scores) {
                            sum += score;
                        }
                        System.out.printf("Điểm trung bình: %.2f\n", sum / scores.length);
                    }
                    break;

                case 4:
                    if (n == 0) {
                        System.out.println("Chưa có dữ liệu.");
                    } else {
                        double max = scores[0];
                        double min = scores[0];

                        for (double score : scores) {
                            if (score > max) max = score;
                            if (score < min) min = score;
                        }

                        System.out.println("Điểm cao nhất: " + max);
                        System.out.println("Điểm thấp nhất: " + min);
                    }
                    break;

                case 5:
                    if (n == 0) {
                        System.out.println("Chưa có dữ liệu.");
                    } else {
                        int pass = 0;
                        int fail = 0;

                        for (double score : scores) {
                            if (score >= 5) {
                                pass++;
                            } else {
                                fail++;
                            }
                        }

                        System.out.println("Số sinh viên đạt: " + pass);
                        System.out.println("Số sinh viên trượt: " + fail);
                    }
                    break;

                case 6:
                    if (n == 0) {
                        System.out.println("Chưa có dữ liệu.");
                    } else {
                        for (int i = 0; i < n - 1; i++) {
                            for (int j = 0; j < n - 1 - i; j++) {
                                if (scores[j] > scores[j + 1]) {
                                    double temp = scores[j];
                                    scores[j] = scores[j + 1];
                                    scores[j + 1] = temp;
                                }
                            }
                        }

                        System.out.println("Danh sách điểm sau khi sắp xếp:");
                        for (double score : scores) {
                            System.out.print(score + " ");
                        }
                        System.out.println();
                    }
                    break;

                case 7:
                    if (n == 0) {
                        System.out.println("Chưa có dữ liệu.");
                    } else {
                        int gioi = 0;

                        for (double score : scores) {
                            if (score >= 8) {
                                gioi++;
                            }
                        }

                        System.out.println("Số sinh viên giỏi và xuất sắc: " + gioi);
                    }
                    break;

                case 8:
                    System.out.println("Thoát chương trình.");
                    System.exit(0);

                default:
                    System.err.println("Lựa chọn không hợp lệ, vui lòng chọn từ 1 đến 8.");
                    System.out.println();
            }
        }
    }
}
