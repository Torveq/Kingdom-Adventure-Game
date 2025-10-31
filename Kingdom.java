package kingdom;

import java.util.Queue;
import java.util.LinkedList;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Stream;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Comparator;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.util.Map;
import java.util.HashMap;
import java.lang.Integer;

public class Kingdom {
	private List<Adventurer> fellowship = new ArrayList<>();
	private List<Item> storage = new ArrayList<>();
	
	public Kingdom(List<Adventurer> fellowship, List<Item> storage) {
		this.fellowship = fellowship;
		this.storage = storage;
	}
	
	public Kingdom() {}
	
	public List<Adventurer> getFellowship() {
		return this.fellowship;
	}
	
	public void addAdventurer(Adventurer advin) {
		fellowship.add(advin);
	}
	
	public Adventurer removeAdventurer(int index) {
		Adventurer adv = fellowship.get(index);
		fellowship.remove(index);
		return adv;
	}
	
	public void addItem(Item itemin) {
		storage.add(itemin);
	}
	
	public void removeItem(Item itemin) {
		storage.remove(itemin);
	}
	
	public List<Adventurer> assignItems() {
		List<Adventurer> assignedAdv = new ArrayList<>();
		
		for (Adventurer adv : fellowship) {
			if (adv.getItem() == null) {
				ItemType IT;
				if (adv instanceof Hobbit) {
					IT = ItemType.HANDHELD;
				}
				else if (adv instanceof Elf) {
					IT = ItemType.RANGED;
				}
				else {
					IT = ItemType.MAGICAL;
				}
				
				for (Item item : storage) {
					if (item.itemType().equals(IT)) {
						adv.setItem(item);
						removeItem(item);
						assignedAdv.add(adv);
						break;
					}
				}
			}
			
			if (storage.isEmpty()) {
				break;
			}
		}
		
		return assignedAdv;
	}
	
	public static List<Adventurer> importAdventurersFromCSV(String file) throws IOException, FileNotFoundException {
		List<Adventurer> result = new ArrayList<>();
		
		try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
			String line = reader.readLine();
			
			while ((line = reader.readLine()) != null) {
				String[] fields = line.split(",");
				
				String name = fields[0].trim();
				String type = fields[1].trim();
				String extra = fields[2].trim();
				
				switch (type) {
					case "Hobbit":
						int strength = Integer.parseInt(extra);
						result.add(new Hobbit(name, strength));
						break;
					case "Elf":
						float accuracy = Float.parseFloat(extra);
						result.add(new Elf(name, accuracy));
						break;
					case "Wizard":
						Wizard.MagicType MT = Wizard.MagicType.valueOf(extra);
						result.add(new Wizard(name, MT));
						break;
					default:
						throw new IllegalArgumentException();
				}
			}
		}
		catch (IllegalArgumentException e) {
			throw new IllegalArgumentException();
		}
		catch (Exception e) {
			throw e;
		}
		
		return result;
	}
	
	private boolean isGardener(Adventurer advin) {
		if (advin instanceof Wizard) {
			return ((Wizard)advin).getSkill().equals(Wizard.MagicType.EARTH) || ((Wizard)advin).getSkill().equals(Wizard.MagicType.WATER);
		}
		
		return false;
	}
	
	public Stream<Adventurer> getGardeningWizards(int powerThreshold) {
		return fellowship.stream()
				         .filter(adv -> isGardener(adv))
						 .filter(adv -> adv.calculatePower() >= powerThreshold);
	}
	
	public Queue<Adventurer> feedFellowship() {
		List<Adventurer> feedingQueue = new ArrayList<>(fellowship);
		
		feedingQueue.sort(new compareAdv());
		
		for (Adventurer adv : fellowship) {
			if (adv instanceof Hobbit) {
				feedingQueue.add(adv);
			}
		}
		
		return new LinkedList<>(feedingQueue);
	}
	
	public class compareAdv implements Comparator<Adventurer> {
		@Override
		public int compare(Adventurer a1, Adventurer a2) {
			if (a1.getClass().equals(a2.getClass())) {
				return 0;
			}
			
			if (a1 instanceof Hobbit) {
				return -1;
			}
			if (a2 instanceof Hobbit) {
				return 1;
			}
			
			if (a1 instanceof Wizard) {
				return 1;
			}
			if (a2 instanceof Wizard) {
				return -1;
			}
			
			return 0;
		}
	}
	
	public List<Item> inventory() {
		List<Item> inv = new ArrayList<>(storage);
		
		for (Adventurer adv : fellowship) {
			if (adv.getItem() != null) {
				inv.add(adv.getItem());
			}
		}
		
		return inv;
	}
	
	public Map<ItemType, Integer> inventoryCounts() {
		int nHANDHELD = 0;
		int nRANGED = 0;
		int nMAGICAL = 0;
		
		for (Item item : inventory()) {
			ItemType IT = item.itemType();
			
			if (IT.equals(ItemType.HANDHELD)) {
				nHANDHELD++;
			}
			else if (IT.equals(ItemType.RANGED)) {
				nRANGED++;
			}
			else if (IT.equals(ItemType.MAGICAL)) {
				nMAGICAL++;
			}
		}
		
		Map<ItemType, Integer> invCount = new HashMap<>();
		invCount.put(ItemType.HANDHELD, (Integer)nHANDHELD);
		invCount.put(ItemType.RANGED, (Integer)nRANGED);
		invCount.put(ItemType.MAGICAL, (Integer)nMAGICAL);
		
		return invCount;
	}
	
	private List<Elf> getElves(boolean b) {
		
		/**if (b) {
			for (Adventurer adv : fellowship) {
				if (adv instanceof Elf && adv.getItem() != null) {
					elves.add(adv)
				}
			}
		}
		else {
			for (Adventurer adv : fellowship) {
				if (adv instanceof Elf && adv.getItem() != null) {
					elves.add(adv)
				}
			}
		}
		*/
		
		List<Elf> elves = new ArrayList<>();
		
		for (Adventurer adv : fellowship) {
			if (adv instanceof Elf) {
				Elf elf = (Elf)adv;
				if (b && adv.getItem() != null) {
					elves.add(elf);
				}
				else if (!b && adv.getItem() == null) {
					elves.add(elf);
				}
			}
		}
		return elves;
	}
	
	private List<Wizard> getWizards(boolean b) {
		List<Wizard> wizards = new ArrayList<>();
		
		for (Adventurer adv : fellowship) {
			if (adv instanceof Wizard) {
				Wizard wiz = (Wizard)adv;
				if (b && adv.getItem() != null) {
					wizards.add(wiz);
				}
				else if (!b && adv.getItem() == null) {
					wizards.add(wiz);
				}
			}
		}
		return wizards;
	}
	
	private List<Hobbit> getHobbits(boolean b) {
		List<Hobbit> hobbits = new ArrayList<>();
		
		for (Adventurer adv : fellowship) {
			if (adv instanceof Hobbit) {
				Hobbit hob = (Hobbit)adv;
				if (b && adv.getItem() != null) {
					hobbits.add(hob);
				}
				else if (!b && adv.getItem() == null) {
					hobbits.add(hob);
				}
			}
		}
		return hobbits;
	}
	
	public void purchaseItems() {
		float total_spent = 0;
		for (Adventurer adv : fellowship) {
			if (adv.getItem() == null) {
				ItemType IT;
				if (adv instanceof Hobbit) {
					IT = ItemType.HANDHELD;
					addItem(new Item("Kife", 10.0f, IT));
					total_spent += 100;
				}
				else if (adv instanceof Elf) {
					IT = ItemType.RANGED;
					addItem(new Item("Arrow", 11.0f, IT));
					total_spent += 45;
				}
				else {
					IT = ItemType.MAGICAL;
					addItem(new Item("Potter", 20.0f, IT));
					total_spent += 15.5;
				}
				
			}
		}
		addItem(new Item("Dagger", 5.0f, ItemType.HANDHELD));
		addItem(new Item("Bow", 5.0f, ItemType.RANGED));
		addItem(new Item("Wand", 5.0f, ItemType.MAGICAL));
		
		if (total_spent>1000) {
			float over = total_spent - 1000;
			throw new BudgetExceededException(over);
		}
	}
	
	
}