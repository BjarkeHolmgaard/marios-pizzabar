import java.util.ArrayList;

public class Bestilling {
    private Kunde kunde;
    private ArrayList<Pizza> pizzaer;
    private String afhentningstid;

    public Bestilling(Kunde kunde, ArrayList<Pizza> pizzaer, String afhentningstid) {
        this.kunde = kunde;
        this.pizzaer = pizzaer;
        this.afhentningstid = afhentningstid;
    }

    public String toString() {
        return "Kunde: " + kunde + ", Pizzaer: " + pizzaer + ", Tid: " + afhentningstid;
    }
}