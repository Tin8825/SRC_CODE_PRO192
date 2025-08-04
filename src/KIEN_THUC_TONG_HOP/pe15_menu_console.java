package KIEN_THUC_TONG_HOP;

///*
// * Dạng bài: MENU CONSOLE
// * Mục tiêu: Tạo menu thao tác với người dùng qua Scanner và switch-case.
// * Kỹ thuật áp dụng: vòng lặp while, Scanner, switch
// */
//
//package src_code_pro192;
//
//import java.util.Scanner;
//
//public class pe15_menu_console {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int choice;
//
//        do {
//            System.out.println("\n==== MENU ====");
//            System.out.println("1. Xin chào");
//            System.out.println("2. Tính tổng 2 số");
//            System.out.println("3. Thoát");
//            System.out.print("Chọn chức năng: ");
//            choice = Integer.parseInt(sc.nextLine());
//
//            switch (choice) {
//                case 1:
//                    System.out.println("Xin chào FPTU!");
//                    break;
//                case 2:
//                    System.out.print("Nhập a: ");
//                    int a = Integer.parseInt(sc.nextLine());
//                    System.out.print("Nhập b: ");
//                    int b = Integer.parseInt(sc.nextLine());
//                    System.out.println("Tổng = " + (a + b));
//                    break;
//                case 3:
//                    System.out.println("Tạm biệt!");
//                    break;
//                default:
//                    System.out.println("Lựa chọn không hợp lệ!");
//            }
//        } while (choice != 3);
//
//        sc.close();
//    }
//}
