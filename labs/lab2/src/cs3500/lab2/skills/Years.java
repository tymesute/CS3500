package cs3500.lab2.skills;

/**
 * Represents the number of years of experience.
 * As a requirement, it is satisfied if another Year
 * meets or exceeds the number of years in this skill.
 */
public class Years extends AbstractSkill {

  private final int numYears;

  /**
   * Creates a year object.
   * @param y years
   */
  public Years(int y) {
    if (y < 0) {
      throw new IllegalArgumentException("Years cannot be negative");
    }
    this.numYears = y;
  }

  @Override
  protected boolean isSatisfiedBy(AbstractSkill that) {
    if (!(that instanceof Years)) {
      return false;
    }
    Years other = (Years) that;
    return other.numYears >= this.numYears;
  }

  @Override
  protected boolean sameSkill(AbstractSkill that) {
    if (!(that instanceof Years)) {
      return false;
    }
    Years other = (Years) that;
    return this.numYears == other.numYears;
  }
}
