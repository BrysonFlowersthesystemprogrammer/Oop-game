import java.util.ArrayList;
import java.util.Scanner;

class Monster {
  private String name;
  private String type;
  private int level;

  public Monster(String name, String type, int level) {
    this.name = name;
    this.type = type;
    this.level = level;
  }

  public String getName() {
    return name;
  }

  public String getType() {
    return type;
  }

  public int getLevel() {
    return level;
  }

  @Override
  public String toString() {
    return String.format("Name: %-15s | Type: %-10s | Level: %d", name, type, level);
  }
}

public class Game {
  private static ArrayList<Monster> monsterTeam = new ArrayList<>();
  private static Scanner scanner = new Scanner(System.in);

  public static void main(String[] args) {
    boolean running = true;

    System.out.println("Welcome to the Monster Collector CLI!");

    while (running) {
      printMenu();
      String choice = scanner.nextLine();

      switch (choice) {
        case "1":
          addMonster();
          break;
        case "2":
          viewTeam();
          break;
        case "3":
          removeMonster();
          break;
        case "4":
          System.out.println("Thanks for playing!");
          running = false;
          break;
        default:
          System.out.println("Invalid option. Please try again.");
      }
    }
  }

  private static void printMenu() {
    System.out.println("\n--- Main Menu ---");
    System.out.println("1. Add a Monster");
    System.out.println("2. View Team");
    System.out.println("3. Remove a Monster");
    System.out.println("4. Exit");
    System.out.print("Choose an option: ");
  }

  private static void addMonster() {
    System.out.print("Enter monster name: ");
    String name = scanner.nextLine();
    System.out.print("Enter monster type (e.g., Fire, Water, Grass): ");
    String type = scanner.nextLine();

    int level = 0;
    while (true) {
      System.out.print("Enter monster level: ");
      try {
        level = Integer.parseInt(scanner.nextLine());
        break;
      } catch (NumberFormatException e) {
        System.out.println("Invalid input. Please enter a number for the level.");
      }
    }

    Monster newMonster = new Monster(name, type, level);
    monsterTeam.add(newMonster);
    System.out.println(name + " has been added to your team!");
  }

  private static void viewTeam() {
    if (monsterTeam.isEmpty()) {
      System.out.println("Your team is currently empty.");
    } else {
      System.out.println("\n--- Your Monster Team ---");
      for (int i = 0; i < monsterTeam.size(); i++) {
        System.out.println((i + 1) + ". " + monsterTeam.get(i));
      }
    }
  }

  private static void removeMonster() {
    viewTeam();
    if (monsterTeam.isEmpty()) return;

    System.out.print("Enter the number of the monster to remove (or 0 to cancel): ");
    try {
      int index = Integer.parseInt(scanner.nextLine()) - 1;
      if (index == -1) return;

      if (index >= 0 && index < monsterTeam.size()) {
        Monster removed = monsterTeam.remove(index);
        System.out.println(removed.getName() + " was removed from the team.");
      } else {
        System.out.println("Invalid monster number.");
      }
    } catch (NumberFormatException e) {
      System.out.println("Invalid input. Please enter a number.");
    }
  }
}
