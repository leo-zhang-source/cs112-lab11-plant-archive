import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Plant> plants = new ArrayList<>();
        try (Scanner input = new Scanner(new FileInputStream("Forage.csv"))) {
            while (input.hasNextLine()) {
                plants.add(new Plant(input.nextLine()));
            }
        } catch (FileNotFoundException e) {
            System.out.println("Could not open Forage.csv.");
            return;
        }

        for (Plant plant : plants) {
            System.out.println(plant + "\n");
        }
    }
}
