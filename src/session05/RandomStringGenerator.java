package session05;

import java.util.Scanner;
import java.util.Random;
public class RandomStringGenerator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // 1. Nhập số nguyên n từ người dùng
        System.out.print("Nhập độ dài chuỗi ngẫu nhiên (1 <= n <= 1000): ");
        int n = scanner.nextInt();

        // Kiểm tra điều kiện đầu vào hợp lệ
        if (n < 1 || n > 1000) {
            System.out.println("Giá trị n không hợp lệ. Vui lòng nhập trong khoảng từ 1 đến 1000.");
            scanner.close();
            return;
        }

        // 2. Định nghĩa tập hợp các ký tự được phép sử dụng (A-Z, a-z, 0-9)
        String allowedCharacters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

        // Khởi tạo đối tượng Random và StringBuilder để tối ưu hiệu suất
        Random random = new Random();
        StringBuilder sb = new StringBuilder();

        // 3. Vòng lặp n lần để chọn ngẫu nhiên ký tự và nối vào chuỗi
        for (int i = 0; i < n; i++) {
            // Sinh một chỉ số ngẫu nhiên từ 0 đến độ dài của allowedCharacters - 1
            int randomIndex = random.nextInt(allowedCharacters.length());

            // Lấy ký tự tại chỉ số đó và thêm vào StringBuilder
            char randomChar = allowedCharacters.charAt(randomIndex);
            sb.append(randomChar);
        }

        // 4. In ra kết quả
        System.out.println("Output (Ngẫu nhiên): " + sb.toString());

        scanner.close();
    }
}
