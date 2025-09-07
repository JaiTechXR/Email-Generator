package emailapp;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

public class Email {
    public Scanner s = new Scanner(System.in); //Scanner class for that input from the user.

    //Setting Private variable for project.(security reason).
    private String fname;
    private String lname;
    private String dept;
    private String email;
    private String password;
    private int mailCapacity = 500;
    private String alter_email;

    //Constructor to receive firstname and last name and secure the original values.
    public Email(String fname, String lname) {
        this.fname = fname;
        this.lname = lname;
        System.out.println("New Employee: " + fname + lname);

        //Calling Methods
        this.dept = this.setDept();
        this.password = this.generate_password(8);
        this.email = this.generate_email();
    }

    //Generate email method.
    private String generate_email() {
        return this.fname.toLowerCase() + "." + this.lname.toLowerCase() + "@" + this.dept.toLowerCase() + ".company.com";
    }

    //Asking for department
    private String setDept() {
        System.out.println("Department codes \n1 for Sales \n2 for Development \n3 for Accounting \n0 for none");
        boolean flag = false;
        do {
            System.out.println("Enter Department codes");
            int choice = s.nextInt();
            switch (choice) {
                case 1:
                    return "Sales";
                case 2:
                    return "Development";
                case 3:
                    return "Accounts";
                case 4:
                    return "None";
                default:
                    System.out.println("Invalid choice please choice the value again: ");
            }
        }
        while (!flag);
        return null;

    }

    //Generate random password
    private String generate_password(int length) {
        Random r = new Random();
        String capital_character = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String small_character = "abcdefghijklmnopqrstuvwxyz";
        String number = "0123456789";
        String symbols = "!@#$%^&";
        String value = capital_character + small_character + number + symbols;
        String password = "";
        for (int i = 0; i < length; i++) {
            password = password + value.charAt(r.nextInt(value.length()));
        }
        return password;
    }

    public void set_password() {
        boolean password_change_flag = false;
        do {
            System.out.println("Do you want to change the password:");
            char choice = s.next().charAt(0);
            if (choice == 'Y' || choice == 'y') {
                password_change_flag = true;
                System.out.println("Enter current password:");
                String temp_password = s.next();
                if (temp_password.equals(this.password)) {
                    System.out.println("Enter new password:");
                    this.password = s.next();
                    System.out.println("Password changed successfully:");
                } else {
                    System.out.println("Incorrect Password:");
                }
            } else if (choice == 'N' || choice == 'n') {
                password_change_flag = false;
                System.out.println("Password changed option is cancelled:");

            } else {
                System.out.println("Enter valid choice:");
            }
        }
        while (!password_change_flag);
    }


    //Set email box capacity.
    public void set_mailCap() {
        System.out.println("Current capacity of mailbox" + mailCapacity);
        System.out.println("Enter new mailbox capacity");
        this.mailCapacity = s.nextInt();
        System.out.println("Mail Box capacity has changed");
    }

    //Set Alternative email.
    public void alternate_email() {
        this.alter_email = s.next();
        System.out.println("Alternative email is set");
    }

    //Display user Info
    public void getInfo() {
        System.out.println("Department: " + this.dept);
        System.out.println("Email: " + this.email);
        System.out.println("Password: " + this.password);
        System.out.println("Mail Capacity: " + this.mailCapacity + "Mb");
        System.out.println("Alternative Email: " + this.alter_email);
    }

    //Store in File
    public void storeFile(){
        try {
            FileWriter file = new FileWriter("UserInformation.txt");
            file.write("First Name:" +this.fname);
            file.append("Last Name: "+this.lname);
            file.append("Email: "+this.email);
            file.append("Password: "+this.password);
            file.append("Mail Box Capacity: "+this.mailCapacity);
            file.append("Alternative Email: "+this.alter_email);
            file.close();
            System.out.println("Storing information...");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    //Reading from file
    public void read_file(){
        try {
            FileReader read_file = new FileReader("UserInformation.txt");
            int i ;
            while ((i = read_file.read())!=-1){
                System.out.print((char)i);
            }
            read_file.close();
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}