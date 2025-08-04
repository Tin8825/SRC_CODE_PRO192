package KIEN_THUC_TONG_HOP;

///*
// * Dạng bài: FILE I/O
// * Mục tiêu: Ghi dữ liệu vào file và đọc lại nội dung từ file.
// * Kỹ thuật áp dụng: FileWriter, FileReader, BufferedReader, try-catch
// */
//
//package src_code_pro192;
//
//import java.io.*;
//
//public class pe09_file_io {
//    public static void main(String[] args) {
//        try {
//            // Ghi dữ liệu vào file
//            FileWriter writer = new FileWriter("data.txt");
//            writer.write("Xin chào từ Java!\\nGhi dữ liệu thành công.");
//            writer.close();
//
//            // Đọc dữ liệu từ file
//            BufferedReader reader = new BufferedReader(new FileReader("data.txt"));
//            String line;
//            System.out.println("Nội dung trong file:");
//            while ((line = reader.readLine()) != null) {
//                System.out.println(line);
//            }
//            reader.close();
//
//        } catch (IOException e) {
//            System.out.println("Lỗi khi thao tác với file: " + e.getMessage());
//        }
//    }
//}
