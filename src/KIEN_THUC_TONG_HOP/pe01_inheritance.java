package KIEN_THUC_TONG_HOP;

///*
// * Dạng bài: KẾ THỪA (INHERITANCE)
// * Mục tiêu: Thể hiện cách sử dụng từ khóa 'extends' để tạo quan hệ cha-con giữa các lớp.
// * Kỹ thuật áp dụng: Superclass, Subclass, Constructor kế thừa, Method gọi từ lớp cha.
// */
//
//package src_code_pro192;
//
///**
// * Lớp main kiểm tra kế thừa giữa Animal và Dog.
// */
//public class pe01_inheritance {
//    public static void main(String[] args) {
//        // Tạo đối tượng Dog với tên và tuổi
//        Dog d = new Dog("Husky", 2);
//
//        // Gọi phương thức kế thừa từ Animal
//        d.displayInfo();
//
//        // Gọi phương thức riêng của lớp Dog
//        d.bark();
//    }
//}
//
//// Superclass (lớp cha): Animal
//class Animal {
//    protected String name;
//    protected int age;
//
//    // Constructor khởi tạo tên và tuổi
//    public Animal(String name, int age) {
//        this.name = name;
//        this.age = age;
//    }
//
//    // Phương thức hiển thị thông tin cơ bản
//    public void displayInfo() {
//        System.out.println("Tên: " + name);
//        System.out.println("Tuổi: " + age);
//    }
//}
//
//// Subclass (lớp con): Dog kế thừa từ Animal
//class Dog extends Animal {
//    // Constructor Dog gọi lại constructor của lớp cha bằng từ khóa super
//    public Dog(String name, int age) {
//        super(name, age);
//    }
//
//    // Phương thức riêng của lớp Dog
//    public void bark() {
//        System.out.println(name + " sủa: Gâu Gâu!");
//    }
//}
