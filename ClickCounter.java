public class ClickCounter{
	private int count;
	private int maxCount;
	
	public ClickCounter(int maxCount){
		this.maxCount = maxCount;
	}
	
	public int getCount(){
		return count;
	}
	
	public boolean isFull(){
		if(count == maxCount){
			return true;
		} return false;
	}
	
	public void click(){
		if (count < maxCount){
			count++;
		}
	}
	public void reset(){
		count = 0;
	}
	
	public String toString(){
		return "Count: " + count + "/" + maxCount;
	}
}
