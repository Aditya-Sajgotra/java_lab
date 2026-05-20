public class problem7 {
    public static void main(String[] args) {
        class Message {
            String str;

            Message(String s) {
                str = s;
            }

            void len() {
                System.out.println("Length is  : " + str.length());
            }

            void upper() {
                System.out.println("Upper Case  : " + str.toUpperCase());
            }
        }
        Message m1 = new Message("hello");
        m1.len();
        m1.upper();
    }
}
