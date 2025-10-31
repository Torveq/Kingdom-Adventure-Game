package kingdom;

// import java.lang.Record;
//import kingdom.ItemType;

public record Item(String name, float power, ItemType itemType) {
	@Override
	public String toString() {
		return itemType + " : " + name + " with " + power + " power";
	}
}