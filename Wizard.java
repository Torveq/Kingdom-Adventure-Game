package kingdom;

public class Wizard extends Adventurer {
	public enum MagicType {FIRE, WATER, EARTH};
	private MagicType skill;
	
	public Wizard(String name, MagicType skill) {
		super(name, null);
		this.skill = skill;
	}
	
	@Override
	public float calculatePower() {
		if (this.getItem() != null) {
			if (skill.equals(MagicType.WATER)) {
				return this.getItem().power() * 1;
			}
			else if (skill.equals(MagicType.EARTH)) {
				return this.getItem().power() * 2;
			}
			else {
				return this.getItem().power() * 3;
			}
		}
		
		return 0.0f;
	}
	
	public MagicType getSkill() {
		return this.skill;
	}
}