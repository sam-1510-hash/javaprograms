import java.util.Arrays;

public class DictionaryOrder {
    public static void main(String[] args) {
        String[] arr = {"Banana", "Apple", "Mango", "Cherry"};

        Arrays.sort(arr);

        System.out.println("Sorted in Dictionary order:");
        for(String str : arr) {
            System.out.println(str);
        }
    }
}