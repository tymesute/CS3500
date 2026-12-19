package cs3500.threetrios.model;

/**
 * Interface for level 1 battle rule using decorator pattern.
 */
public interface BattleRule {

  /**
   * Given 2 cards, determine whether the defender card should flip.
   * @param attacker card placed after.
   * @param defender card already on the grid.
   * @param attackerDirection NSEW direction that faces the defender's card.
   * @param defenderDirection NSEW direction faces the attacker's card.
   * @return to flip defender's card or not.
   */
  boolean shouldFlip(Card attacker, Card defender, String attackerDirection,
                     String defenderDirection);
}
