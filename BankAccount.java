package Com.tka;

public class BankAccount {
	private double depositeamount;
	private double withdrawamt;

	public void setdepositeamount(double depositeamount) {
		this.depositeamount= depositeamount; 
	}
	public double getdepositeamount() {
		return depositeamount;
	}
	public void getwithdrawamount( double withdrawamt) {
		this.withdrawamt=withdrawamt;
	}

	public double setwithdrawamt() {
		return withdrawamt;
	}
	public double getbalance(){
		return depositeamount-withdrawamt;
	}
	
	 {
		
		
	}
}
	

