import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Main {


    public static void main(String[] args) throws Exception {
        AtmOperationInterface atmOperationInterface = new Transaction();
        Scanner scan = new Scanner(System.in);
        //int AtmPin = 1234;
        System.out.println("======================================================");
        System.out.println("Welcome To Indian Bank");
        System.out.println("======================================================");
        System.out.print("Enter Your AccNumber:");
        String AccNumber = scan.nextLine();
        System.out.print("Enter Your Pin: ");
        int userPin = scan.nextInt();

        String url = "jdbc:mysql://localhost:3306/ATM";
        String userName = "root";
        String Password = "root";

        Connection con = DriverManager.getConnection(url, userName, Password);

        String query = "SELECT AccNo, Pin FROM UserDetails WHERE AccNo = ? AND Pin = ?";

        PreparedStatement pst = con.prepareStatement(query);
        pst.setInt(1, Integer.parseInt(AccNumber));
        pst.setInt(2, userPin);
        ResultSet result = pst.executeQuery();
        if (result.next()) {
            String userAccNo = result.getString("AccNo");

            System.out.println("Login Successful!");
        } else {
            System.out.println("Invalid Account Number OR Pin");

            return;
        }

             System.out.println("======================================================");
            System.out.println("Welcome to ATM Services");
            int choice = 0;
            while (choice != 5) {
                System.out.println("======================================================");
                System.out.println("1. Deposite.");
                System.out.println("2. Withdraw.");
                System.out.println("3. Balance Check.");
                System.out.println("4.Create New Account");
                System.out.println("5. Exit.");
                System.out.println("======================================================");
                System.out.print("Enter The Choice:");

                choice = scan.nextInt();
                switch (choice){


                    case 1:
                        System.out.println("======================================================");
                        System.out.println("You can able only 50000 only at a time");
                        System.out.println("======================================================");
                        System.out.print("Enter the Amount:");
                        double userDeposite = scan.nextInt();scan.nextLine();
                        System.out.print("Enter the AmountNumber:");

                        int accNo = scan.nextInt();
                        if(userDeposite >=0 && userDeposite <= 50000) {
                            atmOperationInterface.depositeAmount(userDeposite, accNo);
                        }
                    else {
                            System.out.println("======================================================");
                            System.out.println("Invalid Amount Place Enter Correct Amount");
                            System.out.println("======================================================");
                    }
                        break;
                    case 2:

                        System.out.print("Enter Your Amount:");
                        double withdrawalAmount = scan.nextInt();
                        System.out.print("Enter Your AccNo:");
                        int userAccNo = scan.nextInt();

                        atmOperationInterface.withdrawAmount(withdrawalAmount,userAccNo);
                        break;
                    case 3:

                        System.out.print("Enter Your AccNo: ");
                        int accountNumber = scan.nextInt();
                        System.out.print("Enter your Pin: ");
                        int UserPin = scan.nextInt();

                        atmOperationInterface.viewBalance(accountNumber,UserPin);

                        break;

case 4:
    System.out.println("======================================================");
    System.out.print("Enter Your userName: ");
    String userEnterName = scan.next();
    System.out.print("Enter Your accountNumber: ");
    int userAccountNumber = scan.nextInt();
    scan.nextLine();
    System.out.print("Enter Your depositeAmount: ");
    double depositeAmount = scan.nextDouble();
    scan.nextLine();
    System.out.print("Enert Your Location: ");
    String userLocation = scan.nextLine();
    System.out.print("To Create Your Pin: ");
    int userEnterPin = scan.nextInt();
    scan.nextLine();
    atmOperationInterface.accountCreation(userEnterName,userAccountNumber,depositeAmount,userLocation,userEnterPin);

break;


    case 5:
                        System.out.println("======================================================");
                        System.out.println("Collect Your Atm Card");
                        System.out.println("ThankYou Have a Nice Day!!");
                        System.out.println("======================================================");
                        break;
                    default:
                        System.out.println("======================================================");
                        System.out.println("Invalid Choice Please Select 1-5.");
                        System.out.println("======================================================");
                }



            }
        }
    }




