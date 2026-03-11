public class problem3 {
    public static void main(String[] args) {
        class Employee{
            String name;
            String designation;
            int salary;

            Employee(String n, String d, int s){
                name = n;
                designation = d;
                salary = s;
            }

            void display(){
                System.out.println("Name : " + name + " Designation : " + designation + " Salary : " + salary);
            }
        }

        Employee e1 = new Employee("Abc","Manager" ,100000 );
        e1.display();
    }    
}
