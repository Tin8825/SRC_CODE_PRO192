package KIEN_THUC_TONG_HOP;

///*
// * Dạng bài: ARRAYLIST + SORT
// * Mục tiêu: Sắp xếp danh sách đối tượng theo tên hoặc điểm.
// * Kỹ thuật áp dụng: Comparator, Collections.sort()
// */
//
//package src_code_pro192;
//
//import java.util.*;
//
///**
// * Main: sắp xếp danh sách sinh viên theo tên
// */
//public class pe05_arraylist_sort {
//    public static void main(String[] args) {
//        ArrayList<Student> list = new ArrayList<>();
//
//        // Thêm sinh viên vào danh sách
//        list.add(new Student("Binh", 8.5));
//        list.add(new Student("An", 9.0));
//        list.add(new Student("Chi", 7.8));
//
//        // Sắp xếp theo tên tăng dần
//        Collections.sort(list, new Comparator<Student>() {
//            @Override
//            public int compare(Student o1, Student o2) {
//                return o1.name.compareTo(o2.name);
//            }
//        });
//
//        // Hiển thị danh sách sau khi sắp xếp
//        System.out.println("Danh sách sau khi sắp xếp:");
//        for (Student s : list) {
//            System.out.println(s.name + " - " + s.score);
//        }
//    }
//}
//
//// Class sinh viên đơn giản để test sắp xếp
//class Student {
//    String name;
//    double score;
//
//    public Student(String name, double score) {
//        this.name = name;
//        this.score = score;
//    }
//}
