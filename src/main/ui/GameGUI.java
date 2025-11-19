
/*
 * Main graphical user interface for the game. 
 * Provides visual components for player interaction
 */

package ui;

import model.GameManager;
import model.Plant;
import model.Player; 
import model.Region;
import persistence.JsonReader;
import persistence.JsonWriter;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
import java.io.IOException;

public class GameGUI extends JFrame implements ActionListener {
    private GameManager game;

    // EFFECTS: constructs the main game GUI window and initializes game state
    public GameGUI() {
        super("Symbiosis");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setPreferredSize(new Dimension(800, 600));

        Player player = new Player();
        player.setNourishment(10);
        this.game = new GameManager(player, Region.REGION_DATABASE, 10);

        showTitleScreen();
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: displays the title screen with game title and start button
    private void showTitleScreen() {
        getContentPane().removeAll(); // Clear window
        
        JLabel title = new JLabel("SYMBIOSIS", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 48));
        
        JButton startButton = new JButton("start");
        startButton.addActionListener(this); // Use 'this' as listener
        startButton.setActionCommand("start"); // Identify which button
        
        setLayout(new BorderLayout());
        add(title, BorderLayout.CENTER);
        add(startButton, BorderLayout.SOUTH);
        
        revalidate();
        repaint();
    }

    // MODIFIES: this
    // EFFECTS: handles button click events
    @Override
    public void actionPerformed(ActionEvent e) {
        if ("start".equals(e.getActionCommand())){
            showMainGame();
        } else if ("next".equals(e.getActionCommand())){
            showMainMenu();
        } else if ("stats".equals(e.getActionCommand())){
            showStats();
        } else if ("backToMenu".equals(e.getActionCommand())){
            showMainMenu();
        } else if ("backpack".equals(e.getActionCommand())){
            showBackpack();
        } else if ("regions".equals(e.getActionCommand())){
            showRegions();
        } else if ("logbook".equals(e.getActionCommand())){
            showLogbook();
        } else if ("save".equals(e.getActionCommand())) {
            saveGame();
        } else if ("load".equals(e.getActionCommand())) {
            loadGame();
        } else if (e.getActionCommand().startsWith("explore_")) {
            String regionName = e.getActionCommand().substring(8); // Remove "explore_"
            for (Region r : game.getRegions()) {
                if (r.getName().equals(regionName)) {
                    showExploreRegion(r);
                    break;
                }
            }
        } else if (e.getActionCommand().startsWith("log_")) {
            String regionName = e.getActionCommand().substring(4);
            for (Region r : game.getRegions()) {
                if (r.getName().equals(regionName)) {
                    game.getLogbook().addRegion(r);
                    JOptionPane.showMessageDialog(this, "Region added to logbook!");
                    showExploreRegion(r); // Stay on same screen
                    break;
                }
            }
        } else if ("backToRegions".equals(e.getActionCommand())) {
            showRegions();
        } else if (e.getActionCommand().startsWith("remove_")) {
            String regionName = e.getActionCommand().substring(7);
            for (Region r : game.getLogbook().getLoggedRegions()) {
                if (r.getName().equals(regionName)) {
                    game.getLogbook().removeRegion(r);
                    showLogbook(); // Refresh
                    break;
                }
            }
        } else if (e.getActionCommand().startsWith("viewPlant_")) {
            String[] parts = e.getActionCommand().split("_");
            String regionName = parts[1];
            String plantSpecies = parts[2];
            
            for (Region r : game.getRegions()) {
                if (r.getName().equals(regionName)) {
                    for (Plant p : r.getRegionPlants()) {
                        if (p.getSpecies().equals(plantSpecies)) {
                            showPlantView(r, p);
                            break;
                        }
                    }
                    break;
                }
            }
        } else if (e.getActionCommand().startsWith("collect_")) {
            String[] parts = e.getActionCommand().split("_");
            String regionName = parts[1];
            String plantSpecies = parts[2];
            
            for (Region r : game.getRegions()) {
                if (r.getName().equals(regionName)) {
                    for (Plant p : r.getRegionPlants()) {
                        if (p.getSpecies().equals(plantSpecies)) {
                            game.getPlayer().addPlant(p);
                            r.getRegionPlants().remove(p);
                            JOptionPane.showMessageDialog(this, "Added " + p.getSpecies() + " to backpack!");
                            showExploreRegion(r); // Back to region view
                            break;
                        }
                    }
                    break;
                }
            }
        } else if (e.getActionCommand().startsWith("backToExplore_")) {
            String regionName = e.getActionCommand().substring(14);
            for (Region r : game.getRegions()) {
                if (r.getName().equals(regionName)) {
                    showExploreRegion(r);
                    break;
                }
            }
        } else if (e.getActionCommand().startsWith("viewBackpackPlant_")) {
            String plantSpecies = e.getActionCommand().substring(18);
            for (Plant p : game.getPlayer().getBackpackContents()) {
                if (p.getSpecies().equals(plantSpecies)) {
                    showBackpackPlantView(p);
                    break;
                }
            }
        } else if (e.getActionCommand().startsWith("eat_")) {
            String plantSpecies = e.getActionCommand().substring(4);
            for (Plant p : game.getPlayer().getBackpackContents()) {
                if (p.getSpecies().equals(plantSpecies)) {
                    game.getPlayer().eatPlant(p);
                    JOptionPane.showMessageDialog(this, "Ate " + p.getSpecies() + "!");
                    showBackpack(); // Refresh backpack
                    break;
                }
            }
        } else if ("backToBackpack".equals(e.getActionCommand())) {
            showBackpack();
        }
    }
    
    // MODIFIES: this
    // EFFECTS: shows plant details with eat option
    public void showBackpackPlantView(Plant plant) {
        getContentPane().removeAll();
        
        JPanel plantPanel = new JPanel(new BorderLayout());
        
        JTextArea plantInfo = new JTextArea();
        plantInfo.setText("Plant: " + plant.getSpecies() + "\n\n" +
                        "Description: " + plant.getDescription() + "\n\n" +
                        "Nutrition: " + plant.getNutrition() + "\n" +
                        "Sanity Drain: " + plant.getSanityDrain() + "\n" +
                        "Memory Drain: " + plant.getMemoryDrain());
        plantInfo.setEditable(false);
        
        JButton eatButton = new JButton("Eat Plant");
        eatButton.setActionCommand("eat_" + plant.getSpecies());
        eatButton.addActionListener(this);
        
        JButton backButton = new JButton("Back to Backpack");
        backButton.setActionCommand("backToBackpack");
        backButton.addActionListener(this);
        
        JPanel actionPanel = new JPanel(new GridLayout(1, 2));
        actionPanel.add(eatButton);
        actionPanel.add(backButton);
        
        plantPanel.add(new JScrollPane(plantInfo), BorderLayout.CENTER);
        plantPanel.add(actionPanel, BorderLayout.SOUTH);
        
        add(plantPanel);
        revalidate();
        repaint();
    }

    // EFFECTS: displays the main game interface with gameplay components
    private void showMainGame() {
        getContentPane().removeAll();
        
        JTextArea introText = new JTextArea();
        introText.setText("--------------------------------------------------\n" +
                        "           🌿 Symbiosis🌿\n" +
                        "--------------------------------------------------\n" +
                        "Good Morning! You found yourself in an abandoned city, post nuclear apocalypse.\n" +
                        "You have 10 days before radiation poisoning kills you.\n" 
                        + "Side note: this site reads strongly of plutonium‑239. And it has a half life of 24,110 years.\n" 
                        + "So, your mission: Explore the city and log radiation hotspots to warn future \n" +
                        "generations to never enter those areas.\n" +
                        "Eat plants to stay alive — but these plants have been severly mutated from radiation.\n" +
                        "Some plants will also eat parts of your sanity..? Good luck and stay sane!\n" +
                        "--------------------------------------------------");
        introText.setEditable(false);
        introText.setBackground(getBackground()); // Match window background
        
        // Create Next button
        JButton nextButton = new JButton("Next");
        nextButton.setActionCommand("next");
        nextButton.addActionListener(this);
        
        // Layout: intro text on top, button below
        setLayout(new BorderLayout());
        add(introText, BorderLayout.CENTER);
        add(nextButton, BorderLayout.SOUTH);

        revalidate();
        repaint();
    }

    // EFFECTS: displays the main menu with game options
    public void showMainMenu() {
        getContentPane().removeAll();
        
        JPanel menuPanel = new JPanel(new GridLayout(0, 1)); // Vertical button layout
        
        // Create buttons for each menu option
        JButton regionsButton = new JButton("Explore Regions");
        regionsButton.setActionCommand("regions");
        regionsButton.addActionListener(this);
        
        JButton statsButton = new JButton("Check Stats");
        statsButton.setActionCommand("stats");
        statsButton.addActionListener(this);
        
        JButton logbookButton = new JButton("Open Logbook");
        logbookButton.setActionCommand("logbook");
        logbookButton.addActionListener(this);
        
        JButton backpackButton = new JButton("Open Backpack");
        backpackButton.setActionCommand("backpack");
        backpackButton.addActionListener(this);
        
        JButton saveButton = new JButton("Save Game");
        saveButton.setActionCommand("save");
        saveButton.addActionListener(this);
        
        JButton loadButton = new JButton("Load Game");
        loadButton.setActionCommand("load");
        loadButton.addActionListener(this);
        
        // Add all buttons to panel
        menuPanel.add(regionsButton);
        menuPanel.add(statsButton);
        menuPanel.add(logbookButton);
        menuPanel.add(backpackButton);
        menuPanel.add(saveButton);
        menuPanel.add(loadButton);
        
        setLayout(new BorderLayout());
        add(menuPanel, BorderLayout.CENTER);
        
        revalidate();
        repaint();
    }

    // displays player stats
    public void showStats() {

        getContentPane().removeAll();
    
        Player player = game.getPlayer();
        JTextArea statsText = new JTextArea();
        statsText.setText("Your Stats:\n" +
            "Nourishment: " + player.getNourishment() + "\n" +
            "Sanity: " + player.getSanity() + "\n" +
            "Memory: " + player.getMemoryLevel() + "\n" +
            "Days Left: " + game.getDaysLeft());
        statsText.setEditable(false);
        
        JButton backButton = new JButton("Back to Menu");
        backButton.setActionCommand("backToMenu");
        backButton.addActionListener(this);
        
        setLayout(new BorderLayout());
        add(statsText, BorderLayout.CENTER);
        add(backButton, BorderLayout.SOUTH);
        
        revalidate();
        repaint();
    }

    // MODIFIES: this
    // EFFECTS: displays backpack contents as clickable buttons
    public void showBackpack() {
        getContentPane().removeAll();
        
        JPanel backpackPanel = new JPanel(new BorderLayout());
        
        // Plant buttons instead of text list
        JPanel plantsPanel = new JPanel(new GridLayout(0, 1));
        plantsPanel.setBorder(BorderFactory.createTitledBorder("Your Backpack:"));
        for (Plant p : game.getPlayer().getBackpackContents()) {
            JButton plantButton = new JButton(p.getSpecies());
            plantButton.setActionCommand("viewBackpackPlant_" + p.getSpecies());
            plantButton.addActionListener(this);
            plantsPanel.add(plantButton);
        }
        
        backpackPanel.add(new JScrollPane(plantsPanel), BorderLayout.CENTER);
        
        JButton backButton = new JButton("Back to Menu");  
        backButton.setActionCommand("backToMenu");        
        backButton.addActionListener(this);             
        
        backpackPanel.add(backButton, BorderLayout.SOUTH); 
        
        setLayout(new BorderLayout());
        add(backpackPanel, BorderLayout.CENTER);
        
        revalidate();
        repaint();
    }

    // EFFECTS: Displays available regions
    public void showRegions() {

        getContentPane().removeAll();
        
        JPanel regionsPanel = new JPanel(new GridLayout(0, 1));
        
        // Create a button for each region
        for (Region r : game.getRegions()) {
            JButton regionButton = new JButton(r.getName());
            regionButton.setActionCommand("explore_" + r.getName());
            regionButton.addActionListener(this);
            regionsPanel.add(regionButton);
        }
        
        JButton backButton = new JButton("Back to Menu");
        backButton.setActionCommand("backToMenu");
        backButton.addActionListener(this);
        
        setLayout(new BorderLayout());
        add(regionsPanel, BorderLayout.CENTER);
        add(backButton, BorderLayout.SOUTH);
        
        revalidate();
        repaint();

    }

    // EFFECTS: shows exploration screen for a specific region
    public void showExploreRegion(Region region) {
        getContentPane().removeAll();
        
        JPanel explorePanel = new JPanel(new BorderLayout());
        
        // Region info  
        JTextArea regionInfo = new JTextArea();
        regionInfo.setText("Exploring: " + region.getName() + "\n" +
                        "Radiation Hotspot: " + region.isHotSpot() + "\n\n" +
                        "Plants found: (Click to inspect)");
        regionInfo.setEditable(false);

        // Plant buttons instead of text list
        JPanel plantPanel = new JPanel(new GridLayout(0, 1));
        for (Plant p : region.getRegionPlants()) {
            JButton plantButton = new JButton(p.getSpecies());
            plantButton.setActionCommand("viewPlant_" + region.getName() + "_" + p.getSpecies());
            plantButton.addActionListener(this);
            plantPanel.add(plantButton);
        }

        // Add plant panel to layout
        explorePanel.add(new JScrollPane(plantPanel), BorderLayout.NORTH);
        
        // Action buttons
        JPanel actionPanel = new JPanel(new GridLayout(1, 2));
        
        JButton logButton = new JButton("Add to Logbook");
        logButton.setActionCommand("log_" + region.getName());
        logButton.addActionListener(this);
        
        JButton backButton = new JButton("Back to Regions");
        backButton.setActionCommand("backToRegions");
        backButton.addActionListener(this);
        
        actionPanel.add(logButton);
        actionPanel.add(backButton);
        
        explorePanel.add(new JScrollPane(regionInfo), BorderLayout.CENTER);
        explorePanel.add(actionPanel, BorderLayout.SOUTH);
        
        setLayout(new BorderLayout());
        add(explorePanel, BorderLayout.CENTER);
        
        revalidate();
        repaint();       
    }

    // MODIFIES: this
    // EFFECTS: shows logbook entries with remove options
    public void showLogbook() {
        getContentPane().removeAll();
        
        JPanel logbookPanel = new JPanel(new BorderLayout());
        JPanel entriesPanel = new JPanel(new GridLayout(0, 1));
        
        // Create remove button for each logged region
        for (Region r : game.getLogbook().getLoggedRegions()) {
            JPanel entryPanel = new JPanel(new FlowLayout());
            entryPanel.add(new JLabel(r.getName()));
            
            JButton removeButton = new JButton("Remove");
            removeButton.setActionCommand("remove_" + r.getName());
            removeButton.addActionListener(this);
            entryPanel.add(removeButton);
            
            entriesPanel.add(entryPanel);
        }
        
        JButton backButton = new JButton("Back to Menu");
        backButton.setActionCommand("backToMenu");
        backButton.addActionListener(this);
        
        logbookPanel.add(new JScrollPane(entriesPanel), BorderLayout.CENTER);
        logbookPanel.add(backButton, BorderLayout.SOUTH);
        
        setLayout(new BorderLayout());
        add(logbookPanel, BorderLayout.CENTER);
        
        revalidate();
        repaint();
    }

    // EFFECTS: shows detailed plant view with collection option
    public void showPlantView(Region region, Plant plant) {
        getContentPane().removeAll();
        
        JPanel plantPanel = new JPanel(new BorderLayout());
        
        JTextArea plantInfo = new JTextArea();
        plantInfo.setText(plant.getSpecies() + "\n\n" +
                        plant.getDescription() + "\n\n" +
                        "Nutrition: " + plant.getNutrition() + "\n" +
                        "Sanity Drain: " + plant.getSanityDrain() + "\n" +
                        "Memory Drain: " + plant.getMemoryDrain());
        plantInfo.setEditable(false);
        
        JButton collectButton = new JButton("Add to Backpack");
        collectButton.setActionCommand("collect_" + region.getName() + "_" + plant.getSpecies());
        collectButton.addActionListener(this);
        
        JButton backButton = new JButton("Back to Region");
        backButton.setActionCommand("backToExplore_" + region.getName());
        backButton.addActionListener(this);
        
        JPanel actionPanel = new JPanel(new GridLayout(1, 2));
        actionPanel.add(collectButton);
        actionPanel.add(backButton);
        
        plantPanel.add(new JScrollPane(plantInfo), BorderLayout.CENTER);
        plantPanel.add(actionPanel, BorderLayout.SOUTH);
        
        add(plantPanel);
        revalidate();
        repaint();
    }

    // MODIFIES: this
    // EFFECTS: saves the game
    private void saveGame() {
        try {
            JsonWriter writer = new JsonWriter("./data/game.json");
            writer.open();
            writer.write(game);
            writer.close();
            JOptionPane.showMessageDialog(this, "Game saved successfully!");
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "Unable to save game: file not found");
        }
    }

    // MODIFIES: this
    // EFFECTS: loads the game  
    private void loadGame() {
        try {
            JsonReader reader = new JsonReader("./data/game.json");
            this.game = reader.read();
            JOptionPane.showMessageDialog(this, "Game loaded successfully!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Unable to load game: file not found or corrupted");
        }
    }

}
