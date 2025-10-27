package domino.TypeTuileDominoCarre;

import domino.SideDominoCarre;
import domino.TuileDominoCarre;

public class TuileDC3 extends TuileDominoCarre {

    public TuileDC3() {
        super();
        int[] up = { 1, 2, 3 };
        int[] left = { 4, 5, 6 };
        int[] right = { 0, 0, 1 };
        int[] down = { 2, 9, 0 };
        SideDominoCarre[] t = { new SideDominoCarre(up), new SideDominoCarre(right), new SideDominoCarre(down),
                new SideDominoCarre(left) };
        side = t;
        this.nom = "Carte3";

    }

}