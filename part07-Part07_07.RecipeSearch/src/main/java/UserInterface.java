
import java.util.Scanner;
import java.io.File;
import java.util.ArrayList;

public class UserInterface {

    private final Scanner scanner;

    public UserInterface(Scanner scanner) {
        this.scanner = scanner;
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("File to read:");
        String file = scanner.nextLine();

        ArrayList<Recipe> recipes = new ArrayList<>();

        try (Scanner fileReader = new Scanner(new File(file))) {

            while (fileReader.hasNextLine()) {
                String name = fileReader.nextLine();

                if (name.isEmpty()) {
                    continue;
                }

                int cookingTime = Integer.valueOf(fileReader.nextLine());
                ArrayList<String> ingredients = new ArrayList<>();

                while (fileReader.hasNextLine()) {
                    String line = fileReader.nextLine();
                    if (line.isEmpty()) {
                        break;
                    }

                    ingredients.add(line);
                }

                Recipe recipe = new Recipe(name, cookingTime, ingredients);
                recipes.add(recipe);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        printCommands();

        while (true) {
            System.out.println("Enter command: ");
            String command = scanner.nextLine();

            if (command.equals("stop")) {
                break;
            }

            if (command.equals("list")) {
                for (Recipe recipe : recipes) {
                    System.out.println(recipe);
                }
                System.out.println("");
                continue;
            }

            if (command.equals("find name")) {
                System.out.println("Searched word: ");
                String search = scanner.nextLine();
                System.out.println("");
                System.out.println("Recipes: ");
                for (Recipe recipe : recipes) {
                    if (recipe.getName().contains(search)) {
                        System.out.println(recipe);
                    }
                }
                System.out.println("");
                continue;
            }

            if (command.equals("find cooking time")) {
                System.out.println("Max cooking time: ");
                int maxTime = Integer.valueOf(scanner.nextLine());
                System.out.println("");
                System.out.println("Recipes");

                for (Recipe recipe : recipes) {
                    if (recipe.getCookingTime() <= maxTime) {
                        System.out.println(recipe);
                    }
                }
                System.out.println("");
                continue;
            }

            if (command.equals("find ingredient")) {
                System.out.println("Ingredient: ");
                String searchIngredient = scanner.nextLine();
                System.out.println("");
                System.out.println("Recipes: ");

                for (Recipe recipe : recipes) {
                    ArrayList<String> ingredients = recipe.getIngredients();
                    for (String ingredient : ingredients){
                        if (ingredient.equals(searchIngredient)){
                            System.out.println(recipe);
                        }
                    }
                }
                System.out.println("");
            }

        }
    }

    private static void printCommands() {
        System.out.println("Commands:");
        System.out.println("list - lists the recipes");
        System.out.println("stop - stops the program");
        System.out.println("find name - searches recipes by name");
        System.out.println("find cooking time - searches recipes by cooking time");
        System.out.println("find ingredient - searches recipes by ingredient");
        System.out.println("");
    }

}
