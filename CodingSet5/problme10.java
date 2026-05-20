public class problme10 {
    public static void main(String[] args) {
        class err extends Exception {
            err(String m) {
                super(m);
            }
        }
        class Result {
            int m1, m2, m3, m4, m5;

            Result(int a1, int a2, int a3, int a4, int a5) {
                m1 = a1;
                m2 = a2;
                m3 = a3;
                m4 = a4;
                m5 = a5;
            }

            void marksCheck() throws err {
                if (m1 < 0 || m1 > 100) {
                    throw new err("MArks error");
                } else if (m2 < 0 || m2 > 100) {
                    throw new err("MArks error");
                } else if (m3 < 0 || m3 > 100) {
                    throw new err("MArks error");
                } else if (m4 < 0 || m4 > 100) {
                    throw new err("MArks error");
                } else if (m5 < 0 || m5 > 100) {
                    throw new err("MArks error");
                }

            }

            void avg() {
                System.out.println((m1 + m2 + m3 + m4 + m5) / 5);
            }

        }
        Result r1 = new Result(10, 50, 60, 70, 70);
        try {
            r1.marksCheck();
            r1.avg();
        } catch (err e) {
            System.out.println(e.getMessage());
        }
    }
}
