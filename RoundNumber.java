import java.util.Scanner;

public class RoundNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        double num=sc.nextDouble();
        int n=sc.nextInt();
        String result=String.format("%."+n+"f",num);
        System.out.println(result);
        sc.close();
    }
    
}
