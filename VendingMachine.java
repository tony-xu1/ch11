public class VendingMachine{
	private String name;
	private int amount, price, credit;
	private static int totalSold;
	
	public VendingMachine(String name, int amount, int price){
		this.name = name;
		this.amount = amount;
		this.price = price;
		this.credit = 0;
	}
	
	public static int getTotalSold(){
		return totalSold;
	}
	
	public int getCredit(){
		return credit;
	}
	
	public boolean insert(int amount){
		if (!isSoldOut()){
			credit += amount;
			return true;
		} return false;
	}
	
	public int purchase(){
		if (credit >= price && !isSoldOut()){
			amount--;
			int change = credit - price;
			totalSold++;
			credit = 0;
			return change;
		}return -1;
	}
	
	public boolean isSoldOut(){
		if (amount == 0){
			return true;
		} return false;
	}
	
	public int cancel(){
		int refund = credit;
		credit = 0;
		return refund;
	}
	
	public String toString(){
		return name + ": " + amount + " left @ " + price + " c, credit " + credit + " c";
	}

}
