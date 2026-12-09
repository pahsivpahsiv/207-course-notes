import java.util.Locale;

/**
 * Exercise (Chapter 13: Refactoring Techniques) — cleaning up a long method.
 *
 * <p>This exercise works differently from most of the others: <strong>the code
 * below is already correct and {@code OrderSummaryTest} already passes.</strong>
 * Your job is not to make a red test go green — it is to improve the
 * <em>structure</em> of {@link #summarize(String, String[], double[])} without
 * changing what it does. When you are finished, every test in
 * {@code OrderSummaryTest} must <strong>still pass</strong>. That is the whole
 * point of refactoring: behaviour is preserved, design improves.
 *
 * <p>Refactorings applied:
 *
 * <ul>
 *   <li><em>Extract Method</em> (13.2) — the report-building block at the end is
 *       a separate job and belongs in its own method; so is the per-item line
 *       formatting.
 *   <li><em>Split Loop</em> (13.5) — one loop currently does two unrelated jobs
 *       (totalling prices and counting premium items). Split it into two loops,
 *       each doing one thing, then consider extracting each into its own method.
 *   <li><em>Slide Statements</em> (13.6) — several accumulator variables are
 *       declared far above the code that uses them. Slide each declaration down
 *       next to its first use so related code sits together.
 *   <li><em>Replace magic numbers with named constants</em> — {@code 0.13},
 *       {@code 200.0}, {@code 0.10} and {@code 100.0} appear as bare literals.
 *       Give each one a {@code private static final} constant with a name that
 *       explains it.
 * </ul>
 *
 * <p>You do not have to do this by hand: IntelliJ's automated Extract Method
 * (Ctrl+Alt+M on Windows/Linux, ⌥⌘M on macOS) will do most of the work — select
 * the statements, invoke it, and name the new method. "Introduce Constant"
 * (Ctrl+Alt+C / ⌥⌘C) handles the magic numbers.
 *
 * <p>Work in small steps and <strong>re-run the tests after every step</strong>.
 * If a step turns the tests red, undo it and try a smaller one. Edit only this
 * file — {@code OrderSummaryTest} is off limits.
 *
 * <p>Relevant reading: 13.2 Extract Method, 13.5 Split Loop, 13.6 Slide
 * Statements.
 */
public class OrderSummary {

  /** An item at or above this price counts as "premium". */
  private static final double PREMIUM_ITEM_THRESHOLD = 100.0;

  /** A subtotal above this amount earns a discount. */
  private static final double DISCOUNT_THRESHOLD = 200.0;

  /** The fraction taken off a subtotal that crosses the discount threshold. */
  private static final double DISCOUNT_RATE = 0.10;

  /** The tax rate charged on the amount remaining after any discount. */
  private static final double TAX_RATE = 0.13;

  /**
   * Builds a human-readable, multi-line summary of an order.
   *
   * <p>An order gets a 10% discount when its subtotal is more than $200, and tax
   * is then charged on the discounted amount. An item costing $100 or more counts
   * as a "premium" item.
   *
   * @param customer the customer's name
   * @param itemNames the name of each item, in order
   * @param itemPrices the price of each item, in the same order as {@code itemNames}
   * @return the formatted summary, with lines separated by {@code \n}
   */
  public static String summarize(String customer, String[] itemNames, double[] itemPrices) {
    double subtotal = calculateSubtotal(itemPrices);
    int premiumCount = countPremiumItems(itemPrices);
    double discount = calculateDiscount(subtotal);
    double taxable = subtotal - discount;
    double tax = taxable * TAX_RATE;
    double total = taxable + tax;

    return formatReport(customer, itemNames, itemPrices, premiumCount, subtotal, discount, tax,
        total);
  }

  /**
   * Adds up the prices of all the items.
   *
   * @param itemPrices the price of each item
   * @return the sum of the prices
   */
  private static double calculateSubtotal(double[] itemPrices) {
    double subtotal = 0.0;
    for (double price : itemPrices) {
      subtotal += price;
    }
    return subtotal;
  }

  /**
   * Counts the items priced at or above the premium threshold.
   *
   * @param itemPrices the price of each item
   * @return the number of premium items
   */
  private static int countPremiumItems(double[] itemPrices) {
    int premiumCount = 0;
    for (double price : itemPrices) {
      if (price >= PREMIUM_ITEM_THRESHOLD) {
        premiumCount++;
      }
    }
    return premiumCount;
  }

  /**
   * Returns the discount earned by a subtotal.
   *
   * @param subtotal the sum of the item prices
   * @return the discount amount (zero if the threshold is not crossed)
   */
  private static double calculateDiscount(double subtotal) {
    if (subtotal > DISCOUNT_THRESHOLD) {
      return subtotal * DISCOUNT_RATE;
    }
    return 0.0;
  }

  /**
   * Formats the complete order report.
   *
   * @param customer the customer's name
   * @param itemNames the name of each item
   * @param itemPrices the price of each item
   * @param premiumCount the number of premium items
   * @param subtotal the sum of the item prices
   * @param discount the discount amount
   * @param tax the tax amount
   * @param total the final total
   * @return the formatted report
   */
  private static String formatReport(String customer, String[] itemNames, double[] itemPrices,
      int premiumCount, double subtotal, double discount, double tax, double total) {
    StringBuilder report = new StringBuilder();
    report.append("Order summary for ").append(customer).append("\n");
    report.append("----------------------\n");
    for (int i = 0; i < itemNames.length; i++) {
      report.append(formatItemLine(itemNames[i], itemPrices[i]));
    }
    report.append(String.format(Locale.US, "Items: %d\n", itemNames.length));
    report.append(String.format(Locale.US, "Premium items: %d\n", premiumCount));
    report.append(String.format(Locale.US, "Subtotal: $%.2f\n", subtotal));
    report.append(String.format(Locale.US, "Discount: $%.2f\n", discount));
    report.append(String.format(Locale.US, "Tax: $%.2f\n", tax));
    report.append(String.format(Locale.US, "Total: $%.2f", total));
    return report.toString();
  }

  /**
   * Formats one item line in the report.
   *
   * @param name the item's name
   * @param price the item's price
   * @return the formatted line, ending in {@code \n}
   */
  private static String formatItemLine(String name, double price) {
    return String.format(Locale.US, "%s: $%.2f\n", name, price);
  }
}
