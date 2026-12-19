package cs3500.lab2.skills;

import java.util.Objects;

abstract class AbstractSkill implements Skill {

  protected boolean isSatisfiedBy(AbstractSkill other) {
    return false;
  }

  @Override
  public boolean satisfiesReq(Skill requirement) {
    if (!(requirement instanceof AbstractSkill)) {
      return false;
    }
    AbstractSkill that = (AbstractSkill) requirement;
    return that.isSatisfiedBy(this);
  }


  public boolean equals(Object other) {
    if ((other instanceof Years)) {
      Years that = (Years)other;
      return this.sameSkill(that);
    }

    if (other instanceof Ability) {
      Ability that = (Ability)other;
      return this.sameSkill(that);
    }
    return false;
  }

  public int hashCode() {
    if ((this instanceof Years)) {
      return Objects.hashCode(this);
    }

    if ((this instanceof Ability)) {
      return Objects.hashCode(this);
    }

    return 0;
  }


  protected boolean sameSkill(AbstractSkill other) {
    return false;
  }

}
