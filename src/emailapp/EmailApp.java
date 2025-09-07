package emailapp;

import java.util.Scanner;

public class EmailApp {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter first name ");
        String f_name = s.next();
        System.out.print("Enter last name ");
        String l_name = s.next();

        //creating for object for Email class
        Email em1 = new Email(f_name,l_name);
        int choice = -1;
        do {
            System.out.println("\n*******\nEnter Your choice\n1. ShowInfo \n2. Change Password\n3. Change Mailbox capacity\n4. Set Alternative email\n5. Store Data\n6. Show Data\n7. Exit");
            choice = s.nextInt();
            switch (choice){
                case 1:
                    em1.getInfo();
                    break;
                case 2:
                    em1.set_password();
                    break;
                case 3:
                    em1.set_mailCap();
                    break;
                case 4:
                    em1.alternate_email();
                    break;
                case 5:
                    em1.storeFile();
                    break;
                case 6:
                    em1.read_file();
                    break;
                case 7:
                    System.out.println("Thank you for using applications");
                    break;
                default:
                    System.out.println("Select the valid option from above.");

            }
        }while (choice != 7);

    }
}
