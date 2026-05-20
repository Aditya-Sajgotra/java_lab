public class problem1 {
    public static void main(String[] args) {
        class Person {
            public String name;
            public int age;
            Person(String n,int a){
                name = n;
                age = a;
            }
            
        }
        class Student extends Person{
            int roll;
            String course;

            Student(String n , int a, int r, String c){
                super(n,a);
                roll = r;
                course = c;
            }
            public void display(){
                System.out.println("Name is " + super.name + " Age "  +super.age + " roll " + roll + " Course "  +course );
            }
        }

        Student s1 = new Student("abc",20,1,"java");
        s1.display();
    }
}
