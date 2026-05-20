public class problem4 {
    public static void main(String[] args) {
        class Product {
            String name;
            int price;

            Product(String n,int p){
                name =  n;
                price = p;
            }
            
        }
        class Electronics extends Product {
            int warrantyPeriod;
            
            Electronics(String n,int p,int w){
                super(n,p);
                warrantyPeriod = w;
            }

            void display(){
                System.out.println("Name "  + super.name + " warranty Period "  + warrantyPeriod + " price " + super.price );
            }
        }

        Electronics e1 = new Electronics("lamp" , 1000,2);
        e1.display();

    }    
}
