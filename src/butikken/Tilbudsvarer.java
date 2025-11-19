package butikken;

import java.util.ArrayList;

public class Tilbudsvarer extends Vare {

    public Tilbudsvarer(int id, String name, String priceDate, double price, boolean isBudgetBrand, int quantity, String unit, boolean isWeighted, boolean isBio, boolean isAvailable) {
        super(id, name, priceDate, price, isBudgetBrand, quantity, unit, isWeighted, isBio, isAvailable);
    }

    ArrayList<Vare> tilbudsvarer = new ArrayList<>();

    //Tilføjer en vare til tilbudsvarer (medmindre den allerede er der).
    public boolean addToTilbudsvarer(Vare vare){
        if (!tilbudsvarer.contains(vare)){
            tilbudsvarer.add(vare);
            return true;
        } else {
            return false;
        }
    }

    //Fjerner en vare fra tilbudsvarer.
    public void removeFromTilbudsvarer(Vare vare){
        tilbudsvarer.remove(vare);
    }

    //Tømmer listen.
    public void clearTilbudsvarer(){
        tilbudsvarer.clear();
    }

}
