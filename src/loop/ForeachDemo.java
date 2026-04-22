package loop;

public class ForeachDemo {
    public static void main(String[] args) {
        int[] numbers = {1, 3, 5, 7, 9};
        //In ra các phần tử có giá trị chia hết cho 3
        System.out.println("Các phần tử chia hết cho 3 là:");
        for (int element : numbers) {
            if (element % 3 == 0) {
                System.out.printf("\t %d", element);
            }
        }
    }
}
