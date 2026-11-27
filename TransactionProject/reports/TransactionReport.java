package reports;

import transaction.Account;

public class TransactionReport {

    public void generateReport(Account acc) {
        System.out.println("\n----- TRANSACTION REPORT -----");
        System.out.println("Account Number: " + acc.getAccountNumber());
        System.out.println("Available Balance: " + acc.getBalance());
        System.out.println("------------------------------");
    }
}