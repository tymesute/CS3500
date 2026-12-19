package cs3500.simon.view;

import cs3500.simon.model.ColorGuess;

/**
 * Interface for all the feature in view.
 */
public interface ViewFeatures {
  void selectedColor(ColorGuess s);

  void quit();
}
