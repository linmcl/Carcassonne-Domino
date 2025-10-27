package carcassonne;

import carcassonne.MVC.JeuCarcassonneModel;
import error.InvalidPosition;
import model.ActionJoueur;
import model.Coordonnee;

public class AICarcassonne extends JoueurCarcassonne{
    Couleur couleur;

    public AICarcassonne(String nom, Couleur couleur){
        super(nom,couleur);
    }



    /**@param model  model de jeu Carcasonne pour gui 
     * @return true if a poser une tuile ; false si il la defausse 
     * @info  cherche la premiere position possible pour la tuile actuel du model puis la pose si possible sinon la defausse
     */
    public boolean jouerUnTour(JeuCarcassonneModel model) {
        Coordonnee coord = searchPosableCase(model.getTuileEnJeu(), model.getPlateau());
        if (coord == null) {
            model.getView().previousAct.refreshPreviousAction(this, ActionJoueur.Defausser, coord);
            return false;
        } else {
            if (!model.getPlateau().ajouterTuile(coord, model.getTuileEnJeu())) {
                //en theorie n'arrive jamais ici mais bon
                throw new InvalidPosition();
            }
        }
        model.getView().previousAct.refreshPreviousAction(this, ActionJoueur.Placer, coord);
        return true;
    }
    /**@return Coordonnee d'une case ou actual peut etre poser  sinon return null si aucune coordonée n'est trouver  */
    public Coordonnee searchPosableCase(TuileCarcassonne actual, PlateauCarcassonne plateau) {
        for (Coordonnee c : plateau.plat.keySet()) {
            for (int i = 0; i < 4; i++) {
                if (plateau.isPosableTuile(c, actual)) {
                    return c;
                }
                actual.tournerD();
            }
        }
        return null;
    }



    
}
