package loop;

import java.util.Scanner;

public class While {
    public static void main(String[] args) {
        //CHƯA BIẾT TRƯỚC SỐ VÒNG LẶP
        //Nhập vào các số nguyên từ bàn phím, tính tổng các số, dừng khi nhập 0
        Scanner scanner = new Scanner(System.in);
        int number = 1, sum = 0;
        while (number != 0) {
            System.out.print("Nhập vào 1 số: ");
            number = Integer.parseInt(scanner.nextLine());
            sum += number;
        }
        System.out.println("Tổng các số nguyên vừa nhập là: " + sum);
    }
}
