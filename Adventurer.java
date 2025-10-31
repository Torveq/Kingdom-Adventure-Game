package kingdom;

public abstract class Adventurer {
	private String name;
	private Item item;
	
	public Adventurer(String name, Item item) {
		this.name = name;
		this.item = item;
	}
	
	public abstract float calculatePower();
	
	public Item getItem() {
		return this.item;
	}
	
	public void setItem(Item itemin) {
		this.item = itemin;
	}
	
	@Override
	public String toString() {
		return this.name;
	}
}