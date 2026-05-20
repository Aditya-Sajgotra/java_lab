import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class problem5 {
    public static void main(String[] args) {
        try{
            FileReader fr = new FileReader("./hello.txt");
            int i;
            while ((i=fr.read()) != -1) {
                System.out.println((char)i);
            }
            fr.close();
        }
        catch(IOException e){
            System.out.println("unable to read file");
        }
        
    }
}
