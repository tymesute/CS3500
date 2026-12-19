import org.junit.Test;

import betterpizza.VeggiePizza;
import pizza.Crust;
import pizza.Size;
import pizza.ToppingName;
import pizza.ToppingPortion;

import betterpizza.ObservablePizza;
import betterpizza.AlaCartePizza;
import betterpizza.CheesePizza;

import static org.junit.Assert.assertEquals;

/**
 * Better pizza test class.
 */
public class BetterPizzaTest {

  @Test
  public void testAlaCarteBuilder() {
    ObservablePizza alacarte = new AlaCartePizza.AlaCartePizzaBuilder()
            .crust(Crust.Classic)
            .size(Size.Medium)
            .addTopping(ToppingName.Cheese, ToppingPortion.Full)
            .addTopping(ToppingName.Sauce,ToppingPortion.Full)
            .addTopping(ToppingName.GreenPepper,ToppingPortion.Full)
            .addTopping(ToppingName.Onion,ToppingPortion.Full)
            .addTopping(ToppingName.Jalapeno,ToppingPortion.LeftHalf)
            .build();
    assertEquals(9,alacarte.cost(),0.01);

  }

  @Test
  public void testCheeseBuilder() {
    ObservablePizza cheese = new CheesePizza.CheesePizzaBuilder()
            .crust(Crust.Thin)
            .size(Size.Large)
            .build();

    assertEquals(9,cheese.cost(),0.01);

  }

  @Test
  public void testVeggieBuilder() {
    ObservablePizza veggie = new VeggiePizza.VeggiePizzaBuilder()
            .crust(Crust.Stuffed)
            .size(Size.Medium)
            .build();

    assertEquals(9,veggie.cost(),0.01);

  }

  @Test
  public void testVeggieBuilder2() {
    ObservablePizza veggie = new VeggiePizza.VeggiePizzaBuilder()
            .crust(Crust.Thin)
            .size(Size.Large)
            .build();
    assertEquals(9,veggie.cost(),0.01);
  }
}
