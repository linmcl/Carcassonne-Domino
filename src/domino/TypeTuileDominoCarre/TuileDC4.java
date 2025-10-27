package domino.TypeTuileDominoCarre;

import domino.SideDominoCarre;
import domino.TuileDominoCarre;

public class TuileDC4 extends TuileDominoCarre {

    public TuileDC4() {
        super();
        int[] up = { 1, 2, 3 };
        int[] left = { 3, 3, 3 };
        int[] right = { 1, 1, 1 };
        int[] down = { 0, 0, 3 };
        SideDominoCarre[] t = { new SideDominoCarre(up), new SideDominoCarre(right), new SideDominoCarre(down),
                new SideDominoCarre(left) };
        side = t;
        this.nom = "Carte4";

    }

}