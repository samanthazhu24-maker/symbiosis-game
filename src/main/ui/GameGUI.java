
/*
 * Main graphical user interface for the game. 
 * Provides visual components for player interaction
 */

package ui;

import model.EventLog;
import model.Event;
import model.GameManager;
import model.Plant;
import model.Player; 
import model.Region;
import persistence.JsonReader;
import persistence.JsonWriter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
import java.io.IOException;
import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class GameGUI extends JFrame implements ActionListener {
    private GameManager game;
    private JButton backButton;

    // EFFECTS: constructs the main game GUI window and initializes game state
    public GameGUI() {
        super("Symbiosis");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setPreferredSize(new Dimension(800, 600));

        Player player = new Player();
        player.setNourishment(10);
        this.game = new GameManager(player, Region.REGION_DATABASE, 10);
        this.backButton = createStyledButton("Back to Menu", "backToMenu");

        showTitleScreen();
        pack();
        setLocationRelativeTo(null);
        setVisible(true);

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                for (model.Event e : EventLog.getInstance()) {
                    System.out.println(e);
                }
            }
        });
    }

    // MODIFIES: this
    // EFFECTS: displays the title screen with game title and start button
    private void showTitleScreen() {
        getContentPane().removeAll(); // Clear window
        
        JLabel title = new JLabel("SYMBIOSIS", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 48));
        
        JButton startButton = createStyledButton("start","start");
        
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
        String command = e.getActionCommand();
        
        if (handleMenuCommands(command)) {
            return;
        }
        handleGameplayCommands(command);
    }

    // MODIFIES: this
    // EFFECTS: handles menu navigation commands, returns true if command was handled
    private boolean handleMenuCommands(String command) {
        if ("start".equals(command)) {
            showMainGame();
        } else if ("next".equals(command)) {
            showMainMenu();
        } else if ("stats".equals(command)) {
            showStats();
        } else if ("backToMenu".equals(command)) {
            showMainMenu();
        } else if ("backpack".equals(command) || "backToBackpack".equals(command)) {
            showBackpack();
        } else if ("regions".equals(command) || "backToRegions".equals(command)) {
            showRegions();
        } else if ("logbook".equals(command)) {
            showLogbook();
        } else if ("save".equals(command)) {
            saveGame();
        } else if ("load".equals(command)) {
            loadGame();
        } else {
            return false;
        }
        return true;
    }

    // MODIFIES: this
    // EFFECTS: handles all gameplay commands with underscores
    private void handleGameplayCommands(String command) {
        if (handleRegionGameplayCommands(command)) {
            return;
        }
        handlePlantGameplayCommands(command);
    }

    // MODIFIES: this
    // EFFECTS: handles plant-related gameplay commands
    private void handlePlantGameplayCommands(String command) {
        if (command.startsWith("viewPlant_")) {
            handleViewPlantCommand(command);
        } else if (command.startsWith("collect_")) {
            handleCollectCommand(command);
        } else if (command.startsWith("viewBackpackPlant_")) {
            handleViewBackpackPlantCommand(command);
        } else if (command.startsWith("eat_")) {
            handleEatCommand(command);
        }
    }

    // MODIFIES: this
    // EFFECTS: handles region-related gameplay commands, returns true if handled
    private boolean handleRegionGameplayCommands(String command) {
        if (handleRegionNavigationCommands(command)) {
            return true;
        }
        return handleRegionLogbookCommands(command);
    }

    // MODIFIES: this
    // EFFECTS: handles region navigation commands, returns true if handled
    private boolean handleRegionNavigationCommands(String command) {
        if (command.startsWith("explore_") || command.startsWith("backToExplore_")) {
            String regionName = command.substring(command.indexOf("_") + 1);
            findAndShowRegion(regionName);
            return true;
        }
        return false;
    }

    // MODIFIES: this
    // EFFECTS: handles region logbook commands, returns true if handled
    private boolean handleRegionLogbookCommands(String command) {
        if (command.startsWith("log_")) {
            String regionName = command.substring(4);
            for (Region r : game.getRegions()) {
                if (r.getName().equals(regionName)) {
                    game.getLogbook().addRegion(r);
                    JOptionPane.showMessageDialog(this, "Region added to logbook!");
                    showExploreRegion(r);
                    return true;
                }
            }
        } else if (command.startsWith("remove_")) {
            String regionName = command.substring(7);
            for (Region r : game.getLogbook().getLoggedRegions()) {
                if (r.getName().equals(regionName)) {
                    game.getLogbook().removeRegion(r);
                    showLogbook();
                    return true;
                }
            }
        }
        return false;
    }

    // MODIFIES: this
    // EFFECTS: finds region by name and shows it
    private void findAndShowRegion(String regionName) {
        for (Region r : game.getRegions()) {
            if (r.getName().equals(regionName)) {
                showExploreRegion(r);
                break;
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: handles view plant command
    private void handleViewPlantCommand(String command) {
        String[] parts = command.split("_");
        String regionName = parts[1];
        String plantSpecies = parts[2];
        for (Region r : game.getRegions()) {
            if (r.getName().equals(regionName)) {
                for (Plant p : r.getRegionPlants()) {
                    if (p.getSpecies().equals(plantSpecies)) {
                        showPlantView(r, p);
                        return;
                    }
                }
                break;
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: handles collect plant command
    private void handleCollectCommand(String command) {
        String[] parts = command.split("_");
        String regionName = parts[1];
        String plantSpecies = parts[2];
        for (Region r : game.getRegions()) {
            if (r.getName().equals(regionName)) {
                for (Plant p : r.getRegionPlants()) {
                    if (p.getSpecies().equals(plantSpecies)) {
                        game.getPlayer().addPlant(p);
                        r.getRegionPlants().remove(p);
                        JOptionPane.showMessageDialog(this, "Added " + p.getSpecies() + " to backpack!");
                        showExploreRegion(r);
                        return;
                    }
                }
                break;
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: handles view backpack plant command
    private void handleViewBackpackPlantCommand(String command) {
        String plantSpecies = command.substring(18);
        for (Plant p : game.getPlayer().getBackpackContents()) {
            if (p.getSpecies().equals(plantSpecies)) {
                showBackpackPlantView(p);
                return;
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: handles eat plant command
    private void handleEatCommand(String command) {
        String plantSpecies = command.substring(4);
        for (Plant p : game.getPlayer().getBackpackContents()) {
            if (p.getSpecies().equals(plantSpecies)) {
                game.getPlayer().eatPlant(p);
                JOptionPane.showMessageDialog(this, "Ate " + p.getSpecies() + "!");
                showBackpack();
                return;
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: shows plant details with eat option
    public void showBackpackPlantView(Plant plant) {
        getContentPane().removeAll();
        
        JPanel plantPanel = new JPanel(new BorderLayout());
        
        JTextArea plantInfo = new JTextArea();
        plantInfo.setText(getPlantInfoText(plant));
        plantInfo.setEditable(false);
        
        JButton eatButton = createStyledButton("Eat Plant", "eat_" + plant.getSpecies());
        
        JButton backButton = createStyledButton("Back to Backpack", "backToBackpack");
        
        JPanel actionPanel = new JPanel(new GridLayout(1, 2));
        actionPanel.add(eatButton);
        actionPanel.add(backButton);
        
        plantPanel.add(new JScrollPane(plantInfo), BorderLayout.CENTER);
        plantPanel.add(actionPanel, BorderLayout.SOUTH);

        JPanel backgroundPanel = createBackgroundPanel();
        backgroundPanel.add(plantPanel, BorderLayout.CENTER);
            
        add(backgroundPanel); // <-- Add the background wrapper instead of plantPanel
        revalidate();
        repaint();
    }

    // EFFECTS: displays the main game interface with gameplay components
    private void showMainGame() {
        getContentPane().removeAll();
        
        JTextArea introText = new JTextArea();
        introText.setText("--------------------------------------------------\n" 
                + "           🌿 Symbiosis🌿\n" 
                + "--------------------------------------------------\n" 
                + "Good Morning! You found yourself in an abandoned city, post nuclear apocalypse.\n" 
                + "You have 10 days before radiation poisoning kills you.\n" 
                + "Side note: this site reads strongly of plutonium‑239. And it has a half life of 24,110 years.\n" 
                + "So, your mission: Explore the city and log radiation hotspots to warn future \n" 
                + "generations to never enter those areas.\n" 
                + "Eat plants to stay alive — but these plants have been severly mutated from radiation.\n" 
                + "Some plants will also eat parts of your sanity..? Good luck and stay sane!\n" 
                + "--------------------------------------------------");
        introText.setEditable(false);
        introText.setBackground(getBackground()); // Match window background
        
        // Create Next button
        JButton nextButton = createStyledButton("Next", "next");
        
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
        JButton regionsButton = createStyledButton("Explore Regions","regions");
        JButton statsButton = createStyledButton("Check Stats", "stats");
        JButton logbookButton = createStyledButton("Open Logbook", "logbook");    
        JButton backpackButton =  createStyledButton("Open Backpack", "backpack");
        JButton saveButton = createStyledButton("Save Game", "save"); 
        JButton loadButton = createStyledButton("Load Game", "load");
        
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

    // EFFECTS: displays player stats
    public void showStats() {

        getContentPane().removeAll();
    
        Player player = game.getPlayer();
        JTextArea statsText = new JTextArea();
        statsText.setText("Your Stats:\n" 
                + "Nourishment: " + player.getNourishment() + "\n" 
                + "Sanity: " + player.getSanity() + "\n" 
                + "Memory: " + player.getMemoryLevel() + "\n" 
                + "Days Left: " + game.getDaysLeft());
        statsText.setEditable(false);
        
        setLayout(new BorderLayout());
        add(statsText, BorderLayout.CENTER);
        add(backButton, BorderLayout.SOUTH);
        
        revalidate();
        repaint();
    }

    public void showBackpack() {

        getContentPane().removeAll();
        JPanel mainPanel = createBackgroundPanel();
        
        mainPanel.add(createBackpackTitle(), BorderLayout.NORTH);
        
        // Center panel with grid layout - 2 columns max
        JPanel centerPanel = new JPanel(new GridLayout(0, 2, 15, 15));
        centerPanel.setOpaque(false);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(85, 145, 85, 110));
        
        addPlantButtons(centerPanel);
        
        JScrollPane scroll = new JScrollPane(centerPanel);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        mainPanel.add(scroll, BorderLayout.CENTER);
        mainPanel.add(backButton, BorderLayout.SOUTH);
        
        setContentPane(mainPanel);
        revalidate();
        repaint();
    }

    // EFFECTS: Displays available regions
    public void showRegions() {

        getContentPane().removeAll();
        
        JPanel regionsPanel = new JPanel(new GridLayout(0, 1));
        
        // Create a button for each region
        for (Region r : game.getRegions()) {
            JButton regionButton = createStyledButton(r.getName(), "explore_" + r.getName());
            regionsPanel.add(regionButton);
        }
        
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
        regionInfo.setText("Exploring: " + region.getName() + "\n" 
                + "Radiation Hotspot: " + region.isHotSpot() + "\n\n" 
                + "Plants found: (Click to inspect)");
        regionInfo.setEditable(false);

        // Plant buttons instead of text list
        JPanel plantPanel = new JPanel(new GridLayout(0, 1));
        for (Plant p : region.getRegionPlants()) {
            JButton plantButton = createStyledButton(p.getSpecies(),
                    "viewPlant_" + region.getName() + "_" + p.getSpecies());
            plantPanel.add(plantButton);
        }

        // Add plant panel to layout
        explorePanel.add(new JScrollPane(plantPanel), BorderLayout.NORTH);
        
        // Action buttons
        JPanel actionPanel = new JPanel(new GridLayout(1, 2));
        
        actionPanel.add(createStyledButton("Add to logbook", "log_" + region.getName()));
        actionPanel.add(createStyledButton("Back to Regions", "backToRegions"));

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
        JPanel mainPanel = createBackgroundPanel();
        JPanel centerPanel = new JPanel(new GridLayout(0, 2, 15, 15));
        centerPanel.setOpaque(false);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(105, 140, 105, 105));
        
        for (Region r : game.getLogbook().getLoggedRegions()) {
            addLogbookEntry(centerPanel, r);
        }
        
        JScrollPane scroll = new JScrollPane(centerPanel);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        mainPanel.add(scroll, BorderLayout.CENTER);
        mainPanel.add(backButton, BorderLayout.SOUTH);
        setContentPane(mainPanel);
        revalidate();
        repaint();
    }


    // EFFECTS: adds logbook entries and formats remove buttons
    private void addLogbookEntry(JPanel centerPanel, Region r) {
        JPanel entryPanel = new JPanel();
        entryPanel.setLayout(new BoxLayout(entryPanel, BoxLayout.Y_AXIS));
        entryPanel.setOpaque(false);
        entryPanel.add(new JLabel(r.getName()));
        JButton btn = createStyledButton("Remove", "remove_" + r.getName());
        btn.setPreferredSize(new Dimension(150, 25));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        entryPanel.add(btn);
        JPanel wrapper = new JPanel(new FlowLayout());
        wrapper.setOpaque(false);
        wrapper.add(entryPanel);
        centerPanel.add(wrapper);
    }

    private String getPlantInfoText(Plant plant) {
        return "Plant: " + plant.getSpecies() + "\n\n" 
                + "Description: " + plant.getDescription() + "\n\n" 
                + "Nutrition: " + plant.getNutrition() + "\n" 
                + "Sanity Drain: " + plant.getSanityDrain() + "\n" 
                + "Memory Drain: " + plant.getMemoryDrain();
    }

    // EFFECTS: shows detailed plant view with collection option
    public void showPlantView(Region region, Plant plant) {
        getContentPane().removeAll();
        
        JPanel plantPanel = new JPanel(new BorderLayout());
        
        JTextArea plantInfo = new JTextArea();
        plantInfo.setText(plant.getSpecies() + "\n\n" 
                + plant.getDescription() + "\n\n" 
                + "Nutrition: " + plant.getNutrition() + "\n" 
                + "Sanity Drain: " + plant.getSanityDrain() + "\n" 
                + "Memory Drain: " + plant.getMemoryDrain());
        plantInfo.setEditable(false);
        
        JButton collectButton = createStyledButton("Add to Backpack", 
                "collect_" + region.getName() + "_" + plant.getSpecies());
        
        JButton backButton = createStyledButton("Back to Region", "backToExplore_" + region.getName());
        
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
    // EFFECTS: creates and returns a panel with the background image
    private JPanel createBackgroundPanel() {
        return new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                String path = "/Users/samantha/Documents/CPSC210/ProjectStarter/Art/SymbBackground.png";
                ImageIcon background = new ImageIcon(path);
                g.drawImage(background.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
    }

    // MODIFIES: this
    // EFFECTS: applies styling to a button buy changing the border and font
    private JButton createStyledButton(String text, String actionCommand) {
        JButton button = new JButton(text);
        button.setActionCommand(actionCommand);
        button.addActionListener(this);
        button.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        button.setFocusPainted(false);
        button.setFont(new Font("Courier New", Font.BOLD, 16));
        return button;
    }

    // MODIFIES: centerPanel
    // EFFECTS: adds plant buttons to the center panel
    private void addPlantButtons(JPanel centerPanel) {
        for (Plant p : game.getPlayer().getBackpackContents()) {
            JButton btn = createStyledButton(p.getSpecies(), "viewBackpackPlant_" + p.getSpecies());
            btn.setPreferredSize(new Dimension(150, 25));
            
            JPanel buttonWrapper = new JPanel(new FlowLayout());
            buttonWrapper.setOpaque(false);
            buttonWrapper.add(btn);
            centerPanel.add(buttonWrapper);
        }
    }

    // MODIFIES: this
    // EFFECTS: creates and returns a styled title label for the backpack screen
    private JLabel createBackpackTitle() {
        JLabel title = new JLabel("Your Backpack", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        return title;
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
