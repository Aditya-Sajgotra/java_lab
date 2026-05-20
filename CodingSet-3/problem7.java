public class problem7 {
    public static void main(String[] args) {
        class Student{
            String name;
            int marks;

            Student(String a,int b){
                name =  a;
                marks = b;
            }
        }
        class Patient extends Student{
            String grade;

            Patient(String a,int b){
                super(a,b);
            }
            void compute(){
                if (marks >= 90){
                    grade = "A";
                }
                else if(marks >= 80 && marks < 90){
                    grade = "b";
                }
                else if(marks >= 70 && marks < 80){
                    grade = "c";
                }
                else if(marks >= 60 && marks < 70){
                    grade = "d";
                }
                else if(marks >= 50 && marks < 60){
                    grade = "e";
                }
                else{
                    grade = "f";
                }
            }
            void display(){
                compute();
                System.out.println("marks " +marks+ "Grade " + grade);
            }
        }

        Patient p1 = new Patient("abc", 20 );
        p1.display();
    }    
}
