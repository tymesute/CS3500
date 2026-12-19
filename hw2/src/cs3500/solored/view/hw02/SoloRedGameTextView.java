package cs3500.solored.view.hw02;

import java.io.IOException;

import cs3500.solored.model.hw02.RedGameModel;

/**
 * Represents the text view implementation for Solo Red 7 that renders the game state in
 * a text format to the player.
 *
 */
public class SoloRedGameTextView implements RedGameView {
  private final RedGameModel<?> model;
  private Appendable out;

  /**
   * Represents the text iview constructor of the game.
   * @param model takes in the model.
   */
  public SoloRedGameTextView(RedGameModel<?> model) {
    this.model = model;
    this.out = null;
  }

  /**
   * Second game constructor that takes in a model and an appendable.
   * @param model model of the game
   * @param out output of the game.
   * @throws IOException exception thrown when rendering fails.
   */
  public SoloRedGameTextView(RedGameModel<?> model, Appendable out) throws IOException {
    if (model == null || out == null) {
      throw new IllegalArgumentException("Model or Appendable cannot be null");
    }
    this.model = model;
    this.out = out;
  }

  @Override
  public void render() throws IOException {
    this.out.append(this.toString());
  }


  @Override
  public String toString() {
    String canvas = "Canvas: " + model.getCanvas().toString().charAt(0) + "\n";
    StringBuilder palettes = new StringBuilder();

    for (int i = 0; i < model.numPalettes(); i++) {
      if (i == model.winningPaletteIndex()) {
        palettes.append("> ");
      }

      palettes.append("P").append(i + 1).append(": ");

      if (model.getPalette(i).isEmpty()) {
        palettes.append("");
      } else {
        for (Object card : model.getPalette(i)) {
          palettes.append(card.toString()).append(" ");
        }
        palettes = new StringBuilder(palettes.toString().trim());
      }

      palettes.append("\n");
    }

    StringBuilder hand = new StringBuilder("Hand: ");
    if (model.getHand().isEmpty()) {
      hand.append("");
    } else {
      for (Object card : model.getHand()) {
        hand.append(card.toString()).append(" ");
      }
      hand = new StringBuilder(hand.toString().trim());
    }

    return canvas + palettes + hand;
  }

}
