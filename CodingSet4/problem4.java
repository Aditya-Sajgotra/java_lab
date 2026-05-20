public class problem4 {
    public static void main(String[] args) {
        class InvalidNameException extends Exception{
            InvalidNameException(String message){
                super(message);
            } 
        }
        class InvalidAgeException extends Exception{
            InvalidAgeException(String message){
                super(message);
            } 
        }
        class InvalidEmailException extends Exception{
            InvalidEmailException(String message){
                super(message);
            } 
        }
        class Reg{
            String name;
            int age;
            String email;
            Reg(){
                name = "";
                age = 0;
                email = "";
            }

            void set(String n, int a, String e) throws Exception{
                if("" == n){
                    throw new InvalidNameException("Name cannot be empty");
                }
                else if(a < 18){
                    throw new InvalidAgeException("AGe cannt be below 18"); 
                }
                else if(!e.contains("@")){
                    throw new InvalidEmailException("Email must contain @"); 
                }
                else{
                    name = n;
                    age = a;
                    email = e;
                }
            }

        }
        try{
            Reg r1 = new Reg();
            r1.set("",12,"abc@gmail");
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}
