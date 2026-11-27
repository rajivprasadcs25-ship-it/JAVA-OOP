import transaction.Account;
import reports.TransactionReport;

public class Main {
    public static void main(String[] args) {

        Account acc = new Account(101, 5000);

        TransactionReport report = new TransactionReport();

        System.out.println("Initial Balance: " + acc.getBalance());

        acc.deposit(2000);

        acc.withdraw(1000);

        report.generateReport(acc);
    }
}
