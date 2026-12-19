package cs3500.solored;

import cs3500.solored.model.hw02.SoloRedGameModel;
import cs3500.solored.model.hw04.AbstractSoloRed;

/**
 * Test class for model.
 */
public class TestSoloRedGameModel extends AbstractSoloRedTest {

  @Override
  protected AbstractSoloRed createModel() {
    return new SoloRedGameModel();
  }
}
