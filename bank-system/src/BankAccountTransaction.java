public class BankAccountTransaction implements Transaction {

    @Override
    public void deposit(Account account, double amount) throws BankTransactionException {
        if (!(account instanceof BankAccount)) {
            throw new BankTransactionException("Account is not a bank account.");
        }

        BankAccount bankAccount = (BankAccount) account;

        if (bankAccount.getBankAccountType() != BankAccountType.DEBIT) {
            throw new BankTransactionException("Deposit is allowed only for debit accounts.");
        }

        bankAccount.setBalance(bankAccount.getBalance() + amount);
    }

    @Override
    public void withdraw(Account account, double amount)
            throws BankTransactionException, InsufficientFundsException {
        if (!(account instanceof BankAccount)) {
            throw new BankTransactionException("Account is not a bank account.");
        }

        BankAccount bankAccount = (BankAccount) account;

        if (bankAccount.getBankAccountType() != BankAccountType.CREDIT) {
            throw new BankTransactionException("Withdrawal is allowed only for credit accounts.");
        }

        if (bankAccount.getBalance() < amount) {
            throw new InsufficientFundsException("Insufficient funds.");
        }

        bankAccount.setBalance(bankAccount.getBalance() - amount);
    }

    @Override
    public void transfer(Account fromAccount, Account toAccount, double amount)
            throws BankTransactionException, InsufficientFundsException {
        if (!(fromAccount instanceof BankAccount) || !(toAccount instanceof BankAccount)) {
            throw new BankTransactionException("Both accounts must be bank accounts.");
        }

        BankAccount sourceAccount = (BankAccount) fromAccount;
        BankAccount targetAccount = (BankAccount) toAccount;

        if (sourceAccount.getBankAccountType() != BankAccountType.DEBIT
                || targetAccount.getBankAccountType() != BankAccountType.CREDIT) {
            throw new BankTransactionException("Transfer must be from a debit account to a credit account.");
        }

        if (sourceAccount.getBalance() < amount) {
            throw new InsufficientFundsException("Insufficient funds.");
        }

        sourceAccount.setBalance(sourceAccount.getBalance() - amount);
        targetAccount.setBalance(targetAccount.getBalance() + amount);
    }

    @Override
    public double checkBalance(Account account) throws BankTransactionException {
        if (!(account instanceof BankAccount)) {
            throw new BankTransactionException("Account is not a bank account.");
        }

        BankAccount bankAccount = (BankAccount) account;
        return bankAccount.getBalance();
    }
}
