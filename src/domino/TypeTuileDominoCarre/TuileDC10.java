package domino.TypeTuileDominoCarre;

import domino.SideDominoCarre;
import domino.TuileDominoCarre;

public class TuileDC10 extends TuileDominoCarre {

    public TuileDC10() {
        super();
        int[] up = { 0, 1, 2 };
        int[] left = { 2, 9, 0 };
        int[] right = { 2, 4, 8 };
        int[] down = { 6, 6, 6 };
        SideDominoCarre[] t = { new SideDominoCarre(up), new SideDominoCarre(right), new SideDominoCarre(down),
                new SideDominoCarre(left) };
        side = t;
        this.nom = "Carte10";

    }

}