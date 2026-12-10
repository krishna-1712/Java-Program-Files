
import java.sql.*;

public class DbConnection implements AtmOperationInterface{
    ATM atm = new ATM();


    @Override
    public void depositeAmount(double amount ,int accNo) throws Exception {
        String url = "jdbc:mysql://localhost:3306/ATM";
        String userName = "root";
        String Password ="root";

        Connection con = DriverManager.getConnection(url,userName,Password);

        String query = "UPDATE UserDetails SET Amount = Amount + ? WHERE AccNo = ?";


        PreparedStatement pst=con.prepareStatement(query);
        pst.setDouble(1,amount);
        pst.setInt(2,accNo);
        int rowsAffected = pst.executeUpdate();
if(rowsAffected >=0) {
    System.out.println("======================================================");
    System.out.println("Your Amount Suscessful Deposite");
    System.out.println("======================================================");
}
else {
    System.out.println("======================================================");
    System.out.println("Your Amount Not Deposite");
    System.out.println("======================================================");
}
        pst.close();
        con.close();
    }

    @Override
    public void withdrawAmount(double amount ,int accNo)throws Exception {

        String url = "jdbc:mysql://localhost:3306/ATM";
        String userName = "root";
        String Password ="root";

        Connection con = DriverManager.getConnection(url,userName,Password);

        String query = "UPDATE UserDetails SET Amount = Amount - ? WHERE AccNo = ? AND Amount >= ?";
        PreparedStatement pst = con.prepareStatement(query);
        pst.setDouble(1,amount);
        pst.setInt(2,accNo);
        pst.setDouble(3, amount);
        int rows = pst.executeUpdate();

        if (rows > 0) {
            System.out.println("======================================================");
            System.out.println("Your Amount Successfully Withdrawn!");
            System.out.println("======================================================");

        } else {
            System.out.println("======================================================");
            System.out.println("Insufficient Balance or Invalid Account Number!");
            System.out.println("======================================================");
        }

        pst.close();
        con.close();

    }

    @Override
    public void accountCreation(String userEnterName, int accountNumber, double depositeAmount, String location, int createPin) throws Exception {
        String url = "jdbc:mysql://localhost:3306/ATM";
        String userName = "root";
        String Password ="root";

        Connection con = DriverManager.getConnection(url,userName,Password);

        String query = "INSERT INTO UserDetails(UserName,AccNo,Amount,Location,pin) VALUES(?,?,?,?,?)";
        PreparedStatement pst = con.prepareStatement(query);
        pst.setString(1,userEnterName);
        pst.setInt(2,accountNumber);
        pst.setDouble(3,depositeAmount);
        pst.setString(4,location);
        pst.setInt(5,createPin);

        int rowsAffected = pst.executeUpdate();
        if(rowsAffected > 0){
            System.out.println("Account Create Successful");
        }
else {
            System.out.println("Your Account Not Created");
        }
    }

    @Override

    public void viewBalance(int accountNumber, int userPin) throws Exception {

        String url = "jdbc:mysql://localhost:3306/ATM";
        String userName = "root";
        String Password = "root";

        Connection con = DriverManager.getConnection(url, userName, Password);

        String query = "SELECT Amount FROM UserDetails WHERE AccNo = ? AND Pin = ?";

        PreparedStatement pst = con.prepareStatement(query);

        pst.setInt(1, accountNumber);
        pst.setInt(2, userPin);

        ResultSet rs = pst.executeQuery();

        if (rs.next()) {

            double balance = rs.getDouble("Amount");
            System.out.println("======================================================");
            System.out.println("Your Current Balance: ₹" + balance);
            System.out.println("======================================================");
        } else {
            System.out.println("======================================================");
            System.out.println("Invalid Account Number or PIN!");
            System.out.println("======================================================");
        }

        rs.close();
        pst.close();
        con.close();
    }

}



