package pac1;

public class Lab_10 {
	
	
	public static boolean islex(String s) {
		if(s == null || s.length() <= 1) return true;
		for(int i=1;i<s.length();i++) {
			if(s.charAt(i)<s.charAt(i-1)) {
				return false;
			}
		}return true;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println(islex("ddabcde"));
		

	}

}
