package KIEN_THUC_TONG_HOP;

///*
// * Dạng bài: ĐẾM TẦN SUẤT (FREQUENCY COUNT)
// * Mục tiêu: Đếm số lần xuất hiện của từng ký tự trong chuỗi.
// * Kỹ thuật áp dụng: HashMap, charAt(), toCharArray()
// */
//
//package src_code_pro192;
//
//import java.util.HashMap;
//
//public class pe17_frequency_count {
//    public static void main(String[] args) {
//        String input = "fpt university";
//
//        HashMap<Character, Integer> freq = new HashMap<>();
//
//        for (char c : input.toCharArray()) {
//            if (c != ' ') {
//                freq.put(c, freq.getOrDefault(c, 0) + 1);
//            }
//        }
//
//        System.out.println("Tần suất ký tự:");
//        for (char c : freq.keySet()) {
//            System.out.println(c + ": " + freq.get(c));
//        }
//    }
//}
