// Melissa Joyce  CIS-407  Week-5 Lab  CountriesListApp  08062026

package countriesList;

// to import utilities
import java.util.Scanner;

public class CountriesListApp 
{

	public static void main(String[] args) 
	{

		Scanner input = new Scanner(System.in);
		CountriesList myList = new CountriesList();  // Call the Constructor method to begin the program

		myList.displayWelcomeMessage();  // Calls the game opener message method

		int choice = 0;

		while (choice != 3) 
		{
			// User chooses a menu option to display, enter a country, or exit the program
			myList.displayMenu();
			choice = myList.getMenuOption();

			switch (choice) 
			{

			case 1:
				myList.listCountries();
				break;

			case 2:
				System.out.print("Enter country: ");
				String country = input.nextLine();
				myList.addCountry(country);
				break;

			case 3:
				System.out.println("Goodbye.");
				break;

			default:  // Message to user who chose an invalid option
				System.out.println("Invalid menu option. Please try again.");
				break;
			}

			System.out.println();
		}

		input.close();
	}
}
