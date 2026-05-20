public class problem3 {
    public static void main(String[] args) {
        class ATM {
            int amount;
            int accNo;

            ATM(int a, int acc) {
                amount = a;
                accNo = acc;
            }
            void withdraw(String a) throws Exception {
                Integer.parseInt(a);
                if (Integer.parseInt(a) > amount) {
                    throw new Exception("Balance not available");
                } 
                else if (Integer.parseInt(a)  <= 0) {
                    throw new Exception("Amount must be greater than zero");
                } 
                
                else {
                    amount -= Integer.parseInt(a);
                    System.out.println("Deduction successful. Remaining: " + amount);
                }
            }
        }
        
        ATM myAtm = new ATM(1000, 12345);
        try {
            myAtm.withdraw("abc");
        } 
        catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        finally{};
    }
}
