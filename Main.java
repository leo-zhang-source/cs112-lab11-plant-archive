import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Plant> plants = new ArrayList<>();
        try (FileInputStream fileStream = new FileInputStream("Forage.csv");
                Scanner input = new Scanner(fileStream)) {
            while (input.hasNextLine()) {
                plants.add(new Plant(input.nextLine()));
            }
        } catch (FileNotFoundException e) {
            System.out.println("Could not open Forage.csv.");
            return;
        } catch (IOException e) {
            System.err.println("Could not close Forage.csv.");
            return;
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid data in Forage.csv: " + e.getMessage());
            return;
        }

        for (Plant plant : plants) {
            System.out.println(plant + "\n");
        }
    }
}
