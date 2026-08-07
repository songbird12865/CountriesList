// Melissa Joyce  CIS-407  Week-5 Lab   CountriesList   08062026

package countriesList;

// To import the ArrayList utility
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class CountriesList 
{

	// Storing the Data
	private ArrayList<String> countries;
	private int menuOption;
	private Scanner input;

	// Constructor to build the list of counmtries
	public CountriesList() 
	{
		countries = new ArrayList<String>();
		menuOption = 0;
		input = new Scanner(System.in);
	}

	// Displays the opening game message
	public void displayWelcomeMessage() 
	{
		System.out.println("Country List Manager");
		System.out.println();
	}

	// To Display the command menu options
	public void displayMenu() 
	{
		System.out.println("COMMAND MENU");
		System.out.println("1 - List countries");
		System.out.println("2 - Add a country");
		System.out.println("3 - Exit");
		System.out.println();
	}

	// Prompts the user for a menu number and returns it.
	// Error handling to ensure the user is within the parameters
	// Keeps asking until the user enters a whole number from 1 to 3.
	public int getMenuOption() 
	{
		boolean validEntry = false;

		while (!validEntry) 
		{
			System.out.print("Enter menu number: ");
			String line = input.nextLine();

			try 
			{
				menuOption = Integer.parseInt(line.trim());

				if (menuOption >= 1 && menuOption <= 3) 
				{
					validEntry = true;
				} 
				else 
				{
					System.out.println("Please enter an integer from 1 to 3.");
				}
			} catch (NumberFormatException e) {
				System.out.println("Please enter an integer from 1 to 3.");
			}
		}

		return menuOption;
	}

	// For loops to prevent duplicate entries in the list
	
	public boolean checkForCountry(String country) 
	{
		boolean found = false;

		for (int i = 0; i < countries.size(); i++) 
		{
			if (countries.get(i).equalsIgnoreCase(country)) 
			{
				found = true;
			}
		}

		return found;
	}

	// Adds a country to the list only if it does not already exist
	public void addCountry(String country) 
	{
		if (checkForCountry(country)) 
		{
			System.out.println("Country " + country + " already exists in list");
		} 
		else 
		{
			countries.add(country);
			System.out.println("Country " + country + " has been added.");
		}
	}

	// Sorts and lists the countries, or reports an empty list
	public void listCountries() 
	{
		if (countries.isEmpty())
		{

			System.out.println("No countries in the list.");
		} 
		else 
		{
			Collections.sort(countries);
			for (int i = 0; i < countries.size(); i++) 
			{
				System.out.println(countries.get(i));
			}
		}
	}
}
