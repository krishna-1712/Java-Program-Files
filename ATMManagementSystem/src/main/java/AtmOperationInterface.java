public interface AtmOperationInterface {
    public void depositeAmount(double amount,int accNo) throws Exception;
    public void withdrawAmount(double amount,int accNo)throws Exception;
    public void viewBalance(int accountNumber,int userPin)throws Exception;
    public void accountCreation(String userName,int accountNumber,double depositeAmount,String location,int createPin)throws Exception;

}
