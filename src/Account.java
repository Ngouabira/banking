import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Account implements AccountService {

    private final List<Transaction> transactions = new ArrayList<>();
    private int balance = 0;
    private LocalDate operationDate;

    @Override
    public void deposit(int amount) {
        validateAmount(amount);
        addTransaction(amount);
    }

    @Override
    public void withdraw(int amount) {
        validateAmount(amount);
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance");
        }
        addTransaction(-amount);
    }

    @Override
    public void printStatement() {
        System.out.println("DATE | AMOUNT | BALANCE");

        int runningBalance = 0;

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        for (Transaction t : transactions) {
            runningBalance += t.getAmount();
            System.out.println(t.getDate().format(formatter) + " | " + t.getAmount() + " | "
                    + runningBalance);
        }
    }

    private void addTransaction(int amount) {
        LocalDate dateToUse = operationDate != null ? operationDate : LocalDate.now();
        transactions.add(new Transaction(amount, dateToUse));
        balance += amount;
    }

    private void validateAmount(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
    }

    public LocalDate getOperationDate() {
        return operationDate;
    }

    public void setOperationDate(LocalDate operationDate) {
        this.operationDate = operationDate;
    }
}
