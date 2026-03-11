import java.util.Scanner;

public class Game {
    public static void main(String[] args) {
        System.out.println("Enter a number");
        Scanner s1 = new Scanner(System.in);
        int num = s1.nextInt();
        int min = 1;
        int max = 100;
        int randomInt = (int) (Math.random() * (max - min + 1)) + min;
        int tries = 0;

        boolean result = false;

        while(!result){
            if(num < randomInt){
                System.out.println("Your no. is shorter");
                System.out.println("Enter a no. again");
                num = s1.nextInt();
                tries++;
            }
            else if(num > randomInt){
                System.out.println("Your no. is larger");
                System.out.println("Enter a no. again");
                num = s1.nextInt();
                tries++;
            }
            else{
                System.out.println("You win");
                result = true;
                tries++;
                System.out.print("No. of tries taken ");
                System.out.println(tries);
            }
        }
    }
}
