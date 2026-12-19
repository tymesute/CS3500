package cs3500.threetrios.model;

/**
 * Decorator class for fallen-ace rule.
 */
public class FallenAceRule implements BattleRule {
  private final BattleRule baseRule;

  /**
   * Fallen ace constructor which takes in a bases rule using decorator pattern.
   * @param baseRule rule applied first to battle.
   */
  public FallenAceRule(BattleRule baseRule) {
    this.baseRule = baseRule;
  }


  @Override
  public boolean shouldFlip(Card attacker, Card defender, String attackerDirection,
                            String defenderDirection) {
    if (attacker.getAttackValue(attackerDirection) == 1
            && defender.getAttackValue(defenderDirection) == 10) {
      return true;
    }

    if (defender.getAttackValue(defenderDirection) == 1
            && attacker.getAttackValue(attackerDirection) == 10) {
      return false;
    }

    return baseRule.shouldFlip(attacker, defender, attackerDirection, defenderDirection);
  }
}
