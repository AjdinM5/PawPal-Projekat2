package edu;
import edu.model.User;
import edu.service.UserService;
public class App {
    public static void main(String[] args) {
        UserService userService = new UserService();
        userService.register("voditelj", "voditelj123", "Voditelj", true);
        userService.register("volonter", "volonter123", "Volonter", false);
        userService.register("voditelj", "nesto", "Voditelj", true);

        System.out.println();
        System.out.println("Prijava voditelj/voditelj123 -> " + userService.login("voditelj", "voditelj123"));
        System.out.println("Prijava voditelj/pogresna -> " + userService.login("voditelj", "pogresna"));
        System.out.println("Prijava volonter/volonter123 -> " + userService.login("volonter", "volonter123"));

        System.out.println();
        System.out.println("Svi korisnici u bazi:");
        for (
User u : userService.getAllUsers()) {
        System.out.println("  " + u);
        }

                MongoDBConnection.closeConnection();
    }
            }