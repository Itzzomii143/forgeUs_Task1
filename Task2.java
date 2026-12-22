import java.util.*;
public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Customer customer = new Customer(1234,"sukinder");
        System.out.println("Banking Management System");
        System.out.println("Welcome "+customer.getName()+" customer Id :"+customer.getCustomer_id());
        System.out.println("your current balance is: "+customer.getBalance());
        System.out.println("Do you want to add or withdraw balance :(yes/no)");
        String add_withdraw_balance= sc.nextLine().trim().toLowerCase();
        if(add_withdraw_balance.equals("yes")){
            System.out.println(" enter (add) to add money \n enter (withdraw) to withdraw money.");
            String add_withdraw_money = sc.nextLine().trim().toLowerCase();
            if(add_withdraw_money.equals("add")){
                System.out.println("Enter the amount to add money:");
                double amount = sc.nextDouble();
                customer.add_balance(amount);
            }
            else if( add_withdraw_money.equals("withdraw")){
                System.out.println("Enter the money to withdraw:");
                double amount = sc.nextDouble();
                customer.withdraw_balance(amount);
            }
            else{
                System.out.println("you entered wrong option.");
            }
        }
        sc.nextLine();
        System.out.println("do you want see to final amount of any loan:(yes/No)");
        String answer = sc.nextLine().trim().toLowerCase();
        if("yes".equals(answer)){
        OUTER:
        while (true) {
            System.out.println("Enter 1 for personal loan. \n 2 for Credit card loan. \n 3 for both");
            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> {
                        System.out.println("enter the amount for Loan:");
                        Double loanAmount = sc.nextDouble();
                        if(loanAmount>0){
                        System.out.println("your total amount for personal loan after 9.99% interest on "+loanAmount+"is "+customer.personalLoan(loanAmount));
                        }
                        else{
                            System.out.println("negative amount is not allowed.");
                        }
                        break OUTER;
                    }
                case 2 -> {
                        System.out.println("enter the amount for Loan:");
                        Double loanAmount = sc.nextDouble();
                        if(loanAmount>0){
                            System.out.println("your total amount for personal loan after 15.00% interest on "+loanAmount+"is "+customer.creditcard_loan(loanAmount));

                        }
                         else{
                            System.out.println("negative amount is not allowed.");
                        }
                        break OUTER;
                    }
                case 3 -> {
                        System.out.println("enter the amount for Loan:");
                        Double loanAmount = sc.nextDouble();
                        if(loanAmount>0){
                            System.out.println("your total amount for personal loan of 9.99% interest on "+loanAmount+"rs is "+customer.personalLoan(loanAmount)+"\n your total amount for credit card loan of 15.00% on "+loanAmount+"rs is "+customer.creditcard_loan(loanAmount));
                        }
                         else{
                            System.out.println("negative amount is not allowed.");
                        }

                        break OUTER;
                    }
                default -> System.out.println("your choose the wrong number please enter the correct number.");
            }
        }
    }
    System.out.println("your current balance is : "+customer.getBalance());
    System.out.println("thank You. visit again.");


}
}

abstract class Loan{
  private double interest;
    double personalLoan(double amount){
        double total_amount = (interest*(amount/100))+amount; 
        return total_amount;
    }
    abstract double creditcard_loan(double amount);
}

class Customer extends Loan{

    private int customer_id;
    private String name;
    private double balance = 0;
    private final double personal_loan_interest = 9.99;
    private final double Creditcard_loan_interest = 15.00;

    public int getCustomer_id() {
        return customer_id;
    }
    
    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }
    

    public Customer(){

    }

    public Customer(int customer_id,String name){
        this.customer_id=customer_id;
        this.name=name;
    }
    
    public void add_balance(double amount){
        if(amount>0){
            balance+=amount;
        }
        else{
            System.out.println("Error! amount cannot be added, amount must be greater than 0");
        }
    }

    public void withdraw_balance(double amount){
        if(amount>0 && amount<=balance){
            balance -= amount;
        }
        else{
            System.out.println("Error! InSufficient Balance.");
        }
    }
    @Override
    double personalLoan(double amount){
        double total_amount = (personal_loan_interest*(amount/100))+amount; 
        return total_amount;
    }


    @Override
    double creditcard_loan( double amount) {
        double total_amount = (Creditcard_loan_interest*(amount/100))+amount; 
        return total_amount;
    }

    
    
}