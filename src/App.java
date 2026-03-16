// App.java
import java.util.*;

public class App {
    public static void main(String[] args) {
        // Skapa användare
        User u1 = new User("Anna And", "anna90", "hemlig");
        User u2 = new User("Erik Bak", "ebak", "abc123");
        User u3 = new User("Tom To", "toto", "ssshhh");
        User u4 = new User("Maria", "M99", "vetej");

        // Skapa HashMap med user_name som nyckel
        Map<String, User> users = new HashMap<>();
        users.put(u1.getUser_name(), u1);
        users.put(u2.getUser_name(), u2);
        users.put(u3.getUser_name(), u3);
        users.put(u4.getUser_name(), u4);

        // Läs inloggningsinfo
        Scanner sc = new Scanner(System.in);
        System.out.print("Ange user_name: ");
        String username = sc.nextLine();
        System.out.print("Ange lösenord: ");
        String pass_wd = sc.nextLine();

        // Hämta användare direkt via nyckeln
        User user = users.get(username);
        if(user != null && user.getPass_word().equals(pass_wd)) {
            System.out.println("Du är inloggad, välkommen " + user);
        } else {
            System.out.println("Fel user eller passwd");
        }
        sc.close();
    }
}   