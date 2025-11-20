package butikken;

import util.FileIO;

import java.util.ArrayList;

public class Kasseapparat {

    FileIO io = new FileIO();

    ArrayList<Vare> indkøbskurv = new ArrayList<>();

    ArrayList<Vare> alleVarer;
    ArrayList<Vare> tilbudsvarer;

    public void buildShop(){
        alleVarer = io.readData("data/varer.csv");
        tilbudsvarer = io.readData("data/tilbud.csv");
    }

    //Tjekker, om varen er på tilbud.
    public boolean isOnSale(Vare vare){
        if (tilbudsvarer.contains(vare)){
            return true;
        } else {
            return false;
        }
    }

    //Udregner samlet totalpris.
    public void totalCost(){
        for (Vare v : indkøbskurv){
            double price =
        }

    }

    //Udregner moms.
    public void tax(){

    }

    //Varerne skal sorteres. Skal det gøres her?

    //Udskriver bon.
    public void printReceipt(){

    }
}
