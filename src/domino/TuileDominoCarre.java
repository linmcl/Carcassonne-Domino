package domino;

import javax.swing.*;


import java.awt.*;

import model.Side;
import model.Tuile;

public class TuileDominoCarre extends Tuile {

    protected TuileDominoCarre() {
        side = new SideDominoCarre[4];
        for (int i = 0; i < side.length; i++) {
            side[i] = new SideDominoCarre();
        }

    }

    public TuileDominoCarre(SideDominoCarre[] t) {
        side = t;
    }

    public void setSide(SideDominoCarre[] side) {
        this.side = side;
    }

    public SideDominoCarre[] getSide() {
        if (this.side instanceof SideDominoCarre[]) {
            return (SideDominoCarre[]) this.side;
        }
        return null;
    }
    @Override
    /** @return affiche sur le terminal la representation de la tuile */
    public void affichageTerminal() {
        System.out.print("   ");
        int k;
        for (int i = 0; i < side.length; i++) {
            if (i == 3) {
                System.out.print("   ");
            }
            switch (i) {
                case 0:
                    k = 0;
                    break;
                case 1:
                    k = 3;
                    break;
                case 2:
                    k = 1;
                    break;
                default:
                    k = 2;
                    break;
            }
            side[k].affichageTerminal();
            if (i != 1) {
                System.out.println();
            }
            if (i == 1) {
                System.out.print("   ");
            }
        }
    }

    @Override
    public JPanel affichageModel(JPanel res,Color c ) {
        res.removeAll();
        res.setLayout(new BorderLayout());
        int[] top = this.getSide()[0].getSideValue();
        int[] right = this.getSide()[1].getSideValue();
        int[] bot = this.getSide()[2].getSideValue();
        int[] left = this.getSide()[3].getSideValue();
        JLabel l1 = new JLabel(intTabToString(top), JLabel.CENTER);
        l1.setForeground(c);
        JLabel l2 = new JLabel(intTabToString(right), JLabel.CENTER);
        l2.setForeground(c);
        JLabel l3 = new JLabel(intTabToString(bot), JLabel.CENTER);
        l3.setForeground(c);
        JLabel l4 = new JLabel(intTabToString(left), JLabel.CENTER);
        l4.setForeground(c);

        res.add(l1, BorderLayout.NORTH);
        res.add(l2, BorderLayout.EAST);
        res.add(l3, BorderLayout.SOUTH);
        res.add(l4, BorderLayout.WEST);
        return res;

    }

    private static String intTabToString(int[] t) {
        String s = "";
        for (int i = 0; i < t.length; i++) {
            s += String.valueOf(t[i]);
        }
        return s;
    }

    @Override
    public TuileDominoCarre clone() {
        TuileDominoCarre res = new TuileDominoCarre();
        for (int i = 0; i < this.side.length; i++) {
            res.side[i] = (Side) this.side[i].clone();
        }
        return res;
    }
}
