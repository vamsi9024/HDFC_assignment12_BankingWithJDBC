package org.example;
import org.example.dao.AccountDAO;
import org.example.dao.CustomerDAO;

import org.example.dao.TransactionDAO;
import org.example.domain.Customer;
import org.example.domain.Transcation;
import org.example.domain.accounts.Account;
import org.example.domain.accounts.CurrentAccount;
import org.example.domain.accounts.SavingsAccount;
import org.example.domain.enums.AccountType;
import org.example.domain.enums.TranscationType;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws SQLException {

        Scanner sc = new Scanner(System.in);
        CustomerDAO customerDAO = new CustomerDAO();
        AccountDAO accountDAO = new AccountDAO();
        TransactionDAO transactionDAO = new TransactionDAO();

        System.out.println("🏦 Welcome to HDFC Mini Bank");

        while (true) {
            System.out.println("\nMain Menu:");
            System.out.println("1. Register Customer");
            System.out.println("2. Create Account");
            System.out.println("3. View Balance");
            System.out.println("4. Perform Transaction");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int option = Integer.parseInt(sc.nextLine());

            switch (option) {
                case 1 -> {
                    System.out.print("Enter Customer ID: ");
                    String customerId = sc.nextLine();
                    if (customerDAO.getCustomerById(customerId) != null) {
                        System.out.println("⚠️ Customer already exists.");
                        break;
                    }
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();
                    System.out.print("Enter DOB (yyyy-mm-dd): ");
                    LocalDate dob = LocalDate.parse(sc.nextLine());

                    Customer customer = new Customer(customerId, name, email, phone, dob);
                    customerDAO.saveCustomer(customer);
                    System.out.println("✅ Customer registered successfully!");
                }

                case 2 -> {
                    System.out.print("Enter Customer ID: ");
                    String customerId = sc.nextLine();
                    if (customerDAO.getCustomerById(customerId) == null) {
                        System.out.println("❌ Customer not found. Register first.");
                        break;
                    }

                    System.out.print("Choose Account Type (SAVINGS/CURRENT): ");
                    AccountType accountType = AccountType.valueOf(sc.nextLine().toUpperCase());
                    System.out.print("Enter Initial Deposit Amount: ");
                    BigDecimal initialBalance = new BigDecimal(sc.nextLine());

                    //String accountNo = UUID.randomUUID().toString().substring(0, 20); // Trim UUID
                    String accountNo=generateAccountNumber();
                    Account account = accountType == AccountType.SAVINGS ? new SavingsAccount() : new CurrentAccount();
                    account.setAccountNo(accountNo);
                    account.setCustomerId(customerId);
                    account.setBalance(initialBalance);

                    accountDAO.saveAccount(account, accountType.name());
                    System.out.println("✅ Account created successfully! Account No: " + accountNo);
                }

                case 3 -> {
                    System.out.print("Enter Account No: ");
                    String accountNo = sc.nextLine();
                    BigDecimal balance = accountDAO.getBalance(accountNo);
                    System.out.println("💰 Current Balance: ₹" + balance);
                }

                case 4 -> {
                    System.out.print("Enter Account No: ");
                    String accountNo = sc.nextLine();
                    BigDecimal currentBalance = accountDAO.getBalance(accountNo);
                    if (currentBalance.compareTo(BigDecimal.ZERO) == 0) {
                        System.out.println("❌ Account not found or zero balance.");
                        break;
                    }

                    System.out.println("Choose Transaction: 1.Deposit  2.Withdraw  3.View History");
                    int txnChoice = Integer.parseInt(sc.nextLine());

                    switch (txnChoice) {
                        case 1 -> {
                            System.out.print("Enter deposit amount: ");
                            BigDecimal amount = new BigDecimal(sc.nextLine());
                            accountDAO.updateBalance(accountNo, currentBalance.add(amount));
                            transactionDAO.saveTransaction(new Transcation(
                                    UUID.randomUUID().toString().substring(0, 20),
                                    accountNo,
                                    TranscationType.DEPOSIT.name(),
                                    amount,
                                    LocalDateTime.now()
                            ));
                            System.out.println("✅ Deposit successful");
                        }

                        case 2 -> {
                            System.out.print("Enter withdrawal amount: ");
                            BigDecimal amount = new BigDecimal(sc.nextLine());
                            if (currentBalance.compareTo(amount) < 0) {
                                System.out.println("❌ Insufficient balance");
                            } else {
                                accountDAO.updateBalance(accountNo, currentBalance.subtract(amount));
                                transactionDAO.saveTransaction(new Transcation(
                                        UUID.randomUUID().toString().substring(0, 20),
                                        accountNo,
                                        TranscationType.WITHDRAW.name(),
                                        amount,
                                        LocalDateTime.now()
                                ));
                                System.out.println("✅ Withdrawal successful");
                            }
                        }

                        case 3 -> {
                            List<Transcation> history = transactionDAO.getTransactionsByAccount(accountNo);
                            System.out.println("📄 Transaction History:");
                            for (Transcation txn : history) {
                                System.out.printf("%s | %s | ₹%.2f | %s\n",
                                        txn.getTxnId(),
                                        txn.getTxnType(),
                                        txn.getAmount(),
                                        txn.getTimestamp());
                            }
                        }

                        default -> System.out.println("❌ Invalid transaction choice.");
                    }
                }

                case 5 -> {
                    System.out.println("👋 Thank you for using HDFC Mini Bank!");
                    return;
                }

                default -> System.out.println("❌ Invalid option. Try again.");
            }
        }
    }

    public static String generateAccountNumber() {
        return "ACC" + System.currentTimeMillis();
    }
}