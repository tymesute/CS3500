Assignment 8
Features working successfully:
- We were able to implement the general functionalities for a playable game. Launching the game
displays two views, our view and the provider's view.
- Players are able to alternately play to the grid after selecting a card, which the grid is updated
synchronously for both views.
- If a player selects an opponents card, or tries to play when it is not their turn, the design
restricts this behaviour and shows an error message.
- To achieve this, we created adapters for the provider's interfaces such as Card, Cell,
Grid, and ThreeTriosGame with our implementation of CardAdapter, TileAdapter, GridAdapter, and
ThreeTriosGameAdapter.
- We also implemented a controller adapter to mediate the order of play which listens to changes
in the game state by implementing the provider's interfaces ViewFeatures and ModelListeners.

Features that did not work:

Changes for part 3:
Model listener:
- The ModelListener interface was implemented to notify the controller of state changes
  so that views are updated in real-time.
  This includes methods to refresh the grid display, handle turn updates, notifying the AI to
  make a move, and display the game-over message with the winner and score.

Controller implementation:
- The controller now registers itself as a listener to both the view and model to ensure
  synchronized updates across views when the game state changes. It includes validation
  to prevent players from interacting with tiles or cards when it
  is not their turn, and displays appropriate messages for invalid actions.
- The controller handles human players selecting cards from their hand via the selectCard method
  and playing the card to the board via the tileClicked method, as well as handling AI moves via
  the makeAIMove method.

Player implementation:
- Players now have an isHuman method that determines whether a player is Human or Machine.
- An AI player chooses its move based on its strategy and plays to the grid immediately after
  a human player plays to the grid.

Running the game:
- In the terminal, first navigate to the root folder of the project. Then, type:
  "java -jar hw07.jar player1 player2" replacing player1 and player2 with either "human",
  "cornerbot", or "flipmaxbot", corresponding to a human player, a machine player using the
  CornerStrategy, and a machine player using the FlipMaxStrategy, respectively.


Changes for part 2:
- getGridDimensions
  This method was added to provide the dimensions of the grid, making it easier to access this
  information programmatically during the game. It validates that the game has started and is
  not over before returning the dimensions.
- contentOfCell
  This method retrieves the card present on a specific grid cell.
  It checks for invalid conditions such as holes or empty cells and throws appropriate
  exceptions.
- getCardOwner
  This method identifies the player who owns a card on a given grid cell. It validates
  the tile type and card presence.
- canPlayToGrid
  This method determines whether a specific grid cell is available for card placement. It checks
  if the cell is within bounds, not a hole, and unoccupied.
- playerScore
  This method calculates a player's score based on the cards they have placed on the grid and the
  cards remaining in their hand.
- flippableCardsNum
  This method calculates the number of cards that can be flipped by placing a card on the grid.
  It uses helper methods to recursively evaluate potential flips in all directions based on
  attack values and card ownership.
- countFlips and countFlipsInDirection
  Helper methods for flippableCardsNum. These methods abstract the
  recursive logic of evaluating flips in each direction.

Additional for assignment 6:
- checkDimensionOutOfBound
  This helper method validates that a given row and column are within the grid bounds.
- checkGameStartedGameOver
  This helper method checks if the game has started and is not over before executing any action.

Other changes
- There were tests from the self eval which were not implemented in Assignment 5 like
  checking that a player cannot flip their own card, we implemented those here.
- Per the instruction, we added the ReadonlyThreeTriosModel interface and moved the observer
  and mutator functions to their respective interfaces.
- We utilized the Command Callback pattern to manage features like clicking tiles
  and selecting cards. Thus, it was necessary to have an a controller implementation.

------------------------------------------------------
Overview:
- This codebase uses the MVC design model to build a two-player playable Three Trios game.
The game involves placing cards on a grid to capture or flip adjacent cards based on directional
attack values. Players take turns placing cards, and the game applies specific rules to evaluate
interactions between neighboring cards.

Higher level assumptions
- Grid: the game board consists of a grid of cells containing either a card or a hole.
  The grid itself follows a zero-based coordinate system.

- Card Properties: each card has directional attack values (north, south, east, west),
and these values determine interactions with adjacent cards.

- Configuration files: the game can only be initialized given two configuration files
to configure the grid layout and a file to configure the cards (formatted per the
assignment instructions).

Quick start: (each part of the code below is explained in the design document)
Ex:
Player player1 = new HumanPlayer(new ArrayList<>());
Player player2 = new HumanPlayer(new ArrayList<>());
GameModel model = new GameModel();
File gridFile = new File("grid_config.txt");
File cardFile = new File("card_config.txt");
GridConfigurationReader gridReader = new GridConfigurationReader(gridFile);
CardConfigurationReader cardReader = new CardConfigurationReader(cardFile);
Tile[][] grid = gridReader.readConfig();
List<Card> cards = cardReader.readConfig();
model.startGame(grid, cards, true, player1, player2);

Card selectedCard = player1.getHand().get(0);
model.playToGrid(selectedCard, 1, 1);
model.getCurrentPlayer().removeFromHand(selectedCard);
StringBuilder output = new StringBuilder();
GameTextView view = new GameTextView(model, model.getCurrentTurn(), output);
view.render();
System.out.println(output.toString());


Key components:
- GameModel: manage the core game state, grid setup, player turns, and interaction rules like
when to flip a card over. It drives the control flow of the game by executing the main
logic of each turn to validate moves, and update the grid and players accordingly.
The GameModel implements the Model interface to handle future customization/implementations
of the model.

- GameController: the controller directs the order of execution of logic from the GameModel.
This has yet to be implemented per the assignment’s instructions.

- GameTextView: this view renders text-based view of the game’s current state which allows
players to visualize the grid, player turns, and hands.  It’s driven by the
model and controller to render the current game state whenever changes occur.

- ConfigurationReader: (GridConfigurationReader and CardConfigurationReader):
load the initial game configurations, such as the grid layout and card properties,
from external files and ensure that the game’s starting conditions are customizable
and adhere to valid specifications.

Key subcomponents
- Tile: a Tile represents individual cells on the game grid. A tile can either be a CELL
(to hold a card) or a HOLE (an empty space) indicating where the player can play a card to.

- Card: the Card component represents a playable card in the game with a name, color, and
directional attack values (NSEW). Cards interact with each other based on these values
which determine when cards are flipped.

- Player: Manages each player’s hand of cards and color. The Player interface is
implemented HumanPlayer class implements player-specific functionality.

Key methods:
- startGame(): this method is an entry point as it takes in the grid and cards
configurations from reading the config files, validates the input against rules
(ex: card size relative to grid size) and initializes the fields in the game. startGame()
also contains a shuffle field to determine whether the passed in cards should be shuffled or not.
The method takes in two instances of Player’s to allow for game to be instantiated with
other Player implementations (ex: AIPlayer).

Source organization
- cs3500.threetrios.model: contains core game logic, including the game model, grid, tile,
and player interfaces/classes.
- cs3500.threetrios.model.configurationreader: contains the interfaces and classes used to read
the configuration files
- cs3500.threetrios.controller : stores the controller class for rendering the game
via the assigned implementation
- cs3500.threetrios.view: stores the GameTextView class for rendering the game in
a text-based format.
- test.cs3500.threetrios.model: contains the relevant tests for the model and
the configuration readers