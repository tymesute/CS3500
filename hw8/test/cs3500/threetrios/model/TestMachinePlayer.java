package cs3500.threetrios.model;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import cs3500.threetrios.strategies.CornerStrategy;
import cs3500.threetrios.strategies.FlipMaxStrategy;
import cs3500.threetrios.strategies.ThreeTriosStrategy;

import static org.junit.Assert.assertEquals;

/**
 * Class to test Machine Players in Three Trios.
 */
public class TestMachinePlayer {
  private Player player;
  private List<Card> hand;
  private ThreeTriosStrategy strategy;

  @Before
  public void setUp() {
    hand = new ArrayList<>();
    hand.add(new Card("Card1", Color.RED, 1, 2, 3, 4));
    hand.add(new Card("Card2", Color.RED, 2, 3, 4, 1));
    strategy = new CornerStrategy();

    player = new MachinePlayer(hand, strategy);
  }

  @Test
  public void testGetPlayerColor() {
    assertEquals(Color.RED, player.getPlayerColor());
  }

  @Test
  public void testGetHand() {
    assertEquals(hand, player.getHand());
  }

  @Test
  public void testGetCardFromHandValidIndex() {
    Card card = player.getCardFromHand(0);
    assertEquals("Card1", card.getCardName());
  }

  @Test(expected = IllegalArgumentException.class)
  public void testGetCardFromHandInvalidIndex() {
    player.getCardFromHand(10);
  }

  @Test
  public void testIsHuman() {
    Assert.assertFalse(player.isHuman());
  }

  @Test
  public void testSetHand() {
    List<Card> newHand = new ArrayList<>();
    newHand.add(new Card("Card3", Color.BLUE, 1, 1, 1, 1));
    player.setHand(newHand);
    Assert.assertEquals(newHand, player.getHand());
  }

  @Test
  public void testRemoveFromHand() {
    Card cardToRemove = hand.get(0);
    Assert.assertTrue(player.removeFromHand(cardToRemove));
    Assert.assertFalse(player.getHand().contains(cardToRemove));
  }

  @Test
  public void testRemoveFromHandCardNotInHand() {
    Card cardNotInHand = new Card("NonExistentCard", Color.BLUE,
            1, 1, 1, 1);
    Assert.assertFalse(player.removeFromHand(cardNotInHand));
  }

  @Test
  public void testEqualsAndHashCode() {
    Player otherPlayer = new MachinePlayer(hand, strategy);
    Assert.assertEquals(player, otherPlayer);
    Assert.assertEquals(player.hashCode(), otherPlayer.hashCode());
  }

  @Test
  public void testNotEquals() {
    List<Card> differentHand = new ArrayList<>();
    differentHand.add(new Card("DifferentCard", Color.BLUE,
            1, 1, 1, 1));
    Player otherPlayer = new MachinePlayer(differentHand, new FlipMaxStrategy());
    Assert.assertNotEquals(player, otherPlayer);
  }

  @Test
  public void testGetStrategy() {
    Assert.assertEquals(new CornerStrategy(), player.getStrategy());
  }
}
