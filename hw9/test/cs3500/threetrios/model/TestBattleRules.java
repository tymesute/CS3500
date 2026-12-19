package cs3500.threetrios.model;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

/**
 * Class to test all level 1 battle rules.
 */
public class TestBattleRules {
  private BattleRule defaultRule;
  private BattleRule fallenAceRule;
  private BattleRule reverseRule;
  private BattleRule reverseFallenAceRule;

  @Before
  public void setUp() throws Exception {
    defaultRule = new DefaultRule();
    fallenAceRule = new FallenAceRule(new DefaultRule());
    reverseRule = new ReverseRule(new DefaultRule());
    reverseFallenAceRule = new ReverseRule(new FallenAceRule(new DefaultRule()));
  }

  @Test
  public void testDefaultRule() {
    Card attacker = new Card("attacker", Color.RED, 4, 3, 2, 1);
    Card defender = new Card("defender", Color.BLUE, 7, 8, 9, 9);

    // 4 < 7, no flip
    Assert.assertFalse(defaultRule.shouldFlip(attacker, defender, "NORTH",
            "SOUTH"));

    // 4 > 3, flip
    defender = new Card("defender", Color.BLUE, 3, 2, 1, 1);
    Assert.assertTrue(defaultRule.shouldFlip(attacker, defender, "NORTH",
            "SOUTH"));
  }

  @Test
  public void testFallenAceRule() {
    Card attacker = new Card("attacker", Color.RED, 3, 1, 2, 1);
    Card defender = new Card("defender", Color.BLUE, 10, 2, 2, 2);

    // 1 beats A
    Assert.assertTrue(fallenAceRule.shouldFlip(attacker, defender, "SOUTH",
            "NORTH"));

    // 4 > 2, flip
    attacker = new Card("attacker", Color.RED, 4, 3, 2, 1);
    Assert.assertTrue(fallenAceRule.shouldFlip(attacker, defender, "NORTH",
            "SOUTH"));
  }

  @Test
  public void testReverseRule() {
    Card attacker = new Card("attacker", Color.RED, 4, 3, 2, 1);
    Card defender = new Card("defender", Color.BLUE, 3, 2, 1, 1);

    // 4 > 2, flip -> but reverse so no flip
    Assert.assertFalse(reverseRule.shouldFlip(attacker, defender, "NORTH",
            "SOUTH"));
  }

  @Test
  public void testReverseFallenAceRule() {
    Card attacker = new Card("attacker", Color.RED, 10, 10, 2, 1);
    Card defender = new Card("defender", Color.BLUE, 2, 1, 9, 9);

    // A > 1, so flip (reverse fallen ace)
    Assert.assertTrue(reverseFallenAceRule.shouldFlip(attacker, defender, "NORTH",
            "SOUTH"));

    // 1 < A but reversed fallen ace, so no flip
    attacker = new Card("attacker", Color.RED, 1, 1, 2, 1);
    defender = new Card("defender", Color.BLUE, 9, 10, 9, 9);
    Assert.assertFalse(reverseFallenAceRule.shouldFlip(attacker, defender, "NORTH",
            "SOUTH"));

    // 3 > 2, but reversed so no flip
    attacker = new Card("attacker", Color.RED, 3, 4, 2, 1);
    defender = new Card("defender", Color.BLUE, 1, 2, 2, 2);
    Assert.assertFalse(reverseFallenAceRule.shouldFlip(attacker, defender, "NORTH",
            "SOUTH"));
  }

  @Test
  public void testEdgeCaseEqualCards() {
    Card attacker = new Card("attacker", Color.RED, 5, 5, 5, 5);
    Card defender = new Card("defender", Color.BLUE, 5, 5, 5, 5);

    Assert.assertFalse(defaultRule.shouldFlip(attacker, defender, "NORTH",
            "SOUTH"));
    Assert.assertFalse(reverseRule.shouldFlip(attacker, defender, "NORTH",
            "SOUTH"));
    Assert.assertFalse(fallenAceRule.shouldFlip(attacker, defender, "NORTH",
            "SOUTH"));
    Assert.assertFalse(reverseFallenAceRule.shouldFlip(attacker, defender, "NORTH",
            "SOUTH"));
  }



}
