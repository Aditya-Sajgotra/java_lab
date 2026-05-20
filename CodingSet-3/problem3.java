public class problem3 {
    public static void main(String[] args) {
        class  Vehicle {
            String vehicleNo;
            String ownerName;
            
            Vehicle(String n ,String o){
                vehicleNo = n;
                ownerName = o;
            }
        }
        class Car extends Vehicle{
            String model;
            String fuelType;

            Car(String n ,String o, String m, String f){
                super(n,o);
                model = m;
                fuelType = f;
            }

            void display(){
                System.out.println("No "  + super.vehicleNo + " owner "  + super.ownerName + " model " + model + " fueltype " + fuelType);
            }

        }
        Car c1 = new Car("abc", "xyz","mno","petrol");
        c1.display();

    }    
}
