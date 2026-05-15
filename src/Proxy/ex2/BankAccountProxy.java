package Proxy.ex2;

public class BankAccountProxy implements BankAccount{
    private RealBankAccount realBankAccount;
    private String userRole;

    public BankAccountProxy(String userRole, double initialBalance) {
        this.userRole = userRole;
        this.realBankAccount = new RealBankAccount(initialBalance);
    }

    private boolean hashAccess() {
        return "Admin".equalsIgnoreCase(userRole);
    }

    @Override
    public void withdraw(double amount) {
        if (hashAccess()) {
            realBankAccount.withdraw(amount);
        } else {
            System.out.println("Access denied. Only Admin can withdraw.");
        }

    }

    @Override
    public void deposit(double amount) {
        realBankAccount.deposit(amount);

    }
}
