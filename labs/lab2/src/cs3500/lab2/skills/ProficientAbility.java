package cs3500.lab2.skills;

import java.util.Objects;


/**
 * Represents a proficient ability.
 */
public class ProficientAbility extends Ability {

  final Proficiency proficiency;

  /**
   * Creates a new proficient ability object.
   * @param ability ability associated.
   * @param proficiency level of proficiency of that ability,
   */
  public ProficientAbility(String ability, Proficiency proficiency) {
    super(ability);
    this.proficiency = proficiency;
  }

  protected boolean isSatisfiedBy(Ability other) {
    if (other instanceof ProficientAbility) {
      ProficientAbility that = (ProficientAbility) other;
      return this.ability.equals(that.ability);
    }
    return super.isSatisfiedBy(other);
  }


  @Override
  public boolean equals(Object other) {
    if (!(other instanceof ProficientAbility)) {
      return false;
    }
    ProficientAbility that = (ProficientAbility) other;
    return this.ability.equals(that.ability);
  }


  @Override
  public int hashCode() {
    return Objects.hash(ability, proficiency);
  }

}
