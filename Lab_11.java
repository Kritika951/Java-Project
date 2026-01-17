package pac1;

import java.time.LocalDate;
import java.time.Month;
import java.time.Period;


public class Lab_11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LocalDate now = LocalDate.now();
		LocalDate bdy = LocalDate.of(2005, Month.JANUARY, 10);
		Period period = bdy.until(now);
		System.out.println(period);

	}

}
