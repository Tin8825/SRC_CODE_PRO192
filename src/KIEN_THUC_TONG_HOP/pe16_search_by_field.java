package KIEN_THUC_TONG_HOP;

///*
// * Dạng bài: TÌM KIẾM THEO FIELD
// * Mục tiêu: Tìm kiếm object trong ArrayList theo mã hoặc tên.
// * Kỹ thuật áp dụng: ArrayList, equalsIgnoreCase(), vòng lặp for
// */
//
//package src_code_pro192;
//
//import java.util.ArrayList;
//import java.util.Scanner;
//
//public class pe16_search_by_field {
//    public static void main(String[] args) {
//        ArrayList<Student> list = new ArrayList<>();
//        list.add(new Student("S001", "An"));
//        list.add(new Student("S002", "Bình"));
//        list.add(new Student("S003", "Chi"));
//
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Nhập mã sinh viên cần tìm: ");
//        String id = sc.nextLine();
//
//        boolean found = false;
//        for (Student s : list) {
//            if (s.id.equalsIgnoreCase(id)) {
//                System.out.println("Tìm thấy: " + s.name);
//                found = true;
//                break;
//            }
//        }
//
//        if (!found) {
//            System.out.println("Không tìm thấy sinh viên với mã: " + id);
//        }
//
//        sc.close();
//    }
//}
//
//class Student {
//    String id, name;
//
//    public Student(String id, String name) {
//        this.id = id;
//        this.name = name;
//    }
//} sort: public class Main {
    public static void main(String[] args) {
        int[] numbers = {5, 2, 8, 3, 1};

        // Selection sort in descending order
        for (int i = 0; i < numbers.length - 1; i++) {
            int maxIdx = i;
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[j] > numbers[maxIdx]) {
                    maxIdx = j;
                }
            }
            // Swap
            int temp = numbers[i];
            numbers[i] = numbers[maxIdx];
            numbers[maxIdx] = temp;
        }

        // Print sorted array
        for (int num : numbers) {
            System.out.print(num + " ");
        }
    }
}

