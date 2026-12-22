
public class prime {

    public static void main(String[] args) {

        System.out.println("Prime numbers between 10 and 30:");

        for (int num = 20; num <= 30; num++) {

            int count = 0;

            for (int i = 1; i <= num; i++) {
                if (num % i == 0) {
                    count++;
                }
            }

            if (count == 2) {
                System.out.println(num);
            }
        }
    }
}
