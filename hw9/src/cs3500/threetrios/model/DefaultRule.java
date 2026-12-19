package cs3500.threetrios.model;

/**
 * The base default out-of-the-box rule of ThreeTrios for card battle.
 */
public class DefaultRule implements BattleRule {
  @Override
  public boolean shouldFlip(Card attacker, Card defender, String attackerDirection,
                            String defenderDirection) {
    return attacker.getAttackValue(attackerDirection) > defender.getAttackValue(defenderDirection);
  }
}
