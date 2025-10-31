package kingdom;

public class Hobbit extends Adventurer {
	private int strength;
	
	public Hobbit(String name, int strength) {
		super(name, null);
		this.strength = strength;
	}
	
	@Override 
	public float calculatePower() {
		if (this.getItem() != null) {
			return this.getItem().power() * this.strength;
		}
		
		return 0.0f;
	}
}