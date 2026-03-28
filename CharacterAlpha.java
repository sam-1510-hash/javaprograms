import java.util.Scanner;

public class CharacterAlpha {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        char ch=sc.next().charAt(0);
        if((ch>='a' && ch<='z') || (ch>='A' && ch<='Z'))
        {
            System.out.println("Character is alphabet");
        }
        else{           
            
            System.out.println("Character is not alphabet");
        }
        sc.close();
    }
    
}
