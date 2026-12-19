package cs3500.lab2.offers;

import java.util.List;


import cs3500.lab2.skills.Skill;

/**
 * Represents a Full Time Job.
 */
public class FullTimeJob extends AbstractOffer {

  private final int yearlySalary;

  /**
   * Creates a new FullTimeJob offer object.
   * @param description the job description.
   * @param yearlySalary the yearly salary for the full-time job.
   * @param reqs the list of required skills for this full-time position.
   * @throws IllegalArgumentException when yearly salary is negative.
   * @throws NullPointerException when description or reqs is null.
   */
  public FullTimeJob(String description, int yearlySalary, List<Skill> reqs) {
    super(reqs, description);
    if (yearlySalary < 0) {
      throw new IllegalArgumentException("Salary cannot be negative");
    }
    this.yearlySalary = yearlySalary;
  }

  @Override
  public int calculateSalary() {
    return this.yearlySalary;
  }

}
