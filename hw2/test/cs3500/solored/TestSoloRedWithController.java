package cs3500.solored;

import cs3500.solored.model.hw02.SoloRedGameModel;
import cs3500.solored.model.hw04.AbstractSoloRed;

/**
 * Represents a factory method class that returns a new instance of the Solo Red Game Model.
 */
public class TestSoloRedWithController extends AbstractSoloRedControllerTest {

  @Override
  protected AbstractSoloRed createModel() {
    return new SoloRedGameModel();
  }
}
