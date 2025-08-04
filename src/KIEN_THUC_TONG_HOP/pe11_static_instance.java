package KIEN_THUC_TONG_HOP;

///*
// * Dạng bài: STATIC vs INSTANCE
// * Mục tiêu: Phân biệt thuộc tính dùng chung và riêng cho mỗi object.
// * Kỹ thuật áp dụng: static biến, phương thức tĩnh, đếm số object
// */
//
//package src_code_pro192;
//
//public class pe11_static_instance {
//    public static void main(String[] args) {
//        Student s1 = new Student("An");
//        Student s2 = new Student("Bình");
//        Student s3 = new Student("Chi");
//
//        System.out.println("Tổng số sinh viên đã tạo: " + Student.count);
//    }
//}
//
//class Student {
//    String name;            // thuộc tính riêng của từng object
//    static int count = 0;   // thuộc tính dùng chung cho toàn bộ class
//
//    public Student(String name) {
//        this.name = name;
//        count++;            // tăng biến đếm mỗi khi tạo object
//    }
//}
