package carcassonne.MVC;

import java.io.Serializable;

import model.ActionJoueur;
import model.Coordonnee;

public class CarcassonneControler implements Serializable{
    private static final long serialVersionUID = 6529685098267757690L;
    JeuCarcassonneView view;
    JeuCarcassonneModel model;

    public void setView(JeuCarcassonneView view) {
        this.view = view;
    }

    public void setModel(JeuCarcassonneModel model) {
        this.model = model;
    }

    protected void tourneActualTuile() {
        model.joueurActuel.setAction(ActionJoueur.Tourner);
    }

    protected void defausser() {
        model.joueurActuel.setAction(ActionJoueur.Defausser);
    }

    protected void ajouterTuile(Coordonnee coord) {
        model.coord = coord;
        model.joueurActuel.setAction(ActionJoueur.Placer);
    }

    protected void giveUp() {
        model.joueurActuel.setAction(ActionJoueur.GiveUp);
    }

    protected void nonMeeples() {
        model.joueurActuel.setAction(ActionJoueur.NonMeeples);
    }

    public void posMeeples() {
        model.joueurActuel.setAction(ActionJoueur.BoutonMeeples);
    }

}
