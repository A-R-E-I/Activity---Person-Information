package javaPack;

public class Person 
{
	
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
		return Fullname().toUpperCase();
	}
	
	public String FullnameLower()
	{
		return Fullname().toLowerCase();
	}
	
	public int FullnameLength()
	{
		return Fullname().length();
	}
	
	public int PersonAge()
	{
		int Birthyear = 2008;
		int PresentYear = 2025;
		int age = PresentYear - Birthyear;
		return age;
	}
	
}


