public class problem2 {
    public static void main(String[] args) {
        class Employee{
            String name;
            int basesalary;

            Employee(String n, int b){
                name = n;
                basesalary = b;
            }
        }
        class Manager extends Employee{
            int bonus;
            Manager(String n, int b,int bon){
                super(n,b);
                bonus = bon;
            }

            void totalSal(){
                int total = super.basesalary + bonus; 
                System.out.println("Total salary is : " + total );
            }

        }
        Manager m1 = new Manager("abc",1000 , 100);
        m1.totalSal();

    }
}
