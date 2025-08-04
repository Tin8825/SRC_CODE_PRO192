package KIEN_THUC_TONG_HOP;

///*
// * Dạng bài: ARRAYLIST + TÌM MAX/MIN
// * Mục tiêu: Tìm phần tử có điểm cao nhất hoặc thấp nhất trong ArrayList.
// * Kỹ thuật áp dụng: ArrayList, duyệt danh sách, so sánh thủ công.
// */
//
//package src_code_pro192;
//
//import java.util.ArrayList;
//
///**
// * Main: tìm sinh viên có điểm cao nhất từ danh sách
// */
//public class pe06_arraylist_maxmin {
//    public static void main(String[] args) {
//        ArrayList<Student> list = new ArrayList<>();
//
//        list.add(new Student("Nam", 7.5));
//        list.add(new Student("Linh", 8.9));
//        list.add(new Student("Minh", 9.3));
//        list.add(new Student("Hoa", 6.8));
//
//        // Khởi tạo giả định: phần tử đầu là điểm cao nhất
//        Student max = list.get(0);
//
//        // Duyệt danh sách và tìm sinh viên có điểm cao nhất
//        for (Student s : list) {
//            if (s.score > max.score) {
//                max = s;
//            }
//        }
//
//        System.out.println("Sinh viên điểm cao nhất:");
//        System.out.println("Tên: " + max.name);
//        System.out.println("Điểm: " + max.score);
//    }
//}
//
//// Class Student đơn giản
//class Student {
//    String name;
//    double score;
//
//    public Student(String name, double score) {
//        this.name = name;
//        this.score = score;
//    }
//}
