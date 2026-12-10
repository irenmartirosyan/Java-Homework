public class CardTransaction implements Transaction {

    @Override
    public void deposit(Account account, double amount) throws BankTransactionException {
        if (!(account instanceof CardAccount)) {
            throw new BankTransactionException("Account is not a card account.");
        }

        CardAccount cardAccount = (CardAccount) account;

        if (cardAccount.getCardStatus() == CardStatus.BLOCKED) {
            throw new BankTransactionException("Cannot deposit to a blocked card.");
        }

        cardAccount.setBalance(cardAccount.getBalance() + amount);
    }

    @Override
    public void withdraw(Account account, double amount)
            throws BankTransactionException, InsufficientFundsException {
        if (!(account instanceof CardAccount)) {
            throw new BankTransactionException("Account is not a card account.");
        }

        CardAccount cardAccount = (CardAccount) account;

        if (cardAccount.getCardStatus() == CardStatus.BLOCKED) {
            throw new BankTransactionException("Cannot withdraw from a blocked card.");
        }

        if (cardAccount.getBalance() < amount) {
            throw new InsufficientFundsException("Insufficient funds.");
        }

        cardAccount.setBalance(cardAccount.getBalance() - amount);
    }

    @Override
    public void transfer(Account fromAccount, Account toAccount, double amount)
            throws BankTransactionException, InsufficientFundsException {
        if (!(fromAccount instanceof CardAccount) || !(toAccount instanceof CardAccount)) {
            throw new BankTransactionException("Both accounts must be card accounts.");
        }

        CardAccount sourceCard = (CardAccount) fromAccount;
        CardAccount targetCard = (CardAccount) toAccount;

        if (sourceCard.getCardStatus() == CardStatus.BLOCKED) {
            throw new BankTransactionException("Source card is blocked.");
        }

        if (targetCard.getCardStatus() == CardStatus.BLOCKED) {
            throw new BankTransactionException("Target card is blocked.");
        }

        if (sourceCard.getBalance() < amount) {
            throw new InsufficientFundsException("Insufficient funds.");
        }

        sourceCard.setBalance(sourceCard.getBalance() - amount);
        targetCard.setBalance(targetCard.getBalance() + amount);
    }

    @Override
    public double checkBalance(Account account) throws BankTransactionException {
        if (!(account instanceof CardAccount)) {
            throw new BankTransactionException("Account is not a card account.");
        }

        CardAccount cardAccount = (CardAccount) account;
        return cardAccount.getBalance();
    }

    public void blockCard(CardAccount cardAccount) {
        cardAccount.setCardStatus(CardStatus.BLOCKED);
    }
}
