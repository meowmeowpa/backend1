package com.example.backend1;

import com.example.backend1.Service.HomestayService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        HomestayService service = new HomestayService();
        Scanner sc = new Scanner(System.in);
        int choice = -1;

        do {
            System.out.println("\n--- Homestay Manager ---");
            System.out.println("1. Hiển thị danh sách homestay");
            System.out.println("2. Tìm kiếm theo thành phố");
            System.out.println("3. Xóa homestay theo ID"); // thêm lựa chọn xóa
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    service.displayAll();
                    break;
                case 2:
                    System.out.print("Nhập tên thành phố: ");
                    String city = sc.nextLine();
                    service.searchByCity(city);
                    break;
                case 3:
                    System.out.print("Nhập ID homestay cần xóa: ");
                    int id = Integer.parseInt(sc.nextLine());
                    service.deleteHomestay(id);
                    break;
                case 0:
                    System.out.println("Thoát chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
    }
}
