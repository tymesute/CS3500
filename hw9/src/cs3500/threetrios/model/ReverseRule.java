package cs3500.threetrios.model;

/**
 * Decorator class for reverse rule.
 */
public class ReverseRule implements BattleRule {
  private final BattleRule baseRule;

  /**
   * Reverse rule constructor which takes in a bases rule using decorator pattern.
   * @param baseRule rule applied first to battle.
   */
  public ReverseRule(BattleRule baseRule) {
    this.baseRule = baseRule;
  }

  @Override
  public boolean shouldFlip(Card attacker, Card defender, String attackerDirection,
                            String defenderDirection) {
    int attackerValue = attacker.getAttackValue(attackerDirection);
    int defenderValue = defender.getAttackValue(defenderDirection);

    if (attackerValue == defenderValue) {
      return false;
    }

    return !baseRule.shouldFlip(attacker, defender, attackerDirection, defenderDirection);
  }
}

