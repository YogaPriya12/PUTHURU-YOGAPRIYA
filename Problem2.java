import java.util.Scanner;

public class Problem2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a = sc.nextInt();

        int i = 1;
        int count = 0;
        while (count < a) {
            System.out.print(i);
            if (count < a - 1) {
                System.out.print(", ");
            }
            i += 2;
            count++;
        }
    }
}
