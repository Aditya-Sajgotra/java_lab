public class problem1 {
    public static void main(String[] args) {
        class Result{
            private double marks;
            Result(double m){
                marks=m;
            }
            void getMarks(){
                System.out.println(marks);
            }
            void setMarks(int m){
                marks = m;
            }
        }
        class Admin{
            void upMarks(Result r,  int m){
                r.setMarks(m);
            }
        }
        
        Result r = new Result(50.5);
        r.getMarks();
        Admin a = new Admin();
        a.upMarks(r, 60);
        r.getMarks();
    }    
}
