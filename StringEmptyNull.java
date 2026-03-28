
public class StringEmptyNull {
    public static void main(String[] args) {
        String str=null;
        if(str==null)
        {
            System.out.println("String is null");
        }
        else if(str.isEmpty())
        {
            System.out.println("String is Empty");

        }
        else
        {
            System.out.println("String contains value");
        }
        
    }
    
}
