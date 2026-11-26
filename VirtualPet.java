public class VirtualPet{
	
	private int hunger;
	private int happiness;
	private String name;
	
	//constructors
	public VirtualPet (String name){
		this.name = name;
		hunger = 5;
		happiness = 5;
	}
	
	public VirtualPet (String name, int hunger, int happiness){
		this.name = name;
		this.hunger = hunger;
		this.happiness = hunger;
	}
	
	//accessors
	public String getName(){
		return this.name;
	}
	
	public int getHunger(){
		return this.hunger;
	}
	
	public int getHappiness() {
		return this.happiness;
	}
	
	//mutators
	public void feed(){
		if (hunger >= 3){
			hunger -= 3;
		} else {
			hunger = 0;
		}
	}
	
	public void play(){
		if (hunger <= 9){
			hunger += 1;
		}
		
		if (happiness <= 8){
			happiness += 2;
		} else {
			happiness = 10;
		}
	}
	
	public boolean isHappy(){
		if (happiness >= 7 && hunger <= 4){
			return true;
		}
		return false;
	}
	
	public String toString(){
		return this.name + " (hunger " + hunger + ", happiness " + happiness + ")";
	}


}
