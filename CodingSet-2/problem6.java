public class problem6 {
    public static void main(String[] args) {
        class Car {
            String brand;
            Integer price;

            Car(String b, Integer p) {
                brand = b;
                price = p;
            }

            Car() {
                this("unknown", 0);
            }
        }
        Car c1 = new Car();
        System.out.println("Brand : " + c1.brand + "Price : " + c1.price);
    }
}
