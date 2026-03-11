public class problem5 {
    public static void main(String[] args) {
        class Student {
            int[] marks;

            Student(int[] arr) {
                marks = arr;
            }

            void avg() {
                int total = 0;
                for (int i = 0; i < marks.length; i++) {
                    total += marks[i];
                }
                System.out.println("Average : " + total / marks.length);
            }
        }
        int[] arr = { 1, 2, 3, 4, 5 };
        Student s1 = new Student(arr);

        for (int i : s1.marks) {
            System.out.println(i);
        }
        s1.avg();
    }

}
