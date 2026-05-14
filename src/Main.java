import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args){

        //Banking program
        //welcome message
        System.out.println("****Banking Program****");
        //options
        boolean isWorking = true;
        int userInput;
        double balance = 0;
        while(isWorking){
            System.out.println("""
    1. Balance
    2. Deposit
    3. Withdraw
    4. Exit
""");
            //user input

            System.out.print("Enter your input(1-4): ");
            userInput = scanner.nextInt();
            switch (userInput){
                case 1 -> balance(balance);
                case 2 -> balance = balance + deposit();
                case 3 -> balance = balance - withdraw(balance);
                case 4 -> isWorking = false;
                default -> System.out.println("Invalid input");
            }
            //methods for the varying options
            //exit message
        }
        System.out.println("Hope you enjoyed your service😁");
    }
    static void balance(double balance){
        System.out.printf("Your balance is %.2f\n" ,balance);
    }
    static double deposit(){
        System.out.print("Enter an amount to deposit: ");
        double deposit_amount = scanner.nextDouble();
        if(deposit_amount < 0){
            System.out.println("Cannot deposit negatives");
            return 0;
        }
        else{

            return deposit_amount;
        }



    }
    static double withdraw(double balance){
        System.out.print("Enter a withdraw amount: ");
        double withdraw_amount = scanner.nextDouble();
        if(withdraw_amount > balance){
            System.out.println("Insufficient funds");
            return 0;
        }
        else if(withdraw_amount < 0){
            System.out.println("Cannot withdraw negatives");
            return 0;
        }
        else{

            return withdraw_amount;
        }


    }
}
