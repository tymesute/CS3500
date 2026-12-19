package cs3500.solored.controller;

import java.util.List;

import cs3500.solored.model.hw02.Card;
import cs3500.solored.model.hw02.RedGameModel;

/**
 * Behaviours for the Red Game controller that is used to interact with
 * the model and the player.
 */
public interface RedGameController {
  /**
   * Method used to start the controller.
   * @param model model of the game.
   * @param deck deck of cards.
   * @param shuffle whether order of card is randomized.
   * @param numPalettes number of palettes in the game;
   * @param handSize max number of cards a player's allowed to hold.
   * @param <C> generic type used in the controller.
   * @throws IllegalArgumentException if provided model is null.
   * @throws IllegalStateException only if the controller is unable to successfully.
   *     receive input or transmit output.
   * @throws IllegalArgumentException if game cannot be started
   */
  <C extends Card> void playGame(RedGameModel<C> model, List<C> deck, boolean shuffle,
                                 int numPalettes, int handSize);


}
