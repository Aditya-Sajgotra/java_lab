public class problem4 {
    public static void main(String[] args) {
        class Book {
            String name;
            int price;

            Book(){
                name = "unknown";
                price = 0;
            }
            Book(String n, int p){
                name = n;
                price = p;
            }

           void display(){
            System.out.println("Name : " + name + " Price : " + price);
           }

        }
         Book b1 = new Book("Cpp", 100);
         b1.display();
    }    
}
