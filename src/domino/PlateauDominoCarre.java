package domino;

import java.util.HashMap;
import java.util.Map;
import javax.swing.*;
import java.awt.*;
import model.Case;
import model.Coordonnee;
import model.Plateau;

public class PlateauDominoCarre extends Plateau {

    public PlateauDominoCarre(TuileDominoCarre tuile) {
        plat = new HashMap<Coordonnee, Case>();
        this.ajouterTuile(new Coordonnee(0, 0), tuile);

    }

    public void affichageTerminal() {
        int width = Math.abs(this.getMinKeyX()) + Math.abs(this.getMaxKeyX()) + 1;
       // int heigth = Math.abs(this.getMinKeyY()) + Math.abs(this.getMaxKeyY()) + 1;
       
        int longeur = width * 10;
        for (int i = 0; i < longeur; i++) {
            System.out.print("-");
        }
        System.out.println();

        // pour chaque ligne
        for (int y = getMaxKeyY(); y >= getMinKeyY(); y--) {
            // System.out.print(" ? ");
            for (int k = 0; k <= 4; k++) {
                if (k == 0 || k == 3) {
                    System.out.print("   ");
                }
                for (int x = getMinKeyX(); x <= getMaxKeyX(); x++) {
                    Case tmp = plat.get(new Coordonnee(x, y));
                    // System.out.print(tmp);
                    if (k == 1) {
                        if (tmp != null && tmp.tuile != null) {
                            tmp.tuile.getSide()[3].affichageTerminal();
                        } else {
                            System.out.print("   ");
                        }
                        k += 1;
                        System.out.print("   ");
                        if (tmp != null && tmp.tuile != null) {
                            tmp.tuile.getSide()[1].affichageTerminal();
                        } else {
                            System.out.print("   ");
                        }
                        System.out.print("|");
                        if (x < getMaxKeyX()) {
                            k -= 1;
                        }
                    } else if (k == 4) {
                        if (tmp != null) {
                            String m = x + " " + y;
                            System.out.print("  (" + m + ")");
                            for (int p = 0; p <= 9 - m.length() - 5; p++) {
                                System.out.print(" ");
                            }
                            System.out.print("|");
                        } else {
                            System.out.print("          ");// x10
                        }
                    } else if (k == 0 || k == 3) {
                        if (x != getMinKeyX()) {
                            System.out.print("   ");
                        }
                        if (tmp != null && tmp.tuile != null) {

                            tmp.tuile.getSide()[(k == 0) ? 0 : 2].affichageTerminal();
                        } else {
                            System.out.print("   ");
                        }
                        System.out.print("    ");
                    }
                }
                System.out.println();
            }
            for (int p = 0; p < longeur; p++) {
                System.out.print("-");
            }
            System.out.println();
        }
    }
    
    public void affichagePlateauModel(JPanel res, TuileDominoCarre tuile, JFrame frame) {
        Map<Coordonnee, JButton> posableButton = new HashMap<Coordonnee, JButton>();
        res.removeAll();
        res.setLayout(new GridBagLayout());
        int i = -1;
        int j = -1;
        JPanel tmp;
        GridBagConstraints gbc = new GridBagConstraints();
        for (int y = getMaxKeyY(); y >= getMinKeyY(); y--) {
            i = 0;
            j++;
            for (int x = getMinKeyX(); x <= getMaxKeyX(); x++) {
                i++;
                if (this.plat.get(new Coordonnee(x, y)) != null) {
                    gbc.gridx = i;
                    gbc.gridy = j;
                    gbc.insets = new Insets(2, 2, 2, 2);
                    if (this.plat.get(new Coordonnee(x, y)).tuile != null) {

                        tmp = new JPanel();
                        tmp.setPreferredSize(new Dimension(80, 80));

                        tmp.setBackground(Color.gray);
                        tmp = ((TuileDominoCarre) this.plat.get(new Coordonnee(x, y)).tuile).affichageModel(tmp,Color.white);
                        res.add(tmp, gbc);
                    } else {
                        posableButton.put(new Coordonnee(x, y), new JButton(new Coordonnee(x, y).toString()));
                        JButton bt = posableButton.get(new Coordonnee(x, y));
                        bt.setPreferredSize(new Dimension(80, 80));
                        res.add(bt, gbc);
                    }
                }
            }
        }
        for (Coordonnee coord : posableButton.keySet()) {
            JButton bt = posableButton.get(coord);
            bt.addActionListener(event -> {
                System.out.println(coord.toString());
                if (this.ajouterTuile(coord, tuile)) {
                    this.affichagePlateauModel(res, tuile, frame);
                    System.out.println();
                    frame.revalidate();
                    frame.repaint();
                    this.affichageTerminal();
                }
                tuile.affichageTerminal();
            });
        }
    }

    public int countPoint(Coordonnee coord, TuileDominoCarre tuileEnjeu) {
        int res = 0;
        Case haut = plat.get(new Coordonnee(coord.px, coord.py + 1));
        Case bas = plat.get(new Coordonnee(coord.px, coord.py - 1));
        Case gauche = plat.get(new Coordonnee(coord.px - 1, coord.py));
        Case droite = plat.get(new Coordonnee(coord.px + 1, coord.py));
        if (haut != null && haut.tuile != null) {
            res += ((TuileDominoCarre) haut.tuile).getSide()[2].getPoint();
        }
        if (bas != null && bas.tuile != null) {
            res += ((TuileDominoCarre) bas.tuile).getSide()[0].getPoint();
        }
        if (gauche != null && gauche.tuile != null) {
            res += ((TuileDominoCarre) gauche.tuile).getSide()[1].getPoint();
        }
        if (droite != null && droite.tuile != null) {
            res += ((TuileDominoCarre) droite.tuile).getSide()[3].getPoint();
        }
        return res;

    }
}
