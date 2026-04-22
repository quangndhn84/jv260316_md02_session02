package decision_marking;

import java.util.Scanner;

public class BTUD1 {
    /*
     * Xây dựng ứng dụng tính tiền vé xe bus, biết vé xe bus là 10000 VNĐ và:
     * - Trẻ con dưới 6 tuổi: miễn phí
     * - Thiếu nhi từ 6 - 18 tuổi: Giảm 50% giá vé
     * - Thanh niên từ 18 - 60 tuổi: giữ nguyên giá vé
     * - Người già trên 60 tuổi: Miễn phí
     * */
    public static void main(String[] args) {
        final float TICKET = 10000;
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap tuoi: ");
        int age = sc.nextInt();
        float price;
        if (age > 60 || age < 6) {
            price = 0;
        } else if (age < 18) {
            price = 0.5F * TICKET;
        }else {
            price = TICKET;
        }
        System.out.println("Gia ve la " + price + " dong");
    }
}
