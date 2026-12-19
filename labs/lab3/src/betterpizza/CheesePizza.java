package betterpizza;

import java.util.HashMap;

import pizza.Crust;
import pizza.Size;
import pizza.ToppingName;
import pizza.ToppingPortion;

/**
 * Represents a Cheese Pizza class.
 */
public class CheesePizza extends AlaCartePizza {

  /**
   * Constructor which instantitates a chees pizza object.
   * @param size size of pizza.
   * @param crust crust size on pizza.
   * @param toppings toppings on pizza.
   */
  protected CheesePizza(Size size, Crust crust, HashMap<ToppingName, ToppingPortion> toppings) {
    super(size, crust, toppings);
  }

  /**
   * Builder class for cheese pizza.
   */
  public static class CheesePizzaBuilder extends AlaCartePizzaBuilder {
    private Crust crust;
    private Size size;
    private HashMap<ToppingName, ToppingPortion> toppings;


    /**
     * build function for cheese pizza which calls the cheese pizza constructor.
     * @return CheesePizza
     */
    public CheesePizza build() {
      if (this.size == null) {
        throw new IllegalStateException();
      }

      return new CheesePizza(this.size, this.crust, this.toppings);
    }

  }


}
