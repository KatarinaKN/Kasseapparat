package butikken;

import java.util.ArrayList;

public class AlleVarer extends Vare {

    public AlleVarer(int id, String name, String priceDate, double price, boolean isBudgetBrand, int quantity, String unit, boolean isWeighted, boolean isBio, boolean isAvailable) {
        super(id, name, priceDate, price, isBudgetBrand, quantity, unit, isWeighted, isBio, isAvailable);
    }

    ArrayList<Vare> alleVarer = new ArrayList<>();
}
