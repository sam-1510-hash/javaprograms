import java.util.Scanner;

public class ArmstrongBetweenIntervals {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter start: ");
        int start = sc.nextInt();

        System.out.print("Enter end: ");
        int end = sc.nextInt();

        System.out.println("Armstrong numbers between " + start + " and " + end + " are:");

        for(int num = start; num <= end; num++) {

            int original = num;
            int sum = 0;
            int digits = 0;

            int temp = num;

            // Count digits
            while(temp != 0) {
                digits++;
                temp /= 10;
            }

            temp = num;

            // Calculate sum of powers
            while(temp != 0) {
                int digit = temp % 10;
                sum += Math.pow(digit, digits);
                temp /= 10;
            }

            if(sum == original) {
                System.out.print(num + " ");
            }
        }
        sc.close();
    }
}