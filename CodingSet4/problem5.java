public class problem5 {
    public static void main(String[] args) {
        class Patient {
            private int patientId;
            protected String disease;
            void getDetails(){
                System.out.println("Id"  + patientId + "Disease"  +disease);
            }
            int getid(){
                return patientId;
            }
            Patient(int i, String d){
                patientId = i;
                disease = d;
            }
        }
        class DocAccess extends Patient{
            DocAccess(int i, String d){
                super(i,d);
            }
            void seeDisease(Patient p){
                System.out.println(p.disease);
            }
            void seeId(Patient p){
                System.out.println(p.getid());
            }
        }
        Patient p = new Patient(123, "disease");
        DocAccess d1 = new DocAccess(123, "disease");
        d1.seeDisease(p);
        d1.seeId(p);
        
    }
    
}
