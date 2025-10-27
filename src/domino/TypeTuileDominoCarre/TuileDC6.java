package domino.TypeTuileDominoCarre;

import domino.SideDominoCarre;
import domino.TuileDominoCarre;

public class TuileDC6 extends TuileDominoCarre {

    public TuileDC6() {
        super();
        int[] up = { 1, 1, 1 };
        int[] left = { 0, 0, 1 };
        int[] right = { 1, 1, 1 };
        int[] down = { 2, 2, 2 };
        SideDominoCarre[] t = { new SideDominoCarre(up), new SideDominoCarre(right), new SideDominoCarre(down),
                new SideDominoCarre(left) };
        side = t;
        this.nom = "Carte6";

    }

}