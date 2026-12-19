package cs3500.threetrios.model;

/**
 * Immutable interface for the ThreeTrioModel.
 */
public interface ReadonlyThreeTriosModel {


  // --------------------------Assignment 6---------------------------------
  /**
   * Method to get the dimension of the grid in an array.
   * @return dimension of grid.
   */
  int[] getGridDimensions();

  /**
   * Method to get the content (card) on the cell.
   * @param row row of the grid 0-based.
   * @param column column of the grid 0-based.
   * @return the card on teh cell.
   */
  Card contentOfCell(int row, int column);

  /**
   * Method that given a card at a coordinate, get the owner.
   * @param row row of the grid 0-based.
   * @param column column of the grid 0-based.
   * @return card owner.
   */
  Player getCardOwner(int row, int column);


  /**
   * Determines whether a card can be played given a coordinate.
   * @param row row of the grid 0-based.
   * @param column column of the grid 0-based.
   * @return can be played or not.
   */
  boolean canPlayToGrid(int row, int column);

  /**
   * A method to determine the number of cards that will be flipped when
   * a card is played to a coordinate.
   * @param card card to be played
   * @param row row of the grid 0-based.
   * @param column column of the grid 0-based.
   * @return number of cards that can be flipped.
   */
  int flippableCardsNum(Card card, int row, int column);

  /**
   * The current score of the player which is the sum of the number of
   * the player's card on the grid and the number of cards in their hand.
   * @param player the given player.
   * @return the player's score.
   */
  int playerScore(Player player);


  //-----------------------------------------------------------------------


  /**
   * Method to get the cards in player1.
   * @return the corresponding player.
   */
  Player getPlayer1();


  /**
   * Method to get the cards in player2.
   * @return the corresponding player.
   */
  Player getPlayer2();


  /**
   * Methods to get the grid of the model.
   * @return the 2D array grid.
   */
  Tile[][] getGrid();


  /**
   * Returns the player whose turn it is.
   * @return current player
   */
  Player getCurrentPlayer();

  /**
   * Returns the number of rows in the game.
   * @return rows
   */
  int getRows();

  /**
   * Returns the number of columns in the game.
   * @return columns
   */
  int getColumns();

  /**
   * Returns the tile at the given grid coordinates.
   * @param row row of tile
   * @param col column of tile
   * @return tile at the given grid coordinates
   */
  Tile getTile(int row, int col);

  /**
   * Checks if the game is over (all cells are filled).
   * @return true iff game is over
   */
  boolean isGameOver();

  /**
   * Returns the winner of the game.
   * Requires game to be over.
   * @return player that won
   */
  Player getWinner();
}
