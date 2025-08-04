package KIEN_THUC_TONG_HOP;

///*
// * Dạng bài: MÔ PHỎNG PE (PE SIMULATION)
// * Mục tiêu: Tổng hợp tất cả kỹ thuật trong đề PE thật (Menu, OOP, ArrayList).
// * Kỹ thuật áp dụng: Class, Scanner, Menu, Add, Show, Find Max
// */
//
//package src_code_pro192;
//
//import java.util.ArrayList;
//import java.util.Scanner;
//
//public class pe23_pe_simulation {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        ArrayList<Employee> list = new ArrayList<>();
//        int choice;
//
//        do {
//            System.out.println("\n=== MENU ===");
//            System.out.println("1. Thêm nhân viên");
//            System.out.println("2. Hiển thị danh sách");
//            System.out.println("3. Tìm người lương cao nhất");
//            System.out.println("4. Thoát");
//            System.out.print("Chọn: ");
//            choice = Integer.parseInt(sc.nextLine());
//
//            switch (choice) {
//                case 1:
//                    System.out.print("Nhập mã: ");
//                    String id = sc.nextLine();
//                    System.out.print("Nhập tên: ");
//                    String name = sc.nextLine();
//                    System.out.print("Nhập lương: ");
//                    double salary = Double.parseDouble(sc.nextLine());
//                    list.add(new Employee(id, name, salary));
//                    break;
//                case 2:
//                    for (Employee e : list) System.out.println(e);
//                    break;
//                case 3:
//                    if (!list.isEmpty()) {
//                        Employee max = list.get(0);
//                        for (Employee e : list) {
//                            if (e.salary > max.salary) max = e;
//                        }
//                        System.out.println("NV lương cao nhất: " + max);
//                    } else {
//                        System.out.println("Danh sách trống.");
//                    }
//                    break;
//                case 4:
//                    System.out.println("Tạm biệt!");
//                    break;
//                default:
//                    System.out.println("Sai lựa chọn.");
//            }
//        } while (choice != 4);
//
//        sc.close();
//    }
//}
//
//class Employee {
//    String id, name;
//    double salary;
//
//    public Employee(String id, String name, double salary) {
//        this.id = id;
//        this.name = name;
//        this.salary = salary;
//    }
//
//    @Override
//    public String toString() {
//        return id + " - " + name + " - " + salary;
//    }
//}
