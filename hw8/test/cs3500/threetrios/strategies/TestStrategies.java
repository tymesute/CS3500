package cs3500.threetrios.strategies;

import org.junit.Assert;
import org.junit.Test;

import java.util.ArrayList;

import cs3500.threetrios.model.Card;
import cs3500.threetrios.model.Color;
import cs3500.threetrios.model.HumanPlayer;

/**
 * Tests strategies for Three Trios game.
 */
public class TestStrategies {

  @Test
  public void testCornerStrategyChecksAllCorners() {
    InspectedCoordsMock mockModel = new InspectedCoordsMock();

    CornerStrategy cornerStrategy = new CornerStrategy();
    cornerStrategy.chooseMove(mockModel, new HumanPlayer(new ArrayList<>()));

    String log = mockModel.toString();
    Assert.assertTrue(log.contains("Inspected (0,0)"));
    Assert.assertTrue(log.contains("Inspected (0,2)"));
    Assert.assertTrue(log.contains("Inspected (2,0)"));
    Assert.assertTrue(log.contains("Inspected (2,2)"));
  }

  @Test
  public void testFlipMaxStrategyChecksAllPositions() {
    InspectedCoordsMock mockModel = new InspectedCoordsMock();
    FlipMaxStrategy maxFlipStrategy = new FlipMaxStrategy();
    maxFlipStrategy.chooseMove(mockModel, new HumanPlayer(new ArrayList<>()));

    String log = mockModel.toString();
    for (int row = 0; row < 3; row++) {
      for (int col = 0; col < 3; col++) {
        Assert.assertTrue(log.contains("Inspected (" + row + "," + col + ")"));
      }
    }
  }

  @Test
  public void testChooseMoveWithCustomScores() {
    CustomMoveScoreMock model = new CustomMoveScoreMock(3, 3);
    FlipMaxStrategy strategy = new FlipMaxStrategy();

    model.setMoveScore(0, 0, 5);  // Top-left corner has score 5
    model.setMoveScore(0, 2, 10); // Top-right corner has score 10
    model.setMoveScore(2, 0, 3);  // Bottom-left corner has score 3
    model.setMoveScore(2, 2, 8);  // Bottom-right corner has score 8

    ArrayList<Card> hand = new ArrayList<>();
    hand.add(new Card("card1", Color.RED, 1, 2, 3, 4));

    Move chosenMove = strategy.chooseMove(model, new HumanPlayer(new ArrayList<>()));

    Assert.assertEquals(new Move(0, 0, 0, 0), chosenMove);
  }



  /*
   * Tests:
   * - Transcript mock
   *    - Corner strategy checks all corners with transcript
   *    - FlipMax strategy checks all possible moves
   * - Fake move score mock
   *    - FlipMax strategy chooses the move with the best score
   *    - Corner strategy chooses the best corner
   * - No corners mock
   *    - Corner strategy chooses upper left most position with card 0 if no corners are open
   * - Corner tie mock
   *    - Corner strategy breaks ties by choosing upper left most move
   * - FlipMax tie mock
   *    - FlipMax breaks ties by choosing upper left most move
   */
}
