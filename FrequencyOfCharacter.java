import java.util.Scanner;
public class FrequencyOfCharacter {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=new String();
        str=sc.next();
        char target_ch=sc.next().charAt(0);
        int count=0;
        for(int i=0;i<str.length();i++)
        {
            if(str.charAt(i)==target_ch)
            {
                count++;
            }
        }
        System.out.println("Frequency of character is: "+count);
sc.close();
    }
    
}
