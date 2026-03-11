import java.util.Scanner;

public class problem8 {
    public static void main(String[] args) {
        class Student {
            String name;
            double marks;

            Student(String n, double m){
                name = n;
                marks = m;
            }
            Student(){
                name = "";
                marks = 0;
            }
            
        }
        Student[] s1 = new Student[2];
        Scanner scan = new Scanner(System.in);

        double marksStore;

        for (int i = 0; i < s1.length; i++) {
            System.out.println("Enter name");
            String nameStore = scan.next();
            System.out.println("Enter Marks");
            marksStore = scan.nextDouble();
            s1[i] = new Student(nameStore, marksStore);

        }
        for (int i = 0; i < s1.length; i++) {
            System.out.println("Name : " + s1[i].name + "Marks : " + s1[i].marks);
        }
    }    
}
