package ui;

import model.*; 
import java.util.Scanner;

public class GameApp {

    private Scanner scanner;
    private GameManager game;
    
    // EFFECTS: constructs a new GameApp object with given GameManager and scanner
    public GameApp(GameManager gm) {
        // this.game = gm;
        // this.scanner = new Scanner(System.in);

        // runGame();
    }

    // MODIFIES: this
    // EFFECTS: main user interaction loop
    private void runGame() {
        // displayMenu();

    }

    // MODIFIES: this
    // EFFECTS: handles user commands
    private void processComands() {

    }

    // EFFECTS: prints menu options 
    private void displayMenu () {

        // String choice = scanner.next();

        // boolean gameNotOver = true;

        // while(gameNotOver) {
        //     if() {

        //     }
        // }

    }

    // MODIFIES: this
    // EFFECTS: 
    // Conducts adding a plant to player's backpack, and removing 
    //          the plant from its region
    private void doAddPlant(Plant p) {

    }

    // MODIFIES: this
    // EFFECTS: calls eatPlant from Player, and displays user stats after
    private void doEatPlant(Plant p) {

    }

    // MODIFIES: this
    // lets user add or remove logbook entries
    private void doModifyLogbook() {

    }

    // EFFECTS: allows user to select a region to explore, check the plants in it,
    //          check if it has high radiation levels, and add/remove it from the logbook
    private void handleRegions() {

    }
 
}
