import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        double balance = 1000.0; // default balance
        int userOption;
        do{
            System.out.println("\n========= ATM =========");
            System.out.println("1: Check balance"
                    + "\n" + "2: Add money"
                    + "\n" + "3: Withdraw money"
                    + "\n" + "4: Exit");

            Scanner scanner = new Scanner(System.in);
            userOption =  scanner.nextInt();
            switch (userOption){
                case 1:
                    System.out.println("Your balance: " + balance);
                    break;

                case 2:
                    System.out.print("How much you want to add? " );
                    double amountAdd = scanner.nextDouble();
                    balance = balance + amountAdd;
                    System.out.println("Your new balance: " + balance);
                    break;

                case 3:
                    System.out.print("How much would you like to withdraw? ");
                    double amountWithdraw = scanner.nextDouble();
                    if(balance > amountWithdraw){
                        balance = balance - amountWithdraw;
                    }
                    System.out.println("Your new balance: " + balance);
                    break;
                case 4:
                    System.out.println("Exiting... ");
                    break;

                default:
                    System.out.println("Something went wrong, try again");
                    continue;
            }

        } while (userOption != 4);
    }
}