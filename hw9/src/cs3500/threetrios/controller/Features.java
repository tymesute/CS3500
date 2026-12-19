package cs3500.threetrios.controller;

import cs3500.threetrios.model.Color;

/**
 * Interface for features that the view can delegate to the controller, uses
 * the observer pattern.
 */
public interface Features {
  /**
   * Selects a card from the player's hand given the player's color and
   * the card's index.
   * @param playerColor RED or BLUE
   * @param cardIndex 0'based index of card in the player's hand
   */
  void selectCard(Color playerColor, int cardIndex);

  /**
   * Method to click the tile on the grid. If a card is selected, the player
   * can play to the grid.
   * @param row 0 based row on the grid.
   * @param col 0 based column on the grid.
   */
  void tileClicked(int row, int col);

  /**
   * Automatically makes a move for a Machine Player after a human player makes a move, or when
   * the game starts (if machine player is player 1).
   */
  void makeAIMove();
}