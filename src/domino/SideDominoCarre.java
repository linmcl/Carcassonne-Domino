package domino;

import java.util.Random;
import model.Side;

public class SideDominoCarre extends Side {
    // valeur correspond au tableau de 3 int de nombre aleatoire
    private int[] valeur;

    public SideDominoCarre() {
        valeur = new int[3];
        Random r = new Random();
        for (int i = 0; i < 3; i++) {
            valeur[i] = r.nextInt(9);
        }
    }

    public SideDominoCarre(int[] t) {
        valeur = t;

    }

    @Override
    public String toString() {
        String res = "";
        for (int i = 0; i < valeur.length; i++) {
            res += valeur[i] + " ";
        }
        return res;
    }

    public int[] getSideValue() {
        return this.valeur;
    }

    @Override
    public boolean isEquals(Side s) {
        if (s == null) {
            return false;
        }
        if (s instanceof SideDominoCarre) {
            SideDominoCarre t = (SideDominoCarre) s;

            for (int i = 0; i < 3; i++) {
                if (t.getSideValue()[i] != valeur[i]) {
                    return false;
                }
            }
        }
        return true;
    }

    /** @return La somme des 3 valeurs du side */
    public int getPoint() {
        int res = 0;
        if (valeur != null) {
            for (int i : valeur) {
                res += i;
            }
        }
        return res;
    }

    public int compareTo(Side o) {
        if (o instanceof SideDominoCarre) {
            SideDominoCarre o2 = (SideDominoCarre) o;
            for (int i = 0; i < 3; i++) {
                if (o2.getSideValue()[i] != valeur[i]) {
                    return 0;
                }
            }
            return 1;
        }
        return 0;
    }

    @Override
    public void affichageTerminal() {
        for (int i : valeur) {
            System.out.print(i);
        }
    }

    @Override
    public SideDominoCarre clone() {
        SideDominoCarre res = new SideDominoCarre();
        for (int i = 0; i < this.getSideValue().length; i++) {
            res.valeur[i] = this.getSideValue()[i];
        }
        return res;
    }
}
