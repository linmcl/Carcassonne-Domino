package domino.TypeTuileDominoCarre;

import domino.SideDominoCarre;
import domino.TuileDominoCarre;

public class TuileDC8 extends TuileDominoCarre {

    public TuileDC8() {
        super();
        int[] up = { 1, 1, 1 };
        int[] left = { 0, 0, 0 };
        int[] right = { 1, 2, 3 };
        int[] down = { 0, 0, 0 };
        SideDominoCarre[] t = { new SideDominoCarre(up), new SideDominoCarre(right), new SideDominoCarre(down),
                new SideDominoCarre(left) };
        side = t;
        this.nom = "Carte8";

    }

}
