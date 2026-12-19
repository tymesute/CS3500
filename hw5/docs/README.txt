Overview:
- This codebase uses the MVC design model to build a two-player playable Three Trios game.
The game involves placing cards on a grid to capture or flip adjacent cards based on directional
attack values. Players take turns placing cards, and the game applies specific rules to evaluate
interactions between neighboring cards.

Higher level assumptions
- Grid: the game board consists of a grid of cells containing either a card or a hole (empty space).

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