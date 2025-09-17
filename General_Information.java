package javaPack;

public class General_Information {

	public static void main(String[] args) 
	{
		CollectInfo();
	}
	
	private static void CollectInfo()
	{
		Person personinfo = new Person("Mr.","Pigis");
		System.out.println("Hello " + personinfo.Fullname());
		System.out.println("Hello " + personinfo.FullnameUpper());
		System.out.println("Hello " + personinfo.FullnameLower());
		System.out.println("String length is " + personinfo.FullnameLength());
		System.out.println("You are " + personinfo.PersonAge() + " years old");
	}

}

