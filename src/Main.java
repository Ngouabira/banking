import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        Account account = new Account();

        // A deposit of 1000 on 10-01-2012
        account.setOperationDate(LocalDate.of(2012, 1, 10));
        account.deposit(1000);

        // A deposit of 2000 on 13-01-2012
        account.setOperationDate(LocalDate.of(2012, 1, 13));
        account.deposit(2000);

        // A withdrawal of 500 on 14-01-2012
        account.setOperationDate(LocalDate.of(2012, 1, 14));
        account.withdraw(500);

        account.printStatement();
    }
}