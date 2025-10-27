package domino.TypeTuileDominoCarre;

import domino.SideDominoCarre;
import domino.TuileDominoCarre;

public class TuileDC5 extends TuileDominoCarre {

    public TuileDC5() {
        super();
        int[] up = { 2, 4, 8 };
        int[] left = { 0, 0, 0 };
        int[] right = { 6, 7, 1 };
        int[] down = { 2, 4, 8 };
        SideDominoCarre[] t = { new SideDominoCarre(up), new SideDominoCarre(right), new SideDominoCarre(down),
                new SideDominoCarre(left)};
        side = t;
        this.nom = "Carte5";

    }

}