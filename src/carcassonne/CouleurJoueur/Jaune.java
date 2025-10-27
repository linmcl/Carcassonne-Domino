package carcassonne.CouleurJoueur;

import javax.swing.ImageIcon;

import carcassonne.Couleur;

public class Jaune extends Couleur{
    public Jaune(){
        this.couleur = "Jaune";
        this.icon_Meeples = new ImageIcon("src/Images/Meeples/meeplesJaune.png");
    }
}
