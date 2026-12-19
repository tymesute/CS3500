package cs3500.lab2.skills;

import java.util.Objects;

/**
 * Represents the ability class.
 */
public class Ability extends AbstractSkill {

  final String ability;

  /**
   * Creates an ability object.
   * @param ability ability of person.
   */
  public Ability(String ability) {
    Objects.requireNonNull(ability);
    this.ability = ability;
  }


  @Override
  protected boolean isSatisfiedBy(AbstractSkill other) {
    if (!(other instanceof Ability)) {
      return false;
    }
    Ability that = (Ability) other;
    return that.ability.equals(this.ability);
  }

  @Override
  protected boolean sameSkill(AbstractSkill that) {
    if (!(that instanceof Years)) {
      return false;
    }
    Ability other = (Ability) that;
    return other.ability.equals(this.ability);
  }
}
