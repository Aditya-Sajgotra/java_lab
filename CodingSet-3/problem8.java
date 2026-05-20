public class problem8 {
    public static void main(String[] args) {
        class Order{
            String orderID;
            int amount;

            Order(String a,int b){
                orderID =  a;
                amount = b;
            }
        }
        class OnlineOrder extends Order{
            int deliveryCharge;

            OnlineOrder(String a,int b,int d){
                super(a,b);
                deliveryCharge = d;
            }
            void display(){
                System.out.println("Total charges "  + (amount+deliveryCharge));
            }
        }

        OnlineOrder p1 = new OnlineOrder("abc", 200, 400);
        p1.display();
    }    
}
