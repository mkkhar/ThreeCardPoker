# CS 342 Three Card Poker
## By Mika Kharoshka and Manasvi Sharma

## Requirements
- JDK 25
- Maven 3.9+ (or compatible)

## Run
```bash
mvn clean javafx:run
```

## Test
```bash
mvn test
```

## Major software components
- `src/main/java/`: Java application, controllers, model, services and game logic
- `src/main/resources/edu/uic/cs342/poker/fxml/`: FXML layouts
- `src/main/resources/edu/uic/cs342/poker/css/`: CSS stylesheets
- `src/main/resources/edu/uic/cs342/poker/images/`: images 
- `src/test/java/`: JUnit tests

## The responsibilities of the major software components
- Controllers - handle user input from FXML, call the service, and update the view.
- Model - holds the game’s state (player) and card data(card, dealer deck).
- Service - starts and resets games, passes moves.
- Logic - required winner logic.
- Resources - layout and styling.

## UML Class Diagraml
<img width="513" height="278" alt="Screenshot 2026-11-15 220230" src="https://github.com/user-attachments/assets/6c7522a8-e760-4fd5-a62d-7af058de6db2" />

## The purpose of each required screen
- Welcome - Lets the player start a new game, view instructions, exit the game safely, and set another theme.
- Instruction - Page with game rules explanation.
- Game - Main play area. Shows the board, current turn, score/status, and controls.
- Results - Shows the outcome and final score, and lets the player play again or return to the menu.
<img width="426" height="298" alt="Screenshot 2026-11-02 230548" src="https://github.com/user-attachments/assets/19535f10-e1c2-45f8-a216-c108303a5f7c" />


## The purpose of each animation
We used three animations. The players’ cards fade in one by one when they’re dealt so you can see the cards being handed out. 
The dealer’s cards flip over one at a time after both players decide, so the reveal feels like a real moment. 
After that, the View Results button pulses to tell you what to click next. 
Everything is also shown in text, so the game still makes sense without the animations.

## Changes made as a result of Part 1 usability testing
1. Added error handling messages.
2. Added a new theme.
3. Added back buttons for each scene.
4. Changed Play/Fold/Deal buttons design for different phases.

## Questions
1. Why did you separate game logic from the FXML controllers?

Those are separate so that it is easier to test. The logic functions are only responsible for the rules.
FXML controllers are responsible for user experience and whether UI is working as intended.
2. What usability problems did other students identify?

Students found our initial design of buttons fot placing bets, playing or folding confusing,
so we changed the layout so that buttons are accessible only for their phases.
The instructions wasn't clear, so a more descriptive instruction UI was implemented.
3. Which wireframe revisions most improved the user experience?

Changing buttons to only be available during their own phase was the most beneficial.
Now there is absolutely no confusion about what to do.
4. How do the animations help users understand game events?

The players’ cards fading in one by one when they’re dealt help you understand that the cards being handed out.
The reveal of the cards feels like a real moment instead of just UI on a computer.
View Results button pulses to help you understand what to click next.
5. How could the interface be redesigned without changing the game rules?

Instead of typing input for Ante and Pair+, the range could be implemented.
This way a player would just move the point to the number they want without having to check if the input is inside the scope.
6. How does your architecture make the application easier to test and maintain?

We kept the game rules out of the controllers so each part has one job. The controllers only handle what the player does on screen.
The logic class decides how the hand is evaluated, how the hands are compared, whether dealer qualifies, etc., and can be tested separately from UI.
That is why the Logic test is separate from Regular test.
It also meant we could change the screen layout, like the phase-based buttons from our usability testing, without touching any rule code.

7. Each member's contributions.

Manasvi - ThreeCardLogic, Model, Controllers (Results, CardFormatter, ScreenFit,ThemeChange), Tests, Light Theme css.
Mika - GameService, FXML layout, Controllers (Game, Instruction, Welcome), Readme, Dark Theme css.
