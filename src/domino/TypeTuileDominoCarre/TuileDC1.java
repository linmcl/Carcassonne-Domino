package domino.TypeTuileDominoCarre;

import domino.SideDominoCarre;
import domino.TuileDominoCarre;

public class TuileDC1 extends TuileDominoCarre{

    public TuileDC1() {
        super();
        int[] up = { 1, 2, 3 };
        int[] left = { 4, 5, 6 };
        int[] right = { 7, 8, 9 };
        int[] down = { 6, 7, 5 };
        SideDominoCarre[] t = { new SideDominoCarre(up), new SideDominoCarre(right), new SideDominoCarre(down),
                new SideDominoCarre(left) };
        side = t;
        this.nom="Carte1";

    }
    
}
