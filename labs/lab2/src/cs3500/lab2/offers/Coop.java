package cs3500.lab2.offers;

import java.util.List;

import cs3500.lab2.skills.Skill;

/**
 * Represents a Coop class.
 */
public class Coop extends AbstractOffer {

  private final int hourlyRate;
  private final int maxHours;

  /**
   * Creates a Coop object with the given description, hourly rate, hours,
   * and list of skill requirements.
   *
   * @param description the job description.
   * @param rate the hourly rate of pay. Must be non-negative.
   * @param hours the maximum number of hours allowed for the job.
   * @param reqs the list of required skills for this Co-op position.
   * @throws IllegalArgumentException if rate or hour is negative.
   * @throws NullPointerException if the description or reqs is null.
   */
  public Coop(String description, int rate, int hours, List<Skill> reqs) {
    super(reqs, description);
    if (rate < 0) {
      throw new IllegalArgumentException("Hourly rate cannot be negative.");
    }
    if (hours < 0) {
      throw new IllegalArgumentException("Max hours cannot be negative");
    }
    this.hourlyRate = rate;
    this.maxHours = hours;
  }

  @Override
  public int calculateSalary() {
    return this.hourlyRate * this.maxHours * 52;
  }

}
