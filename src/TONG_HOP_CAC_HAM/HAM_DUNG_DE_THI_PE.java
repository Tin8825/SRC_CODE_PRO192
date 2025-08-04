//
//package TONG_HOP_CAC_HAM;
//
//public class HAM_DUNG_DE_THI_PE {
//    🔹 A. Hàm kiểm tra chuỗi (String utilities)

//// Check if string is null or empty
//public static boolean isEmpty(String s) {
//    return s == null || s.trim().isEmpty(); // Kiểm tra chuỗi rỗng hoặc toàn khoảng trắng
//}
//
//// Check if a string starts with a letter
//public static boolean startsWithLetter(String s) {
//    return !isEmpty(s) && Character.isLetter(s.charAt(0)); // Bắt đầu bằng ký tự chữ
//}
//
//// Replace first character of str1 with str2
//public static String replaceFirstChar(String str1, String str2) {
//    if (isEmpty(str1) || isEmpty(str2)) return str1;
//    return str2 + str1.substring(1);
//}
//
//// Convert to title case (Ex: hello world -> Hello World)
//public static String toTitleCase(String input) {
//    String[] words = input.trim().toLowerCase().split("\\s+");
//    StringBuilder sb = new StringBuilder();
//    for (String w : words) {
//        sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1)).append(" ");
//    }
//    return sb.toString().trim();
//}
//
//// Check if a string contains only digits
//public static boolean isNumeric(String s) {
//    return s.matches("\\d+"); // Kiểm tra toàn số
//}
//
//// Count vowels in a string
//public static int countVowels(String s) {
//    return (int) s.toLowerCase().chars().filter(c -> "aeiou".indexOf(c) >= 0).count();
//}
//
//// Reverse a string
//public static String reverse(String s) {
//    return new StringBuilder(s).reverse().toString();
//}
//
//// Check if a string is palindrome
//public static boolean isPalindrome(String s) {
//    s = s.replaceAll("\\s+", "").toLowerCase();
//    return s.equals(reverse(s));
//}
//🔹 B. Hàm kiểm tra số (Number checkers)

//// Check if number is in range
//public static boolean inRange(int x, int min, int max) {
//    return x >= min && x <= max;
//}
//
//// Check if a number is even
//public static boolean isEven(int n) {
//    return n % 2 == 0;
//}
//
//// Check if a number is prime
//public static boolean isPrime(int n) {
//    if (n < 2) return false;
//    for (int i = 2; i <= Math.sqrt(n); i++) {
//        if (n % i == 0) return false;
//    }
//    return true;
//}
//
//// Calculate factorial
//public static long factorial(int n) {
//    long result = 1;
//    for (int i = 2; i <= n; i++) result *= i;
//    return result;
//}
//🔹 C. Hàm xử lý mảng (Array utilities)


//// Find max value in int array
//public static int max(int[] arr) {
//    return Arrays.stream(arr).max().orElse(Integer.MIN_VALUE);
//}
//
//// Find min value in int array
//public static int min(int[] arr) {
//    return Arrays.stream(arr).min().orElse(Integer.MAX_VALUE);
//}
//
//// Sum of elements in array
//public static int sum(int[] arr) {
//    return Arrays.stream(arr).sum();
//}
//
//// Sort an array in ascending order
//public static void sortAscending(int[] arr) {
//    Arrays.sort(arr);
//}
//
//// Count occurrences of a value in array
//public static int countValue(int[] arr, int value) {
//    int count = 0;
//    for (int i : arr) if (i == value) count++;
//    return count;
//}
//🔹 D. Hàm xử lý danh sách (ArrayList utilities)


//// Find object by ID
//public static <T extends HasID> T findById(List<T> list, String id) {
//    for (T obj : list) {
//        if (obj.getId().equalsIgnoreCase(id)) return obj;
//    }
//    return null;
//}
//
//// Delete object by ID
//public static <T extends HasID> boolean deleteById(List<T> list, String id) {
//    return list.removeIf(obj -> obj.getId().equalsIgnoreCase(id));
//}
//
//// Sort list by name
//public static <T extends HasName> void sortByName(List<T> list) {
//    list.sort(Comparator.comparing(T::getName));
//}
//
//// Sort list by score (descending)
//public static <T extends HasScore> void sortByScoreDesc(List<T> list) {
//    list.sort((a, b) -> Double.compare(b.getScore(), a.getScore()));
//}
//🔸 Giao diện HasID, HasName, HasScore nên được bạn tự tạo cho đối tượng có getId(), getName(), getScore().
//
//🔹 E. Validation cơ bản (dành cho menu, nhập dữ liệu)



//// Read a number in range
//public static int readInt(String msg, int min, int max, Scanner sc) {
//    int x;
//    do {
//        System.out.print(msg);
//        try {
//            x = Integer.parseInt(sc.nextLine());
//        } catch (Exception e) {
//            x = min - 1;
//        }
//    } while (x < min || x > max);
//    return x;
//}
//
//// Read non-empty string
//public static String readNonEmpty(String msg, Scanner sc) {
//    String s;
//    do {
//        System.out.print(msg);
//        s = sc.nextLine().trim();
//    } while (s.isEmpty());
//    return s;
//}
//🔹 F. Format dữ liệu (Data formatting)



//// Format number with 2 decimals
//public static String formatDouble(double d) {
//    return String.format("%.2f", d);
//}
//
//// Capitalize first letter of string
//public static String capitalize(String s) {
//    return s.substring(0, 1).toUpperCase() + s.substring(1).toLowerCase();
//}
//}
