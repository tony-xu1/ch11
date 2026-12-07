public class Temperature{
	private double temperature;
	
	public Temperature(double temperature){
		this.temperature = temperature;
	}
	
	public static Temperature fromFahrenheit(double temp){
		Temperature t = new Temperature((temp - 32) * 5/9);
		return t;
	}
	
	public double getCelsius(){
		return temperature;
	}
	
	public double getFahrenheit(){
		return temperature * 9/5 + 32;
	}
	
	public void warm(double temp){
		temperature += temp;
	}
	
	public boolean warmerThan(Temperature temp){
		if(this.getCelsius() > temp.getCelsius()){
			return true;
		} return false;
	}
	
	public boolean isFreezing(){
		if (temperature < 0){
			return true;
		}
		return false;
	}
	
	public boolean equals(Temperature temp){
		if (temperature == temp.getCelsius()){
			return true;
		} return false;
	}
	
	public String toString(){
		return temperature + " C";
	}
}
