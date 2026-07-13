
package Activity14_SarmientoVinceKristoffe;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("************************************");
        System.out.println("*      User Account Registration   *");
        System.out.println("************************************");
        System.out.println();

        System.out.print("Enter First Name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter Middle Name: ");
        String middleName = scanner.nextLine();

        System.out.print("Enter Last Name: ");
        String lastName = scanner.nextLine();

        System.out.print("Enter Address: ");
        String address = scanner.nextLine();

        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        UserAccount user = new UserAccount(
                firstName,
                middleName,
                lastName,
                address,
                email,
                password
        );

        System.out.println();
        System.out.println("--- User Account Created ---");
        System.out.println("Full Name: " + user.getFullName());
        System.out.println("Address: " + user.getAddress());
        System.out.println("Email: " + user.getEmail());
    }
    
}
