package lab3;

import java.util.*;

class Character implements Cloneable {
    private String name;
    private final String characterClass;
    private final String story;
    private int strength;
    private int constitution;
    private int dexterity;
    private int intelligence;
    private int wisdom;
    private int charisma;

    public Character(String name, String characterClass, String story,
                     int str, int con, int dex, int intel, int wis, int cha) {
        this.name = name;
        this.characterClass = characterClass;
        this.story = story;
        this.strength = str;
        this.constitution = con;
        this.dexterity = dex;
        this.intelligence = intel;
        this.wisdom = wis;
        this.charisma = cha;
    }

    @Override
    public Character clone() {
        try {
            return (Character) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public void setName(String name) { this.name = name; }
    public void setStrength(int strength) { this.strength = strength; }
    public void setConstitution(int constitution) { this.constitution = constitution; }
    public void setDexterity(int dexterity) { this.dexterity = dexterity; }
    public void setIntelligence(int intelligence) { this.intelligence = intelligence; }
    public void setWisdom(int wisdom) { this.wisdom = wisdom; }
    public void setCharisma(int charisma) { this.charisma = charisma; }

    @Override
    public String toString() {
        return "\n=== Character Stats ===\n" +
                "Name: " + name + "\n" +
                "Class: " + characterClass + "\n" +
                "Story: " + story + "\n" +
                "Strength: " + strength + "\n" +
                "Constitution: " + constitution + "\n" +
                "Dexterity: " + dexterity + "\n" +
                "Intelligence: " + intelligence + "\n" +
                "Wisdom: " + wisdom + "\n" +
                "Charisma: " + charisma;
    }
}

class CharacterLibrary {
    private final Map<String, Character> characters = new HashMap<>();

    public CharacterLibrary() {
        characters.put("Warrior", new Character("Conan", "Warrior",
                "A mighty warrior from the north", 18, 16, 14, 8, 10, 12));
        characters.put("Wizard", new Character("Gandalf", "Wizard",
                "An ancient wizard with vast knowledge", 8, 10, 12, 20, 18, 14));
        characters.put("Rogue", new Character("Shadow", "Rogue",
                "A stealthy thief from the shadows", 12, 12, 20, 14, 13, 16));
        characters.put("Cleric", new Character("Aerin", "Cleric",
                "A devoted healer blessed by the gods", 14, 14, 10, 12, 18, 16));
    }

    public Character getCharacter(String type) {
        Character prototype = characters.get(type);
        return prototype != null ? prototype.clone() : null;
    }

    public void showAvailable() {
        System.out.println("\nAvailable character templates:");
        for (String key : characters.keySet()) {
            System.out.println("- " + key);
        }
    }
}

public class Exercise2_Prototype {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CharacterLibrary library = new CharacterLibrary();
        Character character;

        System.out.println("=== RPG Character Creation ===");
        System.out.println("1. Create from scratch");
        System.out.println("2. Modify a predefined character");
        System.out.print("Choose option: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice == 2) {
            library.showAvailable();
            System.out.print("Select character template: ");
            String template = scanner.nextLine();
            character = library.getCharacter(template);

            if (character == null) {
                System.out.println("Invalid template. Creating from scratch.");
                character = createFromScratch(scanner);
            } else {
                System.out.println("Modifying template...");
                modifyCharacter(scanner, character);
            }
        } else {
            character = createFromScratch(scanner);
        }

        System.out.println(character);
        scanner.close();
    }

    private static Character createFromScratch(Scanner scanner) {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter class: ");
        String charClass = scanner.nextLine();
        System.out.print("Enter story: ");
        String story = scanner.nextLine();

        System.out.println("Enter attributes (3-20):");
        int str = getAttribute(scanner, "Strength");
        int con = getAttribute(scanner, "Constitution");
        int dex = getAttribute(scanner, "Dexterity");
        int intel = getAttribute(scanner, "Intelligence");
        int wis = getAttribute(scanner, "Wisdom");
        int cha = getAttribute(scanner, "Charisma");

        return new Character(name, charClass, story, str, con, dex, intel, wis, cha);
    }

    private static void modifyCharacter(Scanner scanner, Character character) {
        System.out.print("Change name? (y/n): ");
        if (scanner.nextLine().equalsIgnoreCase("y")) {
            System.out.print("New name: ");
            character.setName(scanner.nextLine());
        }

        System.out.print("Modify attributes? (y/n): ");
        if (scanner.nextLine().equalsIgnoreCase("y")) {
            character.setStrength(getAttribute(scanner, "Strength"));
            character.setConstitution(getAttribute(scanner, "Constitution"));
            character.setDexterity(getAttribute(scanner, "Dexterity"));
            character.setIntelligence(getAttribute(scanner, "Intelligence"));
            character.setWisdom(getAttribute(scanner, "Wisdom"));
            character.setCharisma(getAttribute(scanner, "Charisma"));
        }
    }

    private static int getAttribute(Scanner scanner, String name) {
        int value;
        do {
            System.out.print(name + " (3-20): ");
            value = scanner.nextInt();
            scanner.nextLine();
        } while (value < 3 || value > 20);
        return value;
    }
}