package KIEN_THUC_TONG_HOP;

///*
// * Dạng bài: MÔ HÌNH MVC (Model - View - Controller)
// * Mục tiêu: Tách riêng logic, dữ liệu và giao diện bằng cách chia file.
// * Kỹ thuật áp dụng: tổ chức chương trình rõ ràng với MVC
// */
//
//package src_code_pro192;
//
//public class pe20_mvc_demo {
//    public static void main(String[] args) {
//        StudentModel model = new StudentModel("S001", "An");
//        StudentView view = new StudentView();
//        StudentController controller = new StudentController(model, view);
//
//        controller.updateView();
//    }
//}
//
//// Model
//class StudentModel {
//    String id, name;
//
//    public StudentModel(String id, String name) {
//        this.id = id;
//        this.name = name;
//    }
//}
//
//// View
//class StudentView {
//    public void showInfo(String id, String name) {
//        System.out.println("Mã SV: " + id);
//        System.out.println("Họ tên: " + name);
//    }
//}
//
//// Controller
//class StudentController {
//    StudentModel model;
//    StudentView view;
//
//    public StudentController(StudentModel model, StudentView view) {
//        this.model = model;
//        this.view = view;
//    }
//
//    public void updateView() {
//        view.showInfo(model.id, model.name);
//    }
//}
