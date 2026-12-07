public class VendingMachine{
	private String name;
	private int amount, price;
	private static int credit, totalSold;
	
	public VendingMachine(String name, int amount, int price){
		this.name = name;
		this.amount = amount;
		this.price = price;
	}
	
	public static int getTotalSold(){
		return totalSold;
	}
	
	public int getCredit(){
		return credit;
	}
	
	public int insert (int amt){
		credit += amt;
		return credit;
	} 
	
	public int purchase(){
		if (credit >= price){
			amount--;
			totalSold++;
			credit =- price;
			return credit;
		} return -1;
	}
	
	public boolean isSoldOut(){
		if (amount == 0){
			return true;
		} return false;
	}
	
	public int cancel(){
		amount++;
		totalSold--;
		credit += price;
		return credit;
	}
	
	public String toString(){
		return name + ": " + amount + " left @ " + price + "c, credit " + credit + "c";
	}
}
