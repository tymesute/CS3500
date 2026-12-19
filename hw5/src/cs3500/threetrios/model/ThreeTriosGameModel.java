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

  /**
   * Instantiates a game of Three Trios with arbitrary grid and player values.
   */
  public ThreeTriosGameModel() {
    this.rows = 0;
    this.columns = 0;
    this.grid = null;
    this.player1 = null;
    this.player2 = null;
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
    this.player1 = null;
    this.player2 = null;
    this.random = random;
    this.gameHasStarted = false;
    this.gameIsOver = false;
  }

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
    if (row < 0 || row >= rows || col < 0 || col >= columns) {
      throw new IllegalArgumentException("Position out of bounds: (" + row + ", " + col + ")");
    }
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
    if (!this.gameHasStarted || this.gameIsOver) {
      throw new IllegalStateException("Game hasn't started or is over");
    }
    if (row < 0 || row >= getRows() || column < 0 || column >= getColumns()) {
      throw new IllegalArgumentException("Cannot place card outside of grid bounds.");
    }

    if (this.grid[row][column].getTileType() == TileType.CELL
            && this.grid[row][column].getCardOnTile() == null) {
      this.grid[row][column] = new Tile(card, TileType.CELL);
      Set<String> visited = new HashSet<>();
      checkNeighbors(row, column, visited);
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
        if (tile.getTileType() == TileType.CELL
                && tile.getCardOnTile().getCardColor() == Color.BLUE) {
          playerOneTiles++;
        } else if (tile.getTileType() == TileType.CELL
                && tile.getCardOnTile().getCardColor() == Color.RED) {
          playerTwoTiles++;
        }
      }
    }
    if (playerOneTiles > playerTwoTiles) {
      return player1;
    } else if (playerTwoTiles > playerOneTiles) {
      return player2;
    } else {
      throw new RuntimeException("Cannot find winner.");
    }
  }
}
