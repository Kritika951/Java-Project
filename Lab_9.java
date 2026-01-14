package pac1;

import java.util.Scanner;
import java.util.*;

public class Lab_9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Add the string to itself
		Scanner sc = new Scanner(System.in);
	        String a = sc.next();
			System.out.println(a.concat(a));
			
			
			//Replace odd positions with #
			StringBuilder sb = new StringBuilder();
			char[] b = a.toCharArray();
			for(int i=1;i<b.length;i++) {
				if(i%2!=0) {
					sb.append("#");
				}else {
					sb.append(b[i]);
				}
			}
				System.out.println(sb.toString());
				
				
				Set<Integer> set = new LinkedHashSet<>(sb.asList(a));
				System.out.println(set);
				
				
	//Change odd characters to upper case
	for(int i=0;i<a.length();i++) {
		if(i%2==0) {
			sb.append(Character.toUpperCase(a.charAt(i)));
		}else {
			sb.append(a.charAt(i));
		}
	}
	System.out.println(sb.toString());
		
			
		

	}
}


