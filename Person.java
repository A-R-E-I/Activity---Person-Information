package javaPack;

import java.time.LocalDate;
import java.util.Scanner;

public class Person 
{
	Scanner input = new Scanner(System.in);
	
	private String firstname;
	private String lastname;
	
	public Person(String fname, String lname) 
	{
		this.firstname = fname;
		this.lastname = lname;
	}
	
	public String Fullname() 
	{
		String completename;
		completename = firstname + " " + lastname;
		return completename;
	}
	
	public String FullnameUpper()
	{
		String completename;
		completename = firstname + " " + lastname;
		return completename.toUpperCase();
	}
	
	public String FullnameLower()
	{
		String completename;
		completename = firstname + " " + lastname;
		return completename.toLowerCase();
	}
	
	public int FullnameLength()
	{
		String completename;
		completename = firstname + " " + lastname;
		return completename.length();
	}
	
	public int PersonAge()
	{
		System.out.print("Enter year of birth: ");
		int Birthyear = input.nextInt();
		int PresentYear = LocalDate.now().getYear();
		int age = PresentYear - Birthyear;
		return age;
	}
	
}
