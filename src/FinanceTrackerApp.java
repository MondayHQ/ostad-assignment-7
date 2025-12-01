import java.util.List;
import java.util.Scanner;
import java.util.LinkedList;

class Transaction {
    final private String id;
    private String type;
    private double amount;
    private String description;
    private String date;

    public Transaction(String id, String type, double amount, String description, String date) {
        this.id = id;
        this.type = type;
        this.amount = amount;
        this.description = description;
        this.date = date;
    }

    public String getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id='" + id + '\'' +
                ", type='" + type + '\'' +
                ", amount=" + amount +
                ", description='" + description + '\'' +
                ", date='" + date + '\'' +
                '}';
    }
}

public class FinanceTrackerApp {
    public static void main(String[] args) {
        List<Transaction> transactions = new LinkedList<>();

        int input = 0;
        Scanner scanner = new Scanner(System.in);

        do {
            System.out.println("\nPersonal Finance Tracker");
            System.out.println("------------------------");
            System.out.println("1) Add");
            System.out.println("2) View All");
            System.out.println("3) Update");
            System.out.println("4) Delete");
            System.out.println("5) Calculate Balance");
            System.out.println("6) Exit\n");

            System.out.print("Enter option: ");
            input = scanner.nextInt();
            scanner.nextLine();

            String id;
            String type;
            double amount;
            String description;
            String date;

            Transaction transaction = null;

            switch (input) {
                case 1:
                    while (true) {
                        System.out.print("Enter id: ");
                        id = scanner.nextLine();
                        String finalId = id;

                        List<Transaction> filteredTransactions = transactions.stream().filter(T -> T.getId().equals(finalId)).toList();
                        if (!filteredTransactions.isEmpty()) {
                            System.out.println("id exists, use a different id.");
                            continue;
                        }

                        break;
                    }

                    while (true) {
                        System.out.print("Enter type: ");
                        type = scanner.nextLine();

                        if (!type.equalsIgnoreCase("INCOME") && !type.equalsIgnoreCase("EXPENSE")) {
                            System.out.println("Invalid type. The type must be either INCOME or EXPENSE");
                            continue;
                        }

                        type = type.toUpperCase();

                        break;
                    }

                    while (true) {
                        System.out.print("Enter amount: ");
                        amount = scanner.nextDouble();
                        scanner.nextLine();

                        if (amount <= 0) {
                            System.out.println("Invalid amount. The amount must be greater than 0");
                            continue;
                        }

                        break;
                    }

                    System.out.print("Enter description: ");
                    description = scanner.nextLine();

                    System.out.print("Enter date (YYYY-MM-DD Example- 2025-12-25): ");
                    date = scanner.nextLine();

                    transactions.add(new Transaction(id, type, amount, description, date));
                    break;
                case 2:
                    for (Transaction T : transactions) {
                        System.out.println(T);
                    }

                    break;
                case 3:
                    System.out.print("Enter the id to update: ");
                    id = scanner.nextLine();

                    for (Transaction T : transactions) {
                        if (T.getId().equals(id)) {
                            transaction = T;

                            break;
                        }
                    }

                    if (transaction == null) {
                        System.out.println("id not found");
                    } else {
                        while (true) {
                            System.out.print("Enter updated type: ");
                            type = scanner.nextLine();

                            if (!type.equalsIgnoreCase("INCOME") && !type.equalsIgnoreCase("EXPENSE")) {
                                System.out.println("Invalid type. The type must be either INCOME or EXPENSE");
                                continue;
                            }

                            transaction.setType(type.toUpperCase());

                            break;
                        }

                        while (true) {
                            System.out.print("Enter updated amount: ");
                            amount = scanner.nextDouble();
                            scanner.nextLine();

                            if (amount <= 0) {
                                System.out.println("Invalid amount. The amount must be greater than 0");
                                continue;
                            }

                            transaction.setAmount(amount);

                            break;
                        }

                        System.out.print("Enter updated description: ");
                        description = scanner.nextLine();
                        transaction.setDescription(description);

                        System.out.print("Enter updated date (YYYY-MM-DD Example- 2025-12-25): ");
                        date = scanner.nextLine();
                        transaction.setDate(date);
                    }

                    break;
                case 4:
                    System.out.print("Enter the id to delete: ");
                    id = scanner.nextLine();

                    for (Transaction T : transactions) {
                        if (T.getId().equals(id)) {
                            transaction = T;

                            break;
                        }
                    }

                    if (transaction == null) {
                        System.out.println("id not found");
                    } else {
                        transactions.remove(transaction);
                    }

                    break;
                case 5:
                    double income = 0.0;
                    double expense = 0.0;

                    for (Transaction T : transactions) {
                        if (T.getType().equalsIgnoreCase("INCOME"))
                            income += T.getAmount();
                        else if (T.getType().equalsIgnoreCase("EXPENSE"))
                            expense += T.getAmount();
                    }

                    System.out.println("Current balance: " + (income - expense));

                    break;
                case 6:
                    break;
                default:
                    System.out.println("Invalid option!");
            }
        } while (input != 6);
    }
}
