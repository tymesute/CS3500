package cs3500.solored;

import cs3500.solored.model.hw04.AbstractSoloRed;
import cs3500.solored.model.hw04.AdvancedSoloRedGameModel;

/**
 * Represents a factory method class that returns a new instance of the Advanced Solo Red Game
 * Model.
 */
public class TestAdvancedSoloRedWithController extends AbstractSoloRedControllerTest {

  @Override
  protected AbstractSoloRed createModel() {
    return new AdvancedSoloRedGameModel();
  }
}
