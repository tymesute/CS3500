package cs3500.solored;

import cs3500.solored.model.hw02.GameCard;
import cs3500.solored.model.hw02.RedGameModel;
import cs3500.solored.model.hw02.SoloRedGameModel;
import cs3500.solored.model.hw04.AdvancedSoloRedGameModel;
import cs3500.solored.model.hw04.RedGameCreator;
import org.junit.Test;

import static org.junit.Assert.assertTrue;

/**
 * Test class for RedGameCreator to create different game types.
 */
public class TestRedGameCreator {
  @Test
  public void testCreateBasicGame() {
    RedGameModel<GameCard> game = RedGameCreator.createGame(RedGameCreator.GameType.BASIC);
    assertTrue(game instanceof SoloRedGameModel);
  }

  @Test
  public void testCreateAdvancedGame() {
    RedGameModel<GameCard> game = RedGameCreator.createGame(RedGameCreator.GameType.ADVANCED);
    assertTrue(game instanceof AdvancedSoloRedGameModel);
  }

  @Test(expected = NullPointerException.class)
  public void testCreateInvalidGameType() {
    RedGameCreator.createGame(null);
  }
}
