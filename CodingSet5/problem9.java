import java.util.*;

class Password {
    public static void checkPassword(String s) throws InvalidPassword {
        if (s.length() < 8) {
            throw new InvalidPassword("Length must be larger than 8");
        } else if (!(s.matches(".*\\d.*"))) {
            throw new InvalidPassword("Password must contain digits");
        } else {
            System.out.println("Good password");
        }

    }
}

class InvalidPassword extends Exception {
    InvalidPassword(String m) {
        super(m);
    }
}

public class problem9 {
    public static void main(String[] args) {
        String pass = "abc123rdfg";
        try {
            Password.checkPassword(pass);
        } catch (InvalidPassword e) {
            System.out.println(e.getMessage());
        }
        // System.out.println(pass.matches(".*\\d.*") + pass);

    }
}
