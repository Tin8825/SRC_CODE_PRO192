package KIEN_THUC_TONG_HOP;

///*
// * Dạng bài: XỬ LÝ NGOẠI LỆ (EXCEPTION HANDLING)
// * Mục tiêu: Bắt lỗi người dùng nhập sai kiểu dữ liệu.
// * Kỹ thuật áp dụng: try-catch, NumberFormatException
// */
//
//package src_code_pro192;
//
//import java.util.Scanner;
//
//public class pe10_exception_handling {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Nhập một số nguyên: ");
//
//        try {
//            int number = Integer.parseInt(sc.nextLine());
//            System.out.println("Bạn đã nhập: " + number);
//        } catch (NumberFormatException e) {
//            System.out.println("⚠️ Lỗi: Bạn phải nhập một số nguyên!");
//        }
//
//        sc.close();
//    }
//}
