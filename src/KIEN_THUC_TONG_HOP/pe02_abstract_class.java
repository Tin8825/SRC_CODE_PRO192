package KIEN_THUC_TONG_HOP;

///*
// * Dạng bài: ABSTRACT CLASS
// * Mục tiêu: Biết cách định nghĩa class trừu tượng và phương thức trừu tượng.
// * Kỹ thuật áp dụng: abstract class, abstract method, override method, constructor gọi super.
// */
//
//package src_code_pro192;
//
///**
// * Main: kiểm tra kế thừa abstract class Shape và triển khai trong Circle.
// */
//public class pe02_abstract_class {
//    public static void main(String[] args) {
//        // Tạo đối tượng hình tròn Circle
//        Circle c = new Circle("Red", 5.0);
//
//        // Gọi hàm display() (không trừu tượng) kế thừa từ abstract class
//        c.display();
//    }
//}
//
//// Lớp trừu tượng Shape: không thể tạo object trực tiếp
//abstract class Shape {
//    protected String color;
//
//    public Shape(String color) {
//        this.color = color;
//    }
//
//    // Phương thức trừu tượng: chỉ định nghĩa tên, chưa có thân
//    public abstract double getArea();
//
//    // Phương thức cụ thể: có thể dùng luôn
//    public void display() {
//        System.out.println("Màu sắc: " + color);
//        System.out.println("Diện tích: " + getArea());
//    }
//}
//
//// Circle kế thừa từ Shape và triển khai phương thức getArea()
//class Circle extends Shape {
//    private double radius;
//
//    public Circle(String color, double radius) {
//        super(color); // Gọi constructor lớp cha
//        this.radius = radius;
//    }
//
//    // Triển khai phương thức trừu tượng từ lớp Shape
//    @Override
//    public double getArea() {
//        return Math.PI * radius * radius;
//    }
//}
