package cs3500.lab2.offers;

import java.util.List;


import cs3500.lab2.skills.Skill;

/**
 * Represents a Volunteer.
 */
public class Volunteer extends AbstractOffer {

  /**
   * Creates a volunteer object.
   * @param description description of offer
   * @param reqs requirements of offer
   */
  public Volunteer(String description, List<Skill> reqs) {
    super(reqs, description);
  }

  @Override
  public int calculateSalary() {
    return 0;
  }
}
