package KIEN_THUC_TONG_HOP;

///*
// * Dạng bài: PHÂN CẤP CLASS (CLASS HIERARCHY)
// * Mục tiêu: Thiết kế cây phân cấp đối tượng (vd: phương tiện).
// * Kỹ thuật áp dụng: superclass → subclass → subclass cụ thể
// */
//
//package src_code_pro192;
//
//public class pe21_class_hierarchy {
//    public static void main(String[] args) {
//        Vehicle v1 = new Car("Toyota", 5);
//        Vehicle v2 = new Motorcycle("Yamaha", 2);
//
//        v1.start();
//        v2.start();
//    }
//}
//
//class Vehicle {
//    String brand;
//
//    public Vehicle(String brand) {
//        this.brand = brand;
//    }
//
//    public void start() {
//        System.out.println("Phương tiện đang khởi động...");
//    }
//}
//
//class Car extends Vehicle {
//    int seats;
//
//    public Car(String brand, int seats) {
//        super(brand);
//        this.seats = seats;
//    }
//
//    @Override
//    public void start() {
//        System.out.println("🚗 Xe " + brand + " với " + seats + " chỗ khởi động!");
//    }
//}
//
//class Motorcycle extends Vehicle {
//    int wheels;
//
//    public Motorcycle(String brand, int wheels) {
//        super(brand);
//        this.wheels = wheels;
//    }
//
//    @Override
//    public void start() {
//        System.out.println("🏍️ Xe máy " + brand + " với " + wheels + " bánh khởi động!");
//    }
//}
