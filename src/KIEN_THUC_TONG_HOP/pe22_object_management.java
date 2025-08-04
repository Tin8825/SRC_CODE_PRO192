package KIEN_THUC_TONG_HOP;

///*
// * Dạng bài: QUẢN LÝ ĐỐI TƯỢNG (OBJECT MANAGEMENT)
// * Mục tiêu: Thêm, hiển thị danh sách sinh viên sử dụng ArrayList và class.
// * Kỹ thuật áp dụng: ArrayList, class, method add/show
// */
//
//package src_code_pro192;
//
//import java.util.ArrayList;
//
//public class pe22_object_management {
//    public static void main(String[] args) {
//        StudentList list = new StudentList();
//        list.add(new Student("S001", "An", 8.5));
//        list.add(new Student("S002", "Bình", 7.0));
//        list.add(new Student("S003", "Chi", 9.2));
//
//        list.display();
//    }
//}
//
//class Student {
//    String id;
//    String name;
//    double score;
//
//    public Student(String id, String name, double score) {
//        this.id = id;
//        this.name = name;
//        this.score = score;
//    }
//
//    public void show() {
//        System.out.println(id + " | " + name + " | " + score);
//    }
//}
//
//class StudentList {
//    ArrayList<Student> list = new ArrayList<>();
//
//    public void add(Student s) {
//        list.add(s);
//    }
//
//    public void display() {
//        System.out.println("Danh sách sinh viên:");
//        for (Student s : list) {
//            s.show();
//        }
//    }
//}
