package cs3500.threetrios.controller.configurationreader;

import java.io.IOException;

import cs3500.threetrios.model.Tile;

/**
 * Reads card and game configuration files for Three Trios game
 * such that the model can interpret and use them.
 * @param <T> Card or game type
 */
public interface ConfigurationReader<T> {

  /**
   * Reads the given file and returns the cards or grid to be used in the game.
   *
   * @return cards/grid of three trios game
   * @throws IOException if the file is in the incorrect format
   */
  T readConfig() throws IOException;
}
