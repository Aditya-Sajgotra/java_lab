public class problem6 {
    public static void main(String[] args) {
        class Person{
            String name;
            int age;

            Person(String a,int b){
                name =  a;
                age = b;
            }
        }
        class Patient extends Person{
            String disease;
            String assignedDoc;

            Patient(String a,int b, String d,String ad){
                super(a,b);
                disease = d;
                assignedDoc = ad;
            }
            void display(){
                System.out.println("Patient name " + name + " age : " + age + " Disease "  +disease + " Assigned doc " + assignedDoc);
            }
        }

        Patient p1 = new Patient("abc", 20, "cancer", "mno");
        p1.display();
    }    
}
