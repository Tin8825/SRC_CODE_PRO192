package KIEN_THUC_TONG_HOP;

///*
// * Dạng bài: INTERFACE
// * Mục tiêu: Biết cách tạo interface và implement nó trong class.
// * Kỹ thuật áp dụng: interface, implements, override phương thức, tách hành vi.
// */
//
//package src_code_pro192;
//
///**
// * Main: tạo object Bird để gọi hàm từ interface Flyable
// */
//public class pe03_interface {
//    public static void main(String[] args) {
//        Bird b = new Bird();
//        b.fly();  // phương thức từ interface
//        b.sing(); // phương thức riêng của Bird
//    }
//}
//
//// Interface định nghĩa hành vi "fly"
//interface Flyable {
//    void fly(); // Phương thức mặc định là public abstract
//}
//
//// Bird là class implement interface Flyable
//class Bird implements Flyable {
//    @Override
//    public void fly() {
//        System.out.println("Chim bay lên trời cao...");
//    }
//
//    public void sing() {
//        System.out.println("Chim hót líu lo...");
//    }
//}
