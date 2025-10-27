package carcassonne.CouleurJoueur;

import javax.swing.ImageIcon;

import carcassonne.Couleur;

public class Rouge extends Couleur{
    public Rouge() {
        this.couleur = "Rouge";
        this.icon_Meeples = new ImageIcon("src/Images/Meeples/meeplesRouge.png");
    }
}
