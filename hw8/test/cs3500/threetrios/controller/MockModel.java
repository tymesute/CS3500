package cs3500.threetrios.controller;

import cs3500.threetrios.model.Card;
import cs3500.threetrios.model.ModelListener;
import cs3500.threetrios.model.Player;
import cs3500.threetrios.model.Tile;
import cs3500.threetrios.model.TileType;
import cs3500.threetrios.model.ThreeTriosModel;

import java.util.List;

/**
 * Mock model for test with controller.
 */
public class MockModel implements ThreeTriosModel {
  private final StringBuilder log = new StringBuilder();
  private Player player1;
  private Player player2;
  private Player currentPlayer;
  private Tile[][] grid;

  /**
   * Constructs a mock model.
   * @param player1 player in the model
   */
  public MockModel(Player player1) {
    this.player1 = player1;
    this.currentPlayer = player1;

    grid = new Tile[4][4];
    for (int i = 0; i < 4; i++) {
      for (int j = 0; j < 4; j++) {
        grid[i][j] = new Tile(null, TileType.CELL);
      }
    }
  }


  @Override
  public void addModelListener(ModelListener listener) {
    log.append("addModelListener called\n");
  }

  @Override
  public void switchTurn() {
    log.append("switchTurn called\n");
    currentPlayer = (currentPlayer == player1) ? player2 : player1;
  }

  @Override
  public void startGame(Tile[][] gridConfig, List<Card> cardConfig, boolean shuffle,
                        Player player1, Player player2) {
    this.grid = gridConfig;
    this.player1 = player1;
    this.player2 = player2;
    this.currentPlayer = player1;
    log.append("startGame called\n");
  }

  @Override
  public Player getPlayer1() {
    log.append("getPlayer1 called\n");
    return player1;
  }

  @Override
  public Player getPlayer2() {
    log.append("getPlayer2 called\n");
    return player2;
  }

  @Override
  public Player getCurrentPlayer() {
    log.append("getCurrentPlayer called\n");
    return currentPlayer;
  }

  @Override
  public int getRows() {
    log.append("getRows called\n");
    return grid.length;
  }

  @Override
  public int getColumns() {
    log.append("getColumns called\n");
    return grid[0].length;
  }

  @Override
  public Tile getTile(int row, int col) {
    log.append("getTile called with row = ").append(row).append(", col = ")
            .append(col).append("\n");
    return grid[row][col];
  }

  @Override
  public boolean isGameOver() {
    log.append("isGameOver called\n");
    return false;
  }

  @Override
  public Player getWinner() {
    log.append("getWinner called\n");
    return null;
  }

  @Override
  public void playToGrid(Card card, int row, int column) {
    log.append("playToGrid called with card = ").append(card.getCardName())
            .append(", row = ").append(row)
            .append(", column = ").append(column).append("\n");

    grid[row][column] = new Tile(card, TileType.CELL);
  }

  @Override
  public int[] getGridDimensions() {
    log.append("getGridDimensions called\n");
    return new int[]{grid.length, grid[0].length};
  }

  @Override
  public Card contentOfCell(int row, int column) {
    log.append("contentOfCell called with row = ").append(row).append(", column = ")
            .append(column).append("\n");
    return grid[row][column].getCardOnTile();
  }

  @Override
  public Player getCardOwner(int row, int column) {
    log.append("getCardOwner called with row = ").append(row).append(", column = ")
            .append(column).append("\n");
    Tile tile = grid[row][column];
    if (tile.getCardOnTile() != null) {
      return (tile.getCardOnTile().getCardColor()
              == player1.getPlayerColor()) ? player1 : player2;
    }
    return null;
  }

  @Override
  public boolean canPlayToGrid(int row, int column) {
    log.append("canPlayToGrid called with row = ").append(row)
            .append(", col = ").append(column).append("\n");
    return grid[row][column].getTileType() == TileType.CELL && grid[row][column].getCardOnTile()
            == null;
  }

  @Override
  public int playerScore(Player player) {
    log.append("playerScore called for player = ").append(player.getPlayerColor()).append("\n");
    int score = 0;
    for (Tile[] row : grid) {
      for (Tile tile : row) {
        if (tile.getCardOnTile() != null && tile.getCardOnTile().getCardColor()
                == player.getPlayerColor()) {
          score++;
        }
      }
    }
    return score;
  }

  @Override
  public int flippableCardsNum(Card card, int row, int column) {
    log.append("flippableCardsNum called with card = ").append(card)
            .append(", row = ").append(row)
            .append(", column = ").append(column).append("\n");
    return 0;
  }

  @Override
  public Tile[][] getGrid() {
    log.append("getGrid called\n");
    return grid;
  }

  /**
   * Gets a log of all the methods that were called.
   * @return String of the called methods
   */
  public String getLog() {
    return log.toString();
  }
}
