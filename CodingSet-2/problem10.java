public class problem10 {
    public static void main(String[] args) {
        class Sentence{
            String sen;

            Sentence(String s){
                sen = s;
            }

            int totalWords(){
                String[] words = sen.split(" "); 
                return words.length;
            }
        }
        Sentence s1 = new Sentence("Hello Java");
        System.out.println("Total words : " + s1.totalWords());

    }    
}
