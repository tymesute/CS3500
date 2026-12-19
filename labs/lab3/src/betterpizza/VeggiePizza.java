package betterpizza;

import java.util.HashMap;

import pizza.Crust;
import pizza.Size;
import pizza.ToppingName;
import pizza.ToppingPortion;

/**
 * Represents a veggie pizza.
 */
public class VeggiePizza extends AlaCartePizza {

  /**
   * Constructor for Veggie pizza object.
   * @param size size of pizza.
   * @param crust curst size of pizza.
   * @param toppings toppings on pizza.
   */
  protected VeggiePizza(Size size, Crust crust, HashMap<ToppingName, ToppingPortion> toppings) {
    super(size, crust, toppings);
  }

  /**
   * Builder class for veggie pizza.
   */
  public static class VeggiePizzaBuilder extends AlaCartePizzaBuilder {
    protected Crust crust;
    protected Size size;
    protected HashMap<ToppingName, ToppingPortion> toppings;


    /**
     * build function Veggie pizza which calls the veggie pizza constructor.
     * @return VeggiePizza()
     */
    public VeggiePizza build() {
      if (this.size == null) {
        throw new IllegalStateException();
      }

      return new VeggiePizza(this.size, this.crust, this.toppings);
    }

  }


}
