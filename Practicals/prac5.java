interface Print {
    void printData();
}

interface Show {
    void showMessage();
}

class Student implements Print, Show {
    String name;
    Student(String n){
        name=n;
    }

    public void printData() {
        System.out.println("Name is " + name);
    }

    public void showMessage() {
        System.out.println("Java Practical");
    }
}

public class prac5 {
    public static void main(String[] args) {
        Student s = new Student("abc");
        s.printData();
        s.showMessage();
    }
}
