public class problem10 {
    public static void main(String[] args) {
        class Recharge {
            int mobileNo;
            int planAmount;

            Recharge(int a, int b) {
                mobileNo = a;
                planAmount = b;
            }
        }
        class DataRecharge extends Recharge {
            int dataLimit;

            DataRecharge(int a, int b, int l) {
                super(a, b);
                dataLimit = l;
            }

            void display() {
                System.out.println("mobile no " + mobileNo + " recharge : " + planAmount + " data limit " + dataLimit);
            }
        }

        DataRecharge p1 = new DataRecharge(1234567, 499, 1);
        p1.display();
    }
}
