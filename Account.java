import java.util.Scanner;

public class Account{

	public static double balance(double dep, double with){
		double initial_balance = 120.00;
		
		return  initial_balance + dep - with;
	
	}
	
	public static void options(){
		
		System.out.print("1. View balance ");
		System.out.print("2. Deposit. ");
		System.out.print("3. Withdraw ");
		System.out.print("4. Exit ");
		System.out.println();
	}
	
	public static void main(String[] args){
		System.out.println("Hello, welcome to Investment Bank");
		System.out.println();
		double deposit = 0.00;
		double withdrawal = 0.00;
		int option = 0;
		String pin = null;
		Scanner in = new Scanner(System.in);
		
		
		
		System.out.print("Enter your 5-digit PIN ");
		pin = in.nextLine();
		System.out.println();
		//System.out.println("your 5-digit PIN is " + pin);
		
		if(pin.length() == 5){
		
			options();
			System.out.println();
			System.out.print("Enter option: ");
			option = in.nextInt();
		}
		else{
			System.out.print("Incorrect pin entered");
		}
		System.out.println();
		
		
		
		
		if(option == 1){
			System.out.println("Your current balance is $" + balance(deposit,withdrawal) );
		}else if(option == 2){
			System.out.print("Enter the amount you want to deposit: ");
			deposit = in.nextDouble();
			System.out.print("Your current balance is: $"+  balance(deposit,0.0));
			
			
		}else if(option == 3){
			System.out.print("Enter the amount you want to withdraw: ");
			withdrawal = in.nextDouble();
			
			if(balance(0, withdrawal)<=0){
				System.out.println("Insufficient funds");
			}
			else{
				System.out.print("Your current balance is: $"+  balance(0, withdrawal));
			}
		}
		
		else{
			System.out.println("Thank you for visiting Investment Bank");
		}

	}
}
