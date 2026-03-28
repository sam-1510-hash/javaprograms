public class Whitespaces {
    public static void main(String[] args) {
        String str="J ava Pro gramming ";
        String withoutspaces=str.replaceAll("\\s","");
        System.out.println("Original: "+str);
        System.out.println("WithoutSpaces: "+withoutspaces);
    }
}
