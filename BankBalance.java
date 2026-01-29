package Com.tka;

public class BankBalance {

	public static void main(String[] args) {
	 BankAccount b=new BankAccount();
	 b.setdepositeamount(90000);
	 b.getwithdrawamount(7666);
	 System.out.println("Band deposite="+b.getdepositeamount());
	 System.out.println("Wuthdraw in bank="+b.setwithdrawamt());
	 System.out.println("Banks balance="+b.getbalance());

	}

}
