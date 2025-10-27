package model;

import javax.swing.JPanel;
import java.awt.*;
import java.io.Serializable;

public abstract class Tuile implements Cloneable, Serializable{
    private static final long serialVersionUID = 6529685098267757690L;
    protected Side[] side;
    // a voir si c'est utile ou pas de savoir les tuile a coté
   

    /** Tourne la tuile vers dans le sens horraire (gauche vers la droite) */
    public Tuile tournerD() {
        Side tmp = side[3];
        for (int i = 3; i != 0; i--) {
            side[i] = side[i - 1];
        }
        side[0] = tmp;
        return this;
    }

    /** Tourne la tuile vers dans le sens horraire (gauche vers la droite) */
    public Tuile tournerD(int nombreDeFois) {
        Tuile tmp=this;
        for (int i = 0; i != nombreDeFois; i++) {
            tmp = tournerD();
        }
        return tmp;
    }

    protected String nom;

    public abstract void affichageTerminal();

    public abstract Side[] getSide();

    public abstract JPanel affichageModel(JPanel j,Color c );
}
