package KIEN_THUC_TONG_HOP;

///*
// * Dạng bài: ĐA HÌNH (POLYMORPHISM)
// * Mục tiêu: Áp dụng override để tính lương khác nhau cho từng loại nhân viên.
// * Kỹ thuật áp dụng: kế thừa, override, đa hình động.
// */
//
//package src_code_pro192;
//
//public class pe12_salary_polymorphism {
//    public static void main(String[] args) {
//        Employee e1 = new FullTimeEmployee("An", 1000);
//        Employee e2 = new PartTimeEmployee("Bình", 20, 5);
//
//        e1.showSalary();
//        e2.showSalary();
//    }
//}
//
//// Lớp cha
//class Employee {
//    String name;
//
//    public Employee(String name) {
//        this.name = name;
//    }
//
//    public void showSalary() {
//        System.out.println("Lương chưa xác định cho nhân viên: " + name);
//    }
//}
//
//// Nhân viên full-time
//class FullTimeEmployee extends Employee {
//    double salary;
//
//    public FullTimeEmployee(String name, double salary) {
//        super(name);
//        this.salary = salary;
//    }
//
//    @Override
//    public void showSalary() {
//        System.out.println(name + " - Lương Full-time: $" + salary);
//    }
//}
//
//// Nhân viên part-time
//class PartTimeEmployee extends Employee {
//    int hours;
//    double rate;
//
//    public PartTimeEmployee(String name, int hours, double rate) {
//        super(name);
//        this.hours = hours;
//        this.rate = rate;
//    }
//
//    @Override
//    public void showSalary() {
//        System.out.println(name + " - Lương Part-time: $" + (hours * rate));
//    }
//}
