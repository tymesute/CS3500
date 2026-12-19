package cs3500.lab2.offers;

import java.util.List;
import java.util.Objects;

import cs3500.lab2.skills.Skill;

abstract class AbstractOffer implements Offer {
  protected List<Skill> requirements;
  protected String jobDescription;


  /**
   * Represents an abstract for offers.
   * @param requirements   the list of skills required for this offer.
   * @param jobDescription the description of the job or offer.
   * @throws NullPointerException if the requirements or jobDesc is null.
   */
  public AbstractOffer(List<Skill> requirements, String jobDescription) {
    this.requirements = Objects.requireNonNull(requirements);
    this.jobDescription = Objects.requireNonNull(jobDescription);
  }

  /**
   * Determines if the given list of skills satisfies all the requirements
   * for this offer.
   *     @param application the list of skills submitted by an applicant.
   *     @return {@code true} if all requirements are satisfied by the application, {@code false}
   *     otherwise.
   */
  @Override
  public boolean satisfiesRequirements(List<Skill> application) {
    for (Skill req : requirements) {
      if (!application.stream().anyMatch((appSkill) -> appSkill.satisfiesReq(req))) {
        return false;
      }
    }
    return true;
  }
}
