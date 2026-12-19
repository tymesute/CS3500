package cs3500.threetrios.view;

import cs3500.threetrios.controller.Features;
import cs3500.threetrios.model.Color;

/**
 * Interface for graphical view of Three Trios game.
 */
public interface ThreeTriosView {
  /**
   * A method that uses the Command Callback Pattern. Connects listeners to the corresponding
   * features.
   * @param features all the features defined in the controller.
   */
  void addFeatures(Features features);


  /**
   * A method that once a card clicked, checks the player's color and highlights the
   * coresponding card.
   * @param playerColor red or blue.
   * @param cardIndex the index of the card clicked.
   */
  void highlightCard(Color playerColor, int cardIndex);

  /**
   * Updates the view to the latest state of the game.
   */
  void refreshView();

  /**
   * Sets the title of the player's window.
   * @param yourTurn message indicating their turn
   */
  void setTitle(String yourTurn);
}
