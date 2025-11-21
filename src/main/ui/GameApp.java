package ui;

import model.*;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.*;
import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class GameApp {

    private Scanner scanner;
    private GameManager game;
    
    // EFFECTS: constructs a new GameApp object new GameManager and scanner
    public GameApp() throws FileNotFoundException {
        Player player = new Player();
        player.setNourishment(10);
        this.game = new GameManager(player, Region.REGION_DATABASE, 10);
        this.scanner = new Scanner(System.in);

        runGame();
    }

    // MODIFIES: this
    // EFFECTS: main user interaction loop
    private void runGame() {
        String choice = null;
        boolean gameRunning = true;
        printIntro();

        while (gameRunning) {

            displayMenu();

            choice = scanner.nextLine().trim();

            if (game.isGameOver() || choice.equals("quit")) {
                System.out.println("\n Game Ended :(");
                gameRunning = false;
            } else {
                processComands(choice);
            }
        }

    }

    private void printIntro() {
        System.out.println("--------------------------------------------------");
        System.out.println("           🌿 Symbiosis🌿");
        System.out.println("--------------------------------------------------");
        System.out.println(
                "Good Morning! You found yourself in an abandoned city, post nuclear apocalypse.");
        System.out.println("You have 10 days before radiation poisoning kills you.");
        System.out.println(
                "Side note: this site reads strongly of plutonium‑239. And it has a half life of 24,110 years.");
        System.out.println("So, your mission: Explore the city and log radiation hotspots to warn future ");
        System.out.println("generations to never enter those areas.");
        System.out.println("Eat plants to stay alive — but these plants have been severly mutated from radiation.");
        System.out.println("Some plants will also eat parts of your sanity..? Good luck and stay sane!");
        System.out.println("--------------------------------------------------");
    }

    // MODIFIES: this
    // EFFECTS: handles user commands
    private void processComands(String cmd) {
        if (cmd.equals("reg")) {
            handleRegions();
        } else if (cmd.equals("stats")) {
            printStats();
        } else if (cmd.equals("log")) {
            doViewLogbook();
        } else if (cmd.equals("pack")) {
            doViewBackpack();
        } else if (cmd.equals("save")) {
            saveGame();
        } else if (cmd.equals("load")) {
            loadGame();
        }
    }


    // EFFECTS: prints menu options 
    private void displayMenu() {        
        System.out.println("\nSelect from:");
        System.out.println("\treg -> view regions");
        System.out.println("\tstats -> check your stats");
        System.out.println("\tlog -> view Logbook");
        System.out.println("\tpack -> view Backpack");
        System.out.println("\tsave -> save game");
        System.out.println("\tload -> load game");
        System.out.println("\tq -> quit");
    }

    // MODIFIES: this
    // EFFECTS: calls eatPlant from Player, and displays user stats after
    private void doEatPlant(Plant p) {
        game.getPlayer().eatPlant(p);
        System.out.println("*crunch*");
        System.out.println("Item eaten. Here are your stats now:");
        printStats();
    }

    private void doViewBackpack() {
        boolean inBackpack = true;
        while (inBackpack) {
            List<Plant> pack = game.getPlayer().getBackpackContents();
            for (Plant p : pack) {
                System.out.println("- " + p.getSpecies());
            }
            System.out.println(
                    "To eat something, enter the name of the item, or press 'back' to return to menu");
            String entry = scanner.nextLine().trim();

            if (entry.equalsIgnoreCase("back")) {
                inBackpack = false;
            } else {
                for (int i = 0; i < pack.size(); i++) {
                    Plant item = pack.get(i);
                    if (entry.equals(item.getSpecies())) {
                        doEatPlant(item);
                        pack.remove(item);
                        break; // so the player only eats one plant; no duplicates
                    }
                }

            }


        }

    }
     
    // MODIFIES: this
    // lets user view and remove logbook entries
    private void doViewLogbook() {
        List<Region> logbook = game.getLogbook().getLoggedRegions();
        for (Region r : logbook) {
            System.out.println("- " + r.getName());
        }
        System.out.println("To remove an entry, enter the region name");
        System.out.println("\nor enter 'back' to return to main menu");
        String entry = scanner.nextLine().trim();

        for (int i = 0; i < logbook.size(); i++) {
            Region reg = logbook.get(i);
            if (entry.equals(reg.getName())) {
                logbook.remove(reg);
                System.out.println("Entry removed.");
            }
        }
    }

    

    // EFFECTS: allows user to select a region to explore
    private void handleRegions() {
        System.out.println("Available regions:");
        for (Region r : game.getRegions()) {
            System.out.println("- " + r.getName());
        }
        
        System.out.println(
                "\nEnter a region name to explore, or 'back' to return:");

        String entry = scanner.nextLine().trim();

        if (entry.equals("back")) {
            return; 
        }

        for (Region r : game.getRegions()) {
            if (entry.equalsIgnoreCase(r.getName())) {
                doExploreRegion(r);
                return; // after exploring, go back to menu
            }
        }

        System.out.println("No region found with that name.");
    }

    // MODIFIES: this, region r
    // EFFECTS: allows user to view plants in the region, whether the region is a hotspot,
    //          and add/remove it from the logbook
    private void doExploreRegion(Region r) {
        System.out.println("\nExploring " + r.getName());
        System.out.println("\nScanner radiation hotspot: " + r.isHotSpot());
        System.out.println("\nPlants found:");
        for (Plant p : r.getRegionPlants()) {
            System.out.println("- " + p.getSpecies());
        }
          
        System.out.println("\nEnter a plant name to add to backpack,");
        System.out.println("\nor 'add' to add this region to your logbook,");
        System.out.println("\nor 'back' to return to main menu,");

        String entry = scanner.nextLine().trim();
        for (Plant p : r.getRegionPlants()) {
            if (entry.equals(p.getSpecies())) {
                game.getPlayer().addPlant(p);
                r.getRegionPlants().remove(p);
                System.out.println("Added " + p.getSpecies() + " to your backpack.");
                break;
            }
        } 
        
        if (entry.equals("add")) {
            game.getLogbook().addRegion(r);
            System.out.println("Region added.");
        }

    }   

    // EFFECTS: prints out player stats
    private void printStats() {
        System.out.println("\tNourishment: " + game.getPlayer().getNourishment());
        System.out.println("\tSanity: " + game.getPlayer().getSanity());
    }

    private void saveGame() {
        try {
            JsonWriter writer = new JsonWriter("./data/game.json");
            writer.open();
            writer.write(game);
            writer.close();
            System.out.println("Game saved successfully!");
        } catch (FileNotFoundException e) {
            System.out.println("Unable to save game: file not found");
        }
    }

    private void loadGame() {
        try {
            JsonReader reader = new JsonReader("./data/game.json");
            game = reader.read();
            System.out.println("Game loaded successfully!");
        } catch (IOException e) {
            System.out.println("Unable to load game: file not found or corrupted");
        }
    }
 
}
