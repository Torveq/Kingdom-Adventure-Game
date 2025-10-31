package kingdom;

public class Elf extends Adventurer {
	private float accuracy;
	
	public Elf(String name, float accuracy) {
		super(name, null);
		
		if (accuracy > 100) {
			this.accuracy = 100;
		}
		else if (accuracy < 0) {
			this.accuracy = 0;
		}
		else {
			this.accuracy = accuracy;
		}
	}
	
	@Override
	public float calculatePower() {
		if (this.getItem() != null) {
			return (this.accuracy/100) * this.getItem().power();
		}
		
		return 0.0f;
	}
}