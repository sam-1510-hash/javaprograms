import java.util.Scanner;

public class Table{

    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        int num=sc.nextInt();
        int result=0;
        int i;
        for(i=1;i<=10;i++)
        {
            result=num*i;
             System.out.println(num+"*"+i+"="+result);

        }
                sc.close();

    
}
}
