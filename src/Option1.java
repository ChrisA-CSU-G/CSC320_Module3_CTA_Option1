import java.util.Scanner;


public class Option1 {
	public static void main(String[] args) {
		
		float taxRate;
		float taxOwed;
		int prettyTaxRate;
		try (Scanner userInput = new Scanner(System.in)) { //learned user input & try to fix scanner error
			System.out.println("Enter your weekly income and I’ll calculate your tax owed:");
			Float income = userInput.nextFloat();
			if (income < 500) { //referenced else if statements
				taxRate = 0.10f;
			} else if (income >= 500 && income < 1500) {
				taxRate = 0.15f;
			} else if (income >= 1500 && income < 2500) {
				taxRate = 0.20f;
			} else {
				taxRate = 0.25f;
			}
			
			taxOwed = income * taxRate;
			prettyTaxRate = (int) (taxRate * 100); //learned type casting
			System.out.println("Tax Rate: " + prettyTaxRate + "%");
			System.out.println("You owe: $" + taxOwed);
			
		}
		
	}
}

