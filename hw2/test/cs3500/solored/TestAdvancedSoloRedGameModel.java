package cs3500.solored;

import org.junit.Assert;
import org.junit.Test;
import cs3500.solored.model.hw04.AbstractSoloRed;
import cs3500.solored.model.hw04.AdvancedSoloRedGameModel;

/**
 * Test class for the advanced version of solo red which extends shared test from an
 * abstract test class.
 */
public class TestAdvancedSoloRedGameModel extends AbstractSoloRedTest {

  @Override
  protected AbstractSoloRed createModel() {
    return new AdvancedSoloRedGameModel();
  }

  @Test
  public void TestDrawTwoAfterPlayToCanvasPalette() {
    model.startGame(deck, false, 4, 5);
    model.playToCanvas(3);
    model.playToPalette(1, 0);
    model.drawForHand();
    Assert.assertEquals(5, model.getHand().size());
  }

  @Test
  public void testDrawOnePlayToPalette() {
    model.startGame(deck, false, 4, 4);
    model.playToPalette(1, 0);
    model.drawForHand();
    Assert.assertEquals(4, model.getHand().size());
  }

  @Test
  public void testDrawOnePlayToCanvasFalseCondition() {
    model.startGame(deck, false, 4, 5);
    model.playToCanvas(0);
    model.drawForHand();
    Assert.assertEquals(5, model.getHand().size());
  }

  @Test
  public void testDrawOnePlayToCanvasTrueCondition() {
    model.startGame(deck, false, 3, 3);
    model.playToCanvas(0);
    model.drawForHand();
    Assert.assertEquals(3, model.getHand().size());
  }
}

