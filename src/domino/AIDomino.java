package domino;

import domino.MVC.JeuDominoModel;
import error.InvalidPosition;
import model.ActionJoueur;
import model.Coordonnee;

public class AIDomino extends JoueurDomino {

    public AIDomino(String nom) {
        super(nom);
    }

    /**@param modelterminal prend un model de jeu terminal  */
    public boolean jouerunTourTerminal(JeuDominoTerminal modelterminal) {
        
        Coordonnee coord = searchPosableCase(modelterminal.tuileEnjeu, modelterminal.plateau);
        if (coord == null) {
            // on defausse la carte et on passe le tour au suivant
            return false;
        } else {
            int pts = modelterminal.plateau.countPoint(coord, modelterminal.tuileEnjeu);
            if (!modelterminal.plateau.ajouterTuile(coord, modelterminal.tuileEnjeu)) {
                throw new InvalidPosition();
            }
            this.setScore(this.getScore() + pts);
        }
        return true;
    }
    
    /**@param model  model de jeu domino pour gui 
     * @return true if a poser une tuile ; false si il la defausse 
     * @info  cherche la premiere position possible pour la tuile actuel du model puis la pose si possible sinon la defausse
     */
    public boolean jouerUnTour(JeuDominoModel model) {
        Coordonnee coord = searchPosableCase(model.getTuileEnjeu(), model.getPlateau());
        if (coord == null) {
            model.getView().previousAct.refreshPreviousAction(this, ActionJoueur.Defausser, coord);
            return false;
        } else {
            int pts = model.getPlateau().countPoint(coord, model.getTuileEnjeu());
            if (!model.getPlateau().ajouterTuile(coord, model.getTuileEnjeu())) {
                //en theorie n'arrive jamais ici mais bon
                throw new InvalidPosition();
            }
            this.setScore(this.getScore() + pts);
        }
        model.getView().previousAct.refreshPreviousAction(this, ActionJoueur.Placer, coord);
        return true;
    }
    /**@return Coordonnee d'une case ou actual peut etre poser  sinon return null si aucune coordonée n'est trouver  */
    public Coordonnee searchPosableCase(TuileDominoCarre actual, PlateauDominoCarre plateau) {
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
