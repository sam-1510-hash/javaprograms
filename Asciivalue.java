import java.util.Scanner;

public class Asciivalue {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        char ch=sc.next().charAt(0);
        int Asciivalue=ch;
        System.out.println("Ascii value of " +ch+ " is " +Asciivalue);
        sc.close();
        
    }
    
}
