class Main1 {
    String bankName;
    String branch;
    int branchCode;

    public Main1(String bankName, String branch, int branchCode) {
        this.bankName = bankName;
        this.branch = branch;
        this.branchCode = branchCode;
    }

    public void createAccount(String accountHolder, int accountNumber, double balance) {
        System.out.println("Bank Account created");
        System.out.println("Account_Holder_Name: " + accountHolder);
        System.out.println("Account_Number: " + accountNumber);
        System.out.println("Opening_Balance: " + balance);
        System.out.println("Bank_Details: " + bankName +  branch );
    }

    public static void main(String[] args) {
        Main1 b1 = new Main1("ICICI Bank", "Branch1", 101);
        
        b1.createAccount("Person1", 1, 1000);
        Main1 b2 = new Main1("HDFC Bank", "Branch2", 201);
        b2.createAccount("user2", 2, 1000);
    }
}
