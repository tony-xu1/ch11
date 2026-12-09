public class Hero{
	private String name;
	private int maxHp, power, hp;
	private static int heroCount;
	
	public Hero(String name, int maxHp, int power){
		this.name = name;
		this.maxHp = maxHp;
		this.power = power;
		hp = maxHp;
		heroCount++;
	}
	
	public String getName(){
		return name;
	}
	
	public int getHp(){
		return hp;
	}
	
	public int getPower(){
		return power;
	}
	
	public static int getHeroCount(){
		return heroCount;
	}
	
	public boolean isDefeated(){
		if (hp == 0){
			return true;
		} return false;
	}
	
	public void takeDamage(int amount){
		if (hp >= amount){
			hp -= amount;
		} else {
			hp = 0;
		}
	}
	
	public void heal(int amount){
		if (!isDefeated()){
			if (amount <= maxHp - hp){
				hp += amount;
			} else {
				hp = maxHp;
			}
		}
	}
	
	public boolean attack(Hero target){
		if (this.isDefeated() || target.isDefeated() || this == target){
			return false;
		} if (this.power <= target.hp){
			target.hp -= this.power;
		} else {
			target.hp = 0;
		}return true;
	}
	
	public String toString(){
		if (!isDefeated()){
			return name + "[HP " + hp + "/" + maxHp + "]";
		}
		return name + "[DEFEATED]";
	}
}
