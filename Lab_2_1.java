package pac1;
 
 
class Person1 {
	   private String name;
	   private float age;
	   public Person1(String name, float age) {
	       this.name = name;
	       this.age = age;
	   }
	   // Getters and Setters
	   public String getName() {
	       return name;
	   }
	   public void setName(String name) {
	       this.name = name;
	   }
	   public float getAge() {
	       return age;
	   }
	   public void setAge(float age) {
	       this.age = age;
	   }
	   @Override
	   public String toString() {
	       return "Person{name='" + name + "', age=" + age + "}";
	   }
	   public void deposit(int i) {
		// TODO Auto-generated method stub
		
	   }
	}
 
 
  class Account {
	   private static long accCounter = 1000; // auto generation
	   private long accNum;
	   private double balance;
	   private Person1 accHolder;
	   private static final double MIN_BALANCE = 500.0;
	   public Account(Person1 kathy, double balance) {
	       this.accNum = ++accCounter;
	       this.accHolder = kathy;
	       if (balance >= MIN_BALANCE) {
	           this.balance = balance;
	       } else {
	           this.balance = MIN_BALANCE;
	           System.out.println("Minimum balance applied for account " + accNum);
	       }
	   }
	   public void deposit(double amount) {
	       if (amount > 0) {
	           balance += amount;
	       }
	   }
	   public void withdraw(double amount) {
	       if (balance - amount >= MIN_BALANCE) {
	           balance -= amount;
	       } else {
	           System.out.println("Withdrawal denied. Minimum balance must be maintained.");
	       }
	   }
	   public double getBalance() {
	       return balance;
	   }
	   // Getters
	   public long getAccNum() {
	       return accNum;
	   }
	   public Person1 getAccHolder() {
	       return accHolder;
	   }
	   @Override
	   public String toString() {
	       return "Account{" +
	               "accNum=" + accNum +
	               ", balance=" + balance +
	               ", accHolder=" + accHolder +
	               '}';
	   }
	}
 
public class Lab_2_1{
 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Person1 smith=new Person1("smith",20);
		Person1 kathy=new Person1("kathy",21);
		Account a1 = new Account(smith,2000);
		Account a2 = new Account(kathy,5000);
		smith.deposit(2000);
		kathy.deposit(4000);
		System.out.println(a1);
		System.out.println(a2);
		
		
		
		
 
	}
 
}
