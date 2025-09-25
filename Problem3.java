import java.util.Scanner;

public class Problem3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a = sc.nextInt();

        int terms;
        if (a % 2 == 0) {
            terms = a - 1;   // make it previous odd
        } else {
            terms = a;       // keep as is if odd
        }

        int i = 1;
        int count = 0;
        while (count < terms) {
            System.out.print(i);
            if (count < terms - 1) {
                System.out.print(", ");
            }
            i += 2;
            count++;
        }
    }
}
