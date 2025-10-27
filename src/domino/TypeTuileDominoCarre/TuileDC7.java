package domino.TypeTuileDominoCarre;

import domino.SideDominoCarre;
import domino.TuileDominoCarre;

public class TuileDC7 extends TuileDominoCarre {

    public TuileDC7() {
        super();
        int[] up = { 2, 4, 8 };
        int[] left = { 3, 3, 3 };
        int[] right = { 0, 0, 1 };
        int[] down = { 2, 9, 0 };
        SideDominoCarre[] t = { new SideDominoCarre(up), new SideDominoCarre(right), new SideDominoCarre(down),
                new SideDominoCarre(left) };
        side = t;
        this.nom = "Carte7";

    }

}
