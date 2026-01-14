package pac1;

import java.util.Scanner;

public class Lab_7 {
	String FirstName;
	String LastName;
	char Gender;

	
	public Lab_7(String fn, String ln, char g) {
		this.FirstName = fn;
		this.LastName = ln;
		this.Gender = g;
	}
	
	
	public String getFirstName() {
		return FirstName;
	}
	public void setFirstName(String firstName) {
		FirstName = firstName;
	}
	public String getLastName() {
		return LastName;
	}
	public void setLastName(String lastName) {
		LastName = lastName;
	}
	public char getGender() {
		return Gender;
	}
	public void setGender(char gender) {
		Gender = gender;
	}
	
	
	
	
		public static void main(String args[]) {
			Lab_7 user = new Lab_7("Kritika", "Soni", 'F');
			System.out.println(user.FirstName);
			System.out.println(user.LastName);
			System.out.println(user.Gender);
			
			Scanner sc = new Scanner(System.in); {
				System.out.println("Enter your phonr number:");
				String phoneno = sc.next();
				System.out.println(phoneno);
				if(phoneno.length() == 10) {
					System.out.println("phone number accepted");
				}
				else {
					System.out.println("phone number is not accepted");
				}
			}
				
		}
		
	
	

}


