package cs3500.threetrios.model;

/**
 * Listener interface for classes that listens to the changes in the model.
 */
public interface ModelListener {


  /**
   * Observer method which indicates when there is changes in the model.
   */
  void onModelStateChanged();

  /**
   * Displays the winner of the game along with the score at the end of the game.
   */
  void displayWinner();
}
