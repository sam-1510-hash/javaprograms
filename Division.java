import java.util.Scanner;

public class Division {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        int num1=sc.nextInt();
        int num2=sc.nextInt();
        int quot=num1/num2;
        int rem=num1%num2;
        System.out.println("Quotient:"+quot);
        System.out.println("Remainder:"+rem);
        sc.close();
    }
    
}
