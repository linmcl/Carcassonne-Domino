package domino.TypeTuileDominoCarre;

import domino.SideDominoCarre;
import domino.TuileDominoCarre;

public class TuileDC2 extends TuileDominoCarre {

    public TuileDC2() {
        super();
        int[] up = { 2, 2, 2 };
        int[] left = { 3, 3, 3 };
        int[] right = { 6, 6, 6 };
        int[] down = { 7, 7, 7 };
        SideDominoCarre[] t = { new SideDominoCarre(up), new SideDominoCarre(right), new SideDominoCarre(down),
                new SideDominoCarre(left) };
        side = t;
        this.nom = "Carte2";

    }

}