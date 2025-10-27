package domino.TypeTuileDominoCarre;

import domino.SideDominoCarre;
import domino.TuileDominoCarre;

public class TuileDC9 extends TuileDominoCarre {

    public TuileDC9() {
        super();
        int[] up = { 7, 7, 7 };
        int[] left = { 1, 1, 1 };
        int[] right = { 8, 2, 1 };
        int[] down = { 1, 2, 3 };
        SideDominoCarre[] t = { new SideDominoCarre(up), new SideDominoCarre(right), new SideDominoCarre(down),
                new SideDominoCarre(left) };
        side = t;
        this.nom = "Carte9";

    }

}