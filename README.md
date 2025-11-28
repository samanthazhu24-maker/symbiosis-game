# Final Project - Symbiosis

## Introduction

This project is a short survival click-through game set in a post-apocalyptic city, 
where the player clicks through different locations to check radiation levels.
The goal is to find radiation hotspots throughout the city, and add all of them into 
a logbook before time runs out. Areas will also contain plants, which are stored 
in an arbitrary-sized list, in the player's backpack

The player has a hunger level, which depletes over time, and they must eat plants 
to restore hunger. Some plants are safe to eat, while others are mutated, and will 
replenish hunger, but will also eat the player's memories/emotions, making progress harder.

**The game has 3 main endings:**
- The player successfully finds and logs all hotspots in the city (mission completed)
- The player runs out of days (mission over)
- The player gets to much of their emotions consumed, losing sanity and becomes 
    one with the plants (mission aborted)

## User Stories
- As a user, I want to be able to add a plant to my backpack
- As a user, I want to be able view the list of marked locations in my logbook
- As a user, I want to be able to consume an item from my backpack to replenish health
- As a user, I want to be able to add or remove entries in my logbook
- As a user, I want to use a scanner on a location to check its radiation level

- As a user, I want to have the option to save my current game progress
- As a user, I want to be able to load and open my previously saved game file 


# Instructions for End User
- You can view the panel that displays the Plants that have already been added to the Backpack by clicking the "Open Backpack" button on the main menu
- You can generate the first required action related to the user story "adding multiple Plants to a Backpack" by exploring a region, clicking on any plant, and then clicking the "Add to Backpack" button
- You can generate the second required action related to the user story "adding multiple Plants to a Backpack" by opening your backpack, clicking on any plant, and then clicking the "Eat Plant" button to consume it
- You can locate my visual component by looking at the background image that appears on all game screens including the backpack, logbook, and plant view screens
- You can save the state of my application by clicking the "Save Game" button on the main menu
- You can reload the state of my application by clicking the "Load Game" button on the main menu

# Phase 4: Task 2
Thu Nov 27 02:51:44 PST 2025
Collected plant: Dermafruit
Thu Nov 27 02:51:50 PST 2025
Collected plant: Veined Tomato
Thu Nov 27 02:51:58 PST 2025
Collected plant: Fasciated Daisy
Thu Nov 27 02:52:09 PST 2025
Ate plant: Fasciated Daisy
Thu Nov 27 02:52:13 PST 2025
Ate plant: Dermafruit

# Phase 4: Task 3
Reflecting on the design presented in the UML class diagram, I would prioritize refactoring the GameManager to handle less responsiblities.
GameManager has become a central hub that controls too many aspects of the game, including all logic and all player actions. This makes the system too rigid. I would refactor by delegating specific tasks to different classes. For example, I would have a ActionHandler class that handles player actions, a stateManager that handles the current state, and RuleEnforcer that handles specific rules, like determining game over, what happends when the player eats a specific plant, etc.

Second, I would split the GameGUI class into smaller, dedicated components such as a StatsPanel, BackpackPanel, and ActionPanel. Currently, this single class is far too large, which makes it very confusing to navigate. Separating its responsibilities would make the UI code easier to maintain, test, and extend without affecting the application's core logic.

