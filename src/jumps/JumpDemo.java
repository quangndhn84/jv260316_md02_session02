package jumps;

public class JumpDemo {
    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            if (i == 2) {
                //break: Thoát khỏi swtich, vòng lặp
                //continue: Dừng vòng lặp hiện tại và chuyển sang vòng lặp tiếp theo
            }
            System.out.println("i = " + i);
        }
        int sum = addNumbers(5, 7);
        System.out.println("Tổng 2 số là: " + sum);
        System.out.println("Chương trình kết thúc");
    }

    public static int addNumbers(int firstNumber, int secondNumber) {
        int sum = firstNumber + secondNumber;
        return sum;
    }
}
