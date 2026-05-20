public class problem9 {
    public static void main(String[] args) {
        class Book{
            String title;
            String author;

            Book(String a,String b){
                title =  a;
                author = b;
            }
        }
        class IssuedBook extends Book{
            String issueDate;
            String returnDate;

            IssuedBook(String a,String b, String i, String r){
                super(a,b);
                issueDate =  i;
                returnDate = r;
            }

            void display(){
                System.out.println("book name " + title + " author : " + author + " Issue Date "  +issueDate + " reutrn date " + returnDate);
            }
        }

        IssuedBook p1 = new IssuedBook("abc", "me", "20 nov", "1 dec");
        p1.display();
    }    
}
