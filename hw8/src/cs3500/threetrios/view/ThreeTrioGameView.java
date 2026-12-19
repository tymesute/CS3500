package cs3500.threetrios.view;

import java.io.IOException;

/**
 * The interface for the text-based view.
 */
public interface ThreeTrioGameView {

  /**
   * Renders a some graphical view of the Three Trios game.
   * @throws IOException if an error occurs with input/output
   */
  void render() throws IOException;


  /**
   * Creates a String with the state out of the game.
   * @return String output in the console.
   */
  String toString();
}
