import java.util.*;
import java.io.*;

public class bloodDonation {
    public static void main(String []args) {

        String nic = null;
        Scanner input = new Scanner(System.in);

        System.out.println("Did you donate blood before...\n\nIf it is YES press 1...\n\n\nIf it is NO press 2...");
        int status = input.nextInt();
        input.nextLine(); 

        if (status == 2) {
            try {
                System.out.println("Donor Information");
                System.out.println("What is your Full Name...?");
                String name = input.nextLine();
                System.out.println("How old are you...?");
                String age = input.nextLine();
                System.out.println("Your Gender..?(Male/Female)");
                String gender = input.nextLine();
                System.out.println("Enter your NIC...");
                nic = input.nextLine();
                BufferedWriter myWriter = new BufferedWriter(new FileWriter(nic + ".txt", true));
                System.out.println("Enter your address...?");
                String address = input.nextLine();
                System.out.println("Enter your telephone number...");
                String mobNumber = input.nextLine();
                System.out.println("Enter your E-mail address...");
                String eMail = input.nextLine();
                System.out.println("\n");
                System.out.println("Blood Donation Details...");
                System.out.println("\n");
                System.out.println("Your blood type...?");
                String type = input.nextLine();
                System.out.println("Donation Date..?(YYYY.MM.DD)");
                String dDate = input.nextLine();
                System.out.println("Donation location...");
                String location = input.nextLine();
                System.out.println("Donation time...");
                String time = input.nextLine();

                myWriter.write("Personal Information\n\nName:" + name + "\nAge:" + age + "\nGender:" + gender + "\nAddress:" + address + "\nTel:" + mobNumber + "\nE-mail:" + eMail + "\n____________________________________________________");
                myWriter.write("\nBlood donation details\n\nBlood Type:" + type + "\nDonation Date:" + dDate + "\nLocation:" + location + "\nAt:"+time+"\n____________________________________________________");
                myWriter.close();
                System.out.println("Data entered successfully...");
            } catch (Exception e) {
                System.out.println("Error...");
            }
        } else if (status == 1) {
            System.out.println("Enter your nic...");
            String enic = input.nextLine();
            File file = new File(enic + ".txt");
            if (file.exists()) {
                try {
                    System.out.println("Donation Date..?(YYYY.MM.DD)");
                    String dDate = input.nextLine();
                    System.out.println("Donation location...");
                    String location = input.nextLine();
                    System.out.println("Donation time...(h)");
                    String time = input.nextLine();
                    BufferedWriter myWriter = new BufferedWriter(new FileWriter(enic + ".txt", true));
                    myWriter.write("\nDonation Date: " + dDate + "\nLocation: " + location + "\nAt:"+time+"hours\n____________________________________________________");
                    System.out.println("Data written into "+enic+".txt successfully...");
                    myWriter.close();
                } catch (Exception e) {
                    System.out.println("Error");
                }
            } else {
                System.out.println("File not found");
            }
        } else {
            System.out.println("Invalid Input");
        }

        input.close();
    }
}
