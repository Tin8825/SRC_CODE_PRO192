package TONG_HOP_CAC_HAM;

////📦 1. Hàm kiểm tra định dạng ID (theo mẫu S001, P123...)

////public static boolean isValidID(String id, String prefix) {
////    return id.matches(prefix + "\\d{3}"); // VD: "S001", "P123"
////}
////📦 2. Hàm nhập điểm/giá trị nằm trong khoảng (0–10, hoặc 1–100...)

////public static double inputDoubleInRange(Scanner sc, double min, double max, String message) {
////    double value;
////    do {
////        System.out.print(message);
////        try {
////            value = Double.parseDouble(sc.nextLine());
//        if (value >= min && value <= max) return value;
//            else System.out.println("Giá trị phải từ " + min + " đến " + max);
////        } catch (Exception e) {
////            System.out.println("Không hợp lệ, nhập lại.");
////        }
////    } while (true);
////}
////📦 3. Hàm kiểm tra ngày đúng định dạng "dd/MM/yyyy"

////public static boolean isValidDate(String dateStr) {
////    try {
////        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
////        LocalDate d = LocalDate.parse(dateStr, f);
////        return !d.isAfter(LocalDate.now());
////    } catch (Exception e) {
////        return false;
////    }
////}
////📦 4. Hàm tìm kiếm theo tên (bỏ qua chữ hoa thường)

//public static void searchByName(ArrayList<Product> list, String keyword) {
////    list.stream()
////        .filter(p -> p.getName().toLowerCase().contains(keyword.toLowerCase()))
////        .forEach(System.out::println);
////}
////📦 5. Hàm xóa sản phẩm tồn kho quá 2 năm

//public static void deleteOldProducts(ArrayList<Product> list) {
////    list.removeIf(p -> p.getProductAge() >= 2);
////}
////📦 6. Hàm sắp xếp tăng dần theo số lượng

//public static void sortByQuantity(ArrayList<Product> list) {
////    list.sort(Comparator.comparingInt(Product::getQuantity));
////}
//
//
//// Thuần Lại Lập Trình x LULU
//// File: Utils.java - Thư viện hàm dùng chung cho đề thi Java
//
//import java.time.LocalDate;
//import java.time.format.DateTimeFormatter;
//import java.time.temporal.ChronoUnit;
//import java.util.*;
//
//public class Utils {
//
//    // ✅ Kiểm tra ID đúng định dạng (VD: S001, P123...)
//    public static boolean isValidID(String id, String prefix) {
//        return id.matches(prefix + "\\d{3}");
//    }
//
//    // ✅ Nhập số double trong khoảng nhất định
//    public static double inputDoubleInRange(Scanner sc, double min, double max, String message) {
//        double value;
//        do {
//            System.out.print(message);
//            try {
//                value = Double.parseDouble(sc.nextLine());
//                if (value >= min && value <= max) return value;
//                else System.out.println("Giá trị phải từ " + min + " đến " + max);
//            } catch (Exception e) {
//                System.out.println("Không hợp lệ, nhập lại.");
//            }
//        } while (true);
//    }
//
//    // ✅ Kiểm tra ngày đúng định dạng và không vượt quá hiện tại
//    public static boolean isValidDate(String dateStr) {
//        try {
//            DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
//            LocalDate d = LocalDate.parse(dateStr, f);
//            return !d.isAfter(LocalDate.now());
//        } catch (Exception e) {
//            return false;
//        }
//    }
//
//    // ✅ Tính số năm giữa ngày nhập và hiện tại
//    public static long getYearsBetween(String dateStr) {
//        try {
//            DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
//            LocalDate d = LocalDate.parse(dateStr, f);
//            return ChronoUnit.YEARS.between(d, LocalDate.now());
//        } catch (Exception e) {
//            return -1;
//        }
//    }
//
//    // ✅ Tìm kiếm theo tên (không phân biệt chữ hoa/thường)
//    public static void searchByName(ArrayList<Product> list, String keyword) {
//        list.stream()
//            .filter(p -> p.getName().toLowerCase().contains(keyword.toLowerCase()))
//            .forEach(System.out::println);
//    }
//
///
// Thay thế ký tự đầu tiên của chuỗi đầu tiên (text)
// bằng toàn bộ chuỗi thay thế (replacement).
//  
// @param text Chuỗi ban đầu (ví dụ: "green")
//  @param replacement Chuỗi thay thế (ví dụ: "11")
//  @return Chuỗi mới sau khi thay thế (ví dụ: "11reen")
// /
//public static String replaceFirstCharWith(String text, String replacement) {
//    // Kiểm tra chuỗi đầu vào
//    if (text == null || text.length() == 0) {
//        return "";
//    }
//
//    // Lấy phần còn lại của chuỗi (bỏ ký tự đầu tiên)
//    String remaining = text.substring(1);
//
//    // Ghép chuỗi thay thế + phần còn lại
//    return replacement + remaining;
//}


//    // ✅ Tìm kiếm theo category (khớp tuyệt đối)
//    public static void searchByCategory(ArrayList<Product> list, String cat) {
//        list.stream()
//            .filter(p -> p.getCategory().equalsIgnoreCase(cat))
//            .forEach(System.out::println);
//    }
//
//    // ✅ Xóa sản phẩm tồn kho ≥ 2 năm
//    public static void deleteOldProducts(ArrayList<Product> list) {
//        list.removeIf(p -> getYearsBetween(p.getDateAdded()) >= 2);
//        System.out.println("Đã xóa các sản phẩm cũ hơn 2 năm.");
//    }
//
//    // ✅ Sắp xếp tăng dần theo số lượng
//    public static void sortByQuantity(ArrayList<Product> list) {
//        list.sort(Comparator.comparingInt(Product::getQuantity));
//    }
//
//    // ✅ Tìm phần tử lớn nhất trong danh sách điểm
//    public static double findMax(ArrayList<Double> list) {
//        return list.stream().max(Double::compare).orElse(-1.0);
//    }
//
//    // ✅ Đếm số lượng chuỗi chứa từ khóa
//    public static int countMatchKeyword(ArrayList<String> list, String keyword) {
//        return (int) list.stream().filter(s -> s.toLowerCase().contains(keyword.toLowerCase())).count();
//    }
//
//    // ✅ Kiểm tra số nguyên tố
//    public static boolean isPrime(int n) {
//        if (n <= 1) return false;
//        for (int i = 2; i <= Math.sqrt(n); i++) {
//            if (n % i == 0) return false;
//        }
//        return true;
//    }
//
//    // ✅ Tính tổng các số lẻ trong mảng
//    public static int sumOdd(int[] arr) {
//        int sum = 0;
//        for (int x : arr) if (x % 2 != 0) sum += x;
//        return sum;
//    }
//
//    // ✅ Đếm số ký tự xuất hiện trong chuỗi
//    public static int countChar(String s, char c) {
//        int count = 0;
//        for (char ch : s.toCharArray()) if (ch == c) count++;
//        return count;
//    }
//
//    // ✅ Viết hoa chữ cái đầu mỗi từ (title case)
//    public static String toTitleCase(String s) {
//        String[] parts = s.trim().toLowerCase().split(" ");
//        StringBuilder sb = new StringBuilder();
//        for (String part : parts) {
//            if (!part.isEmpty()) {
//                sb.append(Character.toUpperCase(part.charAt(0))).append(part.substring(1)).append(" ");
//            }
//        }
//        return sb.toString().trim();
//    }
//}
