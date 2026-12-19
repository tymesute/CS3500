package cs3500.threetrios.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

/**
 * Model class for Three Trios game.
 * INVARIANT: grid must be rectangular-shaped.
 */
public class ThreeTriosGameModel implements ThreeTriosModel {
  private Tile[][] grid;
  private int rows;
  private int columns;
  private Player player1;
  private Player player2;
  private Player currentTurn;
  private Random random;
  private boolean gameHasStarted;
  private boolean gameIsOver;
  private final List<ModelListener> listeners = new ArrayList<>();


  /**
   * Instantiates a game of Three Trios with arbitrary grid and player values.
   */
  public ThreeTriosGameModel() {
    this.rows = 0;
    this.columns = 0;
    this.grid = new Tile[3][3];
    this.player1 = new HumanPlayer(new ArrayList<>());
    this.player2 = new HumanPlayer(new ArrayList<>());
    this.gameHasStarted = false;
    this.gameIsOver = false;
  }

  /**
   * Instantiates a game of Three Trios with arbitrary grid and player values and a random
   * variable to shuffle the deck of cards.
   * @param random random to shuffle the deck of cards
   */
  public ThreeTriosGameModel(Random random) {
    if (random == null) {
      throw new IllegalArgumentException("Random cannot be null.");
    }
    this.rows = 0;
    this.columns = 0;
    this.grid = null;
    this.player1 = new HumanPlayer(new ArrayList<>());
    this.player2 = new HumanPlayer(new ArrayList<>());
    this.random = random;
    this.gameHasStarted = false;
    this.gameIsOver = false;
  }

  // --------------------------Assignment 6---------------------------------

  @Override
  public void addModelListener(ModelListener listener) {
    if (listener == null) {
      throw new IllegalArgumentException("Listener cannot be null.");
    }
    listeners.add(listener);
  }

  private void notifyListeners() {
    for (ModelListener listener : listeners) {
      listener.onModelStateChanged();
    }
  }

  @Override
  public void switchTurn() {
    if (currentTurn.equals(player1)) {
      currentTurn = player2;
    } else {
      currentTurn = player1;
    }
  }
  //-----------------------------------------------------------------------------------

  @Override
  public void startGame(Tile[][] gridConfig, List<Card> cardConfig, boolean shuffle,
                        Player player1, Player player2) {
    if (this.gameHasStarted || this.gameIsOver) {
      throw new IllegalStateException("Game has already started or is over");
    }
    //if number of cells in grid N is odd
    if (checkNumCells(gridConfig) % 2 == 0) {
      throw new IllegalArgumentException("Number of cells must be odd.");
    }
    //check if cardConfig is N+1
    if (cardConfig.size() != (checkNumCells(gridConfig) + 1)) {
      throw new IllegalArgumentException("Invalid card configurations.");
    }
    //check if cards are unique
    if (!areCardsUnique(cardConfig)) {
      throw new IllegalArgumentException("Cards aren't unique.");
    }
    //shuffle or not and with passed in Random object or not
    if (shuffle) {
      if (this.random != null) {
        Collections.shuffle(cardConfig, this.random);
      } else {
        Collections.shuffle(cardConfig);
      }
    }
    this.rows = gridConfig.length;
    this.columns = gridConfig[0].length;
    this.grid = gridConfig;
    this.player1 = player1;
    this.player2 = player2;
    this.gameHasStarted = true;

    //give first N+1/2 to player 1 and then 2
    int halfSize = (checkNumCells(gridConfig) + 1) / 2;

    this.player1.setHand(new ArrayList<>(cardConfig.subList(0, halfSize)));
    this.player2.setHand(new ArrayList<>(cardConfig.subList(halfSize, cardConfig.size())));
    for (Card card : player1.getHand()) {
      card.setOwnerColor(Color.RED);
    }
    // Set the current turn to player1
    currentTurn = player1;
    if (!player1.isHuman()) {
      notifyListeners();
    }
  }

  // --------------------------Assignment 6---------------------------------
  @Override
  public int[] getGridDimensions() {
    checkGameStartedGameOver();

    return new int[]{this.rows, this.columns};
  }

  @Override
  public Card contentOfCell(int row, int column) {
    checkGameStartedGameOver();
    checkDimensionOutOfBound(row, column);

    if (grid[row][column].getTileType() == TileType.HOLE ||
            grid[row][column].getCardOnTile() == null) {
      throw new IllegalArgumentException("No content. Tile is a hole or has null cards.");
    }
    return grid[row][column].getCardOnTile();
  }

  @Override
  public Player getCardOwner(int row, int column) {
    checkGameStartedGameOver();
    checkDimensionOutOfBound(row, column);

    if (grid[row][column].getTileType() == TileType.HOLE) {
      throw new IllegalArgumentException("No content. Tile is a hole.");
    }

    Card cardOnTile = grid[row][column].getCardOnTile();

    if (cardOnTile == null) {
      throw new IllegalArgumentException("No card found on the specified tile.");
    }

    if (cardOnTile.getCardColor() == player1.getPlayerColor()) {
      return player1;
    } else if (cardOnTile.getCardColor() == player2.getPlayerColor()) {
      return player2;
    } else {
      throw new IllegalStateException("Card ownership cannot be determined.");
    }
  }

  @Override
  public boolean canPlayToGrid(int row, int column) {
    return row >= 0 && row < rows && column >= 0 && column < columns &&
            grid[row][column].getTileType() != TileType.HOLE &&
            grid[row][column].getCardOnTile() == null;
  }


  @Override
  public int playerScore(Player player) {
    int playerScore = 0;
    for (Tile[] rows : this.grid) {
      for (Tile tile : rows) {
        switch (tile.getTileType()) {
          case HOLE:
            break;
          case CELL:
            if (tile.getCardOnTile() != null &&
                    tile.getCardOnTile().getCardColor() == player.getPlayerColor()) {
              playerScore++;
            }
            break;
          default:
            throw new IllegalArgumentException("Invalid tile type: " + tile.getTileType());
        }
      }
    }

    return playerScore + player.getHand().size();
  }


  @Override
  public int flippableCardsNum(Card card, int row, int column) {
    checkGameStartedGameOver();
    checkDimensionOutOfBound(row, column);

    if (grid[row][column].getTileType() != TileType.CELL ||
            grid[row][column].getCardOnTile() != null) {
      throw new IllegalArgumentException("Invalid placement. " +
              "Tile is either not a cell or already occupied.");
    }

    Set<String> visited = new HashSet<>();
    return countFlips(card, row, column, visited);
  }

  // helper method to count flippable cards
  private int countFlips(Card card, int row, int column, Set<String> visited) {
    int flipCount = 0;
    String posKey = row + "," + column;

    if (visited.contains(posKey)) {
      return flipCount;
    }
    visited.add(posKey);

    // count in each direction
    flipCount += countFlipsInDirection(card, row, column, row - 1, column,
            "NORTH", "SOUTH", visited);
    flipCount += countFlipsInDirection(card, row, column, row + 1, column,
            "SOUTH", "NORTH", visited);
    flipCount += countFlipsInDirection(card, row, column, row, column + 1,
            "EAST", "WEST", visited);
    flipCount += countFlipsInDirection(card, row, column, row, column - 1,
            "WEST", "EAST", visited);

    return flipCount;
  }

  // helper method to count flips in one direction. Similar logic to compareFlip.
  private int countFlipsInDirection(Card currentCard, int row1, int col1, int row2, int col2,
                                    String direction1, String direction2, Set<String> visited) {
    // check that neighbor cell is within bounds and is a CELL
    if (row2 < 0 || row2 >= rows || col2 < 0 || col2 >= columns ||
            grid[row2][col2].getTileType() != TileType.CELL) {
      return 0;
    }
    Tile neighborTile = grid[row2][col2];
    Card neighborCard = neighborTile.getCardOnTile();

    // if same color or null -> can't flip
    if (neighborCard == null || currentCard.getCardColor().equals(neighborCard.getCardColor())) {
      return 0;
    }

    // compare values
    int currentAttack = currentCard.getAttackValue(direction1);
    int neighborAttack = neighborCard.getAttackValue(direction2);

    if (currentAttack > neighborAttack) {
      return 1 + countFlips(neighborCard, row2, col2, visited);
    }
    return 0;
  }

  // helper method that checks whether a given is out of bounds.
  private void checkDimensionOutOfBound(int row, int column) {
    if (row < 0 || row >= rows || column < 0 || column >= columns) {
      throw new IllegalArgumentException("Position out of bounds: (" + row + ", " + column + ")");
    }
  }

  // helper method that checks whether game has started or is over.
  private void checkGameStartedGameOver() {
    if (!this.gameHasStarted || this.gameIsOver) {
      throw new IllegalStateException("Game hasn't started or is over");
    }
  }


  // ------------------------------------------------------------------------------


  @Override
  public Player getPlayer1() {
    return player1;
  }

  @Override
  public Player getPlayer2() {
    return player2;
  }

  @Override
  public Tile[][] getGrid() {
    return grid;
  }

  @Override
  public Player getCurrentPlayer() {
    return currentTurn;
  }

  @Override
  public int getRows() {
    return rows;
  }

  @Override
  public int getColumns() {
    return columns;
  }

  @Override
  public Tile getTile(int row, int col) {
    checkDimensionOutOfBound(row, col);
    return grid[row][col];
  }

  // checks that all cards in the game are unique
  private boolean areCardsUnique(List<Card> cardConfig) {
    Set<Card> uniqueCards = new HashSet<>();
    for (Card card : cardConfig) {
      if (!uniqueCards.add(card)) {
        return false; // Duplicate found
      }
    }

    return true;
  }

  // returns the number of cells in the grid
  private int checkNumCells(Tile[][] gridConfig) {
    int cellCount = 0;
    for (Tile[] tiles : gridConfig) {
      for (Tile tile : tiles) {
        if (tile.getTileType() == TileType.CELL) {
          cellCount++;
        }
      }
    }
    return cellCount;
  }

  @Override
  public void playToGrid(Card card, int row, int column) {
    checkGameStartedGameOver();
    checkDimensionOutOfBound(row, column);

    if (this.grid[row][column].getTileType() == TileType.CELL
            && this.grid[row][column].getCardOnTile() == null) {
      this.grid[row][column] = new Tile(card, TileType.CELL);
      Set<String> visited = new HashSet<>();
      checkNeighbors(row, column, visited);
      switchTurn();
      notifyListeners(); // Notify all listeners about the state change
    }
    else {
      throw new IllegalArgumentException("Cannot place card here");
    }
    isGameOver();
  }



  // Attack phase of turn behavior
  private void checkNeighbors(int row, int col, Set<String> visited) {
    // Add current position to the visited set to prevent infinite loops
    String posKey = row + "," + col;
    if (visited.contains(posKey)) {
      return;
    }
    visited.add(posKey);

    // Check all directions
    checkNorth(row, col, visited);
    checkSouth(row, col, visited);
    checkEast(row, col, visited);
    checkWest(row, col, visited);
  }

  // Helper methods to check each direction for a neighboring card
  private void checkNorth(int row, int col, Set<String> visited) {
    if (row > 0 && grid[row - 1][col].getTileType() == TileType.CELL) {
      compareAndFlip(row, col, row - 1, col, "NORTH", "SOUTH", visited);
    }
  }

  private void checkSouth(int row, int col, Set<String> visited) {
    if (row < rows - 1 && grid[row + 1][col].getTileType() == TileType.CELL) {
      compareAndFlip(row, col, row + 1, col, "SOUTH", "NORTH", visited);
    }
  }

  private void checkEast(int row, int col, Set<String> visited) {
    if (col < columns - 1 && grid[row][col + 1].getTileType() == TileType.CELL) {
      compareAndFlip(row, col, row, col + 1, "EAST", "WEST", visited);
    }
  }

  private void checkWest(int row, int col, Set<String> visited) {
    if (col > 0 && grid[row][col - 1].getTileType() == TileType.CELL) {
      compareAndFlip(row, col, row, col - 1, "WEST", "EAST", visited);
    }
  }

  // flips enemy player's card if attack value is stronger
  private void compareAndFlip(int row1, int col1, int row2, int col2,
                              String direction1, String direction2, Set<String> visited) {
    Tile currentTile = grid[row1][col1];
    Tile neighborTile = grid[row2][col2];

    if (currentTile.getCardOnTile() != null && neighborTile.getCardOnTile() != null) {
      Card currentCard = currentTile.getCardOnTile();
      Card neighborCard = neighborTile.getCardOnTile();

      int currentAttack = currentCard.getAttackValue(direction1);
      int neighborAttack = neighborCard.getAttackValue(direction2);

      // Flip the neighbor's card if the current card's attack is stronger
      if (currentAttack > neighborAttack
              && !currentCard.getCardColor().equals(neighborCard.getCardColor())) {
        neighborCard.setOwnerColor(currentCard.getCardColor());
        // Recursively call checkNeighbors on the newly flipped card
        checkNeighbors(row2, col2, visited);
      }
    }
  }

  @Override
  public boolean isGameOver() {
    if (!this.gameHasStarted) {
      return false;
    }
    for (Tile[] tiles : this.grid) {
      for (Tile tile : tiles) {
        if (tile.getTileType() == TileType.CELL && tile.getCardOnTile() == null) {
          this.gameIsOver = false;
          return false;
        }
      }
    }
    this.gameIsOver = true;
    return true;
  }

  @Override
  public Player getWinner() {
    if (!this.gameHasStarted) {
      throw new IllegalStateException("Game has not started");
    }
    if (!this.gameIsOver) {
      throw new IllegalStateException("Game isn't over");
    }

    int playerOneTiles = 0;
    int playerTwoTiles = 0;

    for (Tile[] tiles : this.grid) {
      for (Tile tile : tiles) {
        if (tile.getTileType() == TileType.CELL) {
          if (tile.getCardOnTile() != null) {
            if (tile.getCardOnTile().getCardColor() == player1.getPlayerColor()) {
              playerOneTiles++;
            } else if (tile.getCardOnTile().getCardColor() == player2.getPlayerColor()) {
              playerTwoTiles++;
            }
          }
        }
      }
    }

    playerOneTiles += player1.getHand().size();
    playerTwoTiles += player2.getHand().size();

    if (playerOneTiles > playerTwoTiles) {
      return player1;
    } else if (playerTwoTiles > playerOneTiles) {
      return player2;
    } else {
      return null; // Tie
    }
  }

}
