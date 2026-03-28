import java.util.Scanner;

public class SumNatural{

    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        int num=sc.nextInt();
        int sum=num*(num+1)/2;

        /*for(int i=1;i<=num;i++)
        {
            sum=sum+i;
        }*/
        System.out.println(sum);
                sc.close();

    }
}