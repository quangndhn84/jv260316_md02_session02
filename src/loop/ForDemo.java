package loop;

public class ForDemo {
    public static void main(String[] args) {
        //SỬ DỤNG KHI BIẾT TRƯỚC SỐ LẦN LẶP
        //Tính và in tổng 20 nguyên đầu tiên từ 1
        /*
         * Kỹ thuật tính tổng
         * */
        int sum = 0;
        for (int i = 1; i <= 20; i++) {
            sum += i;
        }
        System.out.println("Tổng 20 số nguyên đầu tiên là: " + sum);
        //Tìm điểm trung bình trong khoảng từ 0-10 sử dụng vòng for
        int i,j;
        for (i = 0, j = 10; i < j; i++, j--) {

        }
        System.out.println("Điểm trung bình là: "+i);
    }
}
