public class problem1{
    
    public static void main(String[] args) {
        class Student{
        int roll;
        String name;

        Student(int r,String n){
            roll = r;
            name = n;
        }
    }
        Student s1 = new Student(1,"abc");

        System.out.println("Name : " + s1.name + "Roll : " + s1.roll);
    }
}