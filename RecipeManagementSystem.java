import java.io.*;
import java.util.*;

public class RecipeManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fileName = "recipes.txt";
        while (true) {
            System.out.println("---- Recipe Management System ----");
            System.out.println("1. Add a new recipe");
            System.out.println("2. View all recipes");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter recipe name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter recipe instructions: ");
                    String instructions = sc.nextLine();
                    try (FileWriter fw = new FileWriter(fileName, true)) {
                        fw.write("Recipe Name: " + name + System.lineSeparator());
                        fw.write("Instructions: " + instructions + System.lineSeparator() + System.lineSeparator());
                        System.out.println("Recipe saved successfully!");
                    } catch (IOException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 2:
                    System.out.println("\nRecipes in the Recipe Book:\n");
                    try (FileReader fr = new FileReader(fileName);
                         BufferedReader br = new BufferedReader(fr)) {
                        String line;
                        while ((line = br.readLine()) != null) {
                            System.out.println(line);
                        }
                    } catch (IOException e) {
                        System.out.println("No recipes found!");
                    }
                    break;
                case 3:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
