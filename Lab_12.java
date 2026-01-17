package pac1;


import java.util.Scanner;
import java.time.LocalDate;
import java.time.Period;

public class Lab_12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		try {
		
			System.out.println("Enter the first date");
			LocalDate d1 = LocalDate.parse(sc.nextLine());
			
			System.out.println("Enter the second date");
			LocalDate d2 = LocalDate.parse(sc.nextLine());
			
			Period diff = Period.between(d1,d2);
			

System.out.println("Difference: " 
            + diff.getYears() + " years, " 
            + diff.getMonths() + " months, " 
            + diff.getDays() + " days");
		}catch(Exception e) {
			System.out.println("invalid input");
		}

			
			
		}

	}

