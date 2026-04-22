package decision_marking;

import java.util.Scanner;

public class IfElseIfElse {
    public static void main(String[] args) {
        //1. Nhập vào 1 số, nếu là số chẵn thì in ra "Day la so chan"
        /*
         * Các bước giải quyết vấn đề:
         *   - B1: Hiểu yêu cầu (vấn đề)
         *   - B2: Phân tích yêu cầu: các giải pháp
         *   - B3: So sánh các giải pháp (Ưu điểm - Nhược điểm), lựa chọn giải pháp phù hợp
         *   - B4: Thiết kế các bước thực hiện
         * */
        //B1: Nhập số nguyên
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập vào một số nguyên:");
        int number = Integer.parseInt(scanner.nextLine());
        //B2: Sử dụng câu lệnh điều kiện kiểm tra số nguyên có phải số chẵn --> in ra
        if (number % 2 == 0) {
            System.out.printf("Số nguyên %d là số chẵn\n", number);
        }
        //2. Nhập vào điểm thi của sinh viên, nếu >=5 in ra là đỗ, <5 trượt
        System.out.println("Nhập vào điểm thi của sinh viên:");
        float mark = Float.parseFloat(scanner.nextLine());
        if (mark >= 5) {
            System.out.println("Sinh viên qua môn");
        } else {
            System.out.println("Sinh viên trượt");
        }
        /*
         * 3. Nhập vào điểm trung bình của sinh viên và in ra xếp loại sinh viên:
         *   - <5: Yếu
         *   - 5<=TB<7: Trung bình
         *   - 7<=TB<8: Khá
         *   - 8<=TB<9: Giỏi
         *   - 9<=TB<10: Xuất sắc
         * */
        System.out.println("Nhập vào điểm trung bình của sinh viên:");
        float avgScore = Float.parseFloat(scanner.nextLine());
        String rank;
        if (avgScore < 5) {
            rank = "Yếu";
        } else if (avgScore < 7) {
            rank = "Trung bình";
        } else if (avgScore < 8) {
            rank = "Khá";
        } else if (avgScore < 9) {
            rank = "Giỏi";
        } else {
            rank = "Xuất sắc";
        }
        System.out.println("Xếp loại " + rank);
    }

}
