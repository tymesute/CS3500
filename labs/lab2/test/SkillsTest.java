import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import cs3500.lab2.skills.Ability;
import cs3500.lab2.skills.Proficiency;
import cs3500.lab2.skills.ProficientAbility;
import cs3500.lab2.skills.Skill;
import cs3500.lab2.skills.Years;


/**
 * Represent all of the tests from the Skills class.
 */
public class SkillsTest extends OffersTests {

  // Use this tagged method to setup any fixtures (e.g. any data you would
  // reuse) in common to all tests below.
  private Ability program;

  @Before
  public void init() {
    program = new Ability("program");
  }

  @Test
  public void testYearRequirements() {
    Skill experienced = new Years(4);
    Skill inexperienced = new Years(0);
    Skill exactExperience = new Years(4);
    Skill requiredExperience = new Years(3);

    Assert.assertFalse(inexperienced.satisfiesReq(requiredExperience));
    Assert.assertTrue(experienced.satisfiesReq(requiredExperience));
    Assert.assertTrue(exactExperience.satisfiesReq(requiredExperience));
  }

  @Test
  public void testAbilityRequirements() {
    Skill teach = new Ability("teach");

    Assert.assertTrue(program.satisfiesReq(program));
    Assert.assertFalse(teach.satisfiesReq(program));
    Assert.assertTrue(program.satisfiesReq(program));
  }

  @Test
  public void testDifferentSkillRequirements() {
    Skill requiredExperience = new Years(3);
    Assert.assertFalse(program.satisfiesReq(requiredExperience));
    Assert.assertFalse(requiredExperience.satisfiesReq(program));
  }

  @Test
  public void testSkillEquality() {
    Skill oodAbility = new Ability("OOD");
    Skill oneYear = new Years(1);
    Skill anotherOneYear = new Years(1);
    Skill twoYears = new Years(2);
    Skill beginner = new ProficientAbility("fundies1", Proficiency.BEGINNER);
    Skill beginner1 = new ProficientAbility("fundies1", Proficiency.BEGINNER);

    Skill intermediate = new ProficientAbility("fundies2", Proficiency.INTERMEDIATE);
    Skill expert = new ProficientAbility("OOD", Proficiency.EXPERT);


    Assert.assertTrue(program.equals(program));
    Assert.assertTrue(oneYear.equals(anotherOneYear));
    Assert.assertTrue(beginner.equals(beginner1));

    Assert.assertFalse(program.equals(oodAbility));
    Assert.assertFalse(oodAbility.equals(program));
    Assert.assertFalse(oneYear.equals(twoYears));
    Assert.assertFalse(twoYears.equals(oneYear));
    Assert.assertFalse(beginner.equals(intermediate));
    Assert.assertFalse(oodAbility.equals(expert));

    Assert.assertFalse(program.equals(oneYear));
    Assert.assertFalse(oneYear.equals(program));
    Assert.assertFalse(beginner.equals(expert));
  }
}
