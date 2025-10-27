package carcassonne;

import java.util.HashMap;
import java.util.Map;

import model.Coordonnee;
import model.Plateau;
import java.awt.*;
import javax.swing.*;

public class PlateauCarcassonne extends Plateau {
    public PlateauCarcassonne(TuileCarcassonne tuile) {
        plat = new HashMap<>();
        this.ajouterTuile(new Coordonnee(0, 0), tuile);
    }

    public void affichagePlateauModel(JPanel res, TuileCarcassonne tuile, JFrame frame) {
        Map<Coordonnee, JButton> posableButton = new HashMap<Coordonnee, JButton>();
        res.removeAll();
        res.setLayout(new GridBagLayout());
        int i = -1;
        int j = -1;
        JPanel tmp;
        GridBagConstraints gbc = new GridBagConstraints();
        for (int y = this.getMaxKeyY(); y >= this.getMinKeyY(); y--) {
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
                        tmp.setPreferredSize(new Dimension(100, 100));

                        tmp.setBackground(Color.gray);
                        tmp = (this.plat.get(new Coordonnee(x, y)).tuile).affichageModel(tmp,null);
                        res.add(tmp, gbc);
                    } else {
                        posableButton.put(new Coordonnee(x, y), new JButton(new Coordonnee(x, y).toString()));
                        JButton bt = posableButton.get(new Coordonnee(x, y));
                        bt.setPreferredSize(new Dimension(100, 100));
                        res.add(bt, gbc);
                    }
                }
            }
        }
        for (Coordonnee coord : posableButton.keySet()) {
            JButton bt = posableButton.get(coord);
            bt.addActionListener(event -> {
                if (this.ajouterTuile(coord, tuile)) {
                    this.affichagePlateauModel(res, tuile, frame);
                    frame.revalidate();
                    frame.repaint();
                }

            });
        }

    }
   
}
