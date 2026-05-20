import java.util.*;

public class problem2 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        Scanner s1 = new Scanner(System.in);
        int index=  s1.nextInt();
        try{
            System.out.println(arr[index]);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Enter a valid index");
        }
    }
}
