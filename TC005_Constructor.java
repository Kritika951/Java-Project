package pac1;


class Balance{
	String name;
	double bal;
	
	public Balance(String n , double b) {
		name = n;
		bal = b;
	}
	
	public void show() {
		if(bal>0) {
			System.out.println("Name:"+"$"+bal);
		}
	}
}

public class TC005_Constructor {
	
	public static void main(String args[]) {
		Balance obj = new Balance("kritika", 600000);
		obj.show();
	}

}
