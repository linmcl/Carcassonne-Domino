package domino.MVC;

import model.ActionJoueur;
import model.Coordonnee;

public class DominoControler {
    JeuDominoView view;
    JeuDominoModel model;

    public void setView(JeuDominoView view) {
        this.view = view;
    }

    public void setModel(JeuDominoModel model) {
        this.model = model;
    }

    protected void tourneActualTuile() {
        model.actualJoueur.setAction(ActionJoueur.Tourner);
    }

    protected void defausser() {
        model.actualJoueur.setAction(ActionJoueur.Defausser);

    }

    protected void ajouterTuile(Coordonnee coord) {
        model.coord = coord;
        model.actualJoueur.setAction(ActionJoueur.Placer);
    }

    protected void giveUp() {
        model.actualJoueur.setAction(ActionJoueur.GiveUp);
    }

}
