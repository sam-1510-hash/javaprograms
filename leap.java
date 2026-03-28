import java.util.Scanner;

public class leap
{
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        int num=sc.nextInt();
        if(num%4==0)
        {
            System.out.println("Leap Year");

        }
        else{
            System.out.println("Not leap year");
        }
        sc.close();

    }
}