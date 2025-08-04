package Core_Base;

public class Core_Base {
    /*
 * =============================== [ PRO192 - KIẾN THỨC CỐT LÕI ] ===============================
 *
 * 🟦 1. CLASS & OBJECT
 * - Class là khuôn mẫu, Object là thực thể.
 * - Tạo object: Student s = new Student();
 *
 * 🟨 2. CONSTRUCTOR
 * - Dùng để khởi tạo object. Có thể overload nhiều constructor.
 * - Nếu không khai báo, Java tự sinh constructor mặc định.
 *
 * 🟩 3. ACCESS MODIFIERS
 * - private: chỉ dùng trong class hiện tại
 * - default: dùng trong cùng package
 * - protected: dùng trong cùng package + subclass khác package
 * - public: dùng ở mọi nơi
 *
 * 🟧 4. ENCAPSULATION (ĐÓNG GÓI)
 * - Dùng private + getter/setter để che giấu dữ liệu.
 *
 * 🟥 5. INHERITANCE (KẾ THỪA)
 * - class Con extends Cha => Con thừa hưởng thuộc tính/phương thức từ Cha.
 * - Gọi constructor Cha: super(...)
 *
 * 🟪 6. POLYMORPHISM (ĐA HÌNH)
 * - Nhiều hành vi cho cùng 1 phương thức (overriding).
 * - Lợi ích: tái sử dụng mã, mở rộng dễ dàng.
 *
 * 🟫 7. ABSTRACTION (TRỪU TƯỢNG)
 * - abstract class: có thể chứa method cụ thể và trừu tượng.
 * - interface: chỉ chứa method trừu tượng (Java 8+ có default method).
 * - implements: để class triển khai interface.
 *
 * 🔷 8. OVERRIDING vs OVERLOADING
 * - override: cùng tên + cùng tham số ở subclass.
 * - overload: cùng tên + khác tham số trong cùng class.
 *
 * 🔶 9. STATIC
 * - Thuộc class, không cần tạo object để gọi.
 * - Dùng chung cho mọi object.
 *
 * 🔷 10. STRING & STRING METHODS
 * - Bất biến (immutable).
 * - Một số phương thức: trim(), toUpperCase(), toLowerCase(), charAt(), substring(), contains(), equalsIgnoreCase()
 *
 * 🔸 11. ARRAYLIST
 * - List động, dùng khi không biết trước số lượng phần tử.
 * - Thêm: list.add(obj), Duyệt: for-each, Xóa: list.remove(obj)
 *
 * 🔹 12. COMPARATOR & SORTING
 * - Dùng Collections.sort(list, Comparator) để sắp xếp object.
 * - Cần override compare() theo field muốn sắp.
 *
 * 🔸 13. FILE I/O (GHI/ĐỌC FILE)
 * - FileWriter fw = new FileWriter("file.txt");
 * - BufferedReader br = new BufferedReader(new FileReader("file.txt"));
 *
 * 🔹 14. EXCEPTION HANDLING
 * - try { ... } catch (Exception e) { ... }
 * - Dùng để tránh crash khi nhập sai, đọc file lỗi,...
 *
 * 🔸 15. REGEX VALIDATION
 * - Kiểm tra chuỗi có đúng định dạng: code.matches("S\\d{3}")
 *
 * 🔹 16. TYPE CASTING
 * - Widening (tự động): int → double
 * - Narrowing (ép tường minh): double → int
 *
 * 🔸 17. MENU & SCANNER
 * - Dùng vòng lặp + switch-case để tạo menu console.
 * - Nhập dữ liệu từ người dùng: Scanner sc = new Scanner(System.in);
 *
 * 🔹 18. MVC DESIGN
 * - Tách code theo: Model (dữ liệu), View (hiển thị), Controller (xử lý)
 *
 * 🔸 19. UML -> JAVA
 * - Viết class theo sơ đồ UML (class name, field, method, visibility)
 *
 * ============================ GOOD LUCK ON YOUR PE EXAM! ============================
 */

}
