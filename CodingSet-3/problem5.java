public class problem5 {
    public static void main(String[] args) {
        class Account{
            int accNo;
            int bal;

            Account(int a,int b){
                accNo =  a;
                bal = b;
            }
        }
        class SavingsAccount extends Account{
            int interestRate;

            SavingsAccount(int a,int b, int r){
                super(a,b);
                interestRate = r;
            }
            void display(){
                System.out.println("interest : " + ((bal*interestRate) - bal) );
            }
        }
        SavingsAccount s1 = new SavingsAccount(123, 1000, 3);
        s1.display();
    }    
}
