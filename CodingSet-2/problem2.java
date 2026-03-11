public class problem2 {
    public static void main(String[] args) {
        class Rectangle{
            int length;
            int width;

            Rectangle(int l,int w ){
                length = l;
                width = w;
            }

            int area(){
                return length * width;
            }
        }

        Rectangle r1 = new Rectangle(5,4);
        System.out.println("Area is : " + r1.area());
    }
}
