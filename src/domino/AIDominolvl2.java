package domino;

import domino.MVC.JeuDominoModel;
import error.InvalidPosition;
import model.ActionJoueur;
import model.Coordonnee;

public class AIDominolvl2 extends AIDomino {

    public AIDominolvl2(String nom) {
        super(nom);

    }

    @Override
    public boolean jouerUnTour(JeuDominoModel model) {
        Paire p = searchPosableCaselvl2(model.getTuileEnjeu(), model.getPlateau());
        if (p.coord == null) {
            model.getView().previousAct.refreshPreviousAction(this, ActionJoueur.Defausser, p.coord);
            return false;
        } else {
            int pts = model.getPlateau().countPoint(p.coord, p.tuile);
            if (!model.getPlateau().ajouterTuile(p.coord, p.tuile)) {
                // en theorie n'arrive jamais ici mais bon
                throw new InvalidPosition();
            }
            this.setScore(this.getScore() + pts);
        }
        model.getView().previousAct.refreshPreviousAction(this, ActionJoueur.Placer, p.coord);
        return true;
    }


    /** @return Paire qui contient les coord et la tuile qui donneront le maximum de pts , si non trouvé return des valeurs null */
    public Paire searchPosableCaselvl2(TuileDominoCarre actual, PlateauDominoCarre plateau) {
        Paire res = new Paire(null, null);
        int ptsMax = 0;
        for (Coordonnee c : plateau.plat.keySet()) {
            for (int i = 0; i < 4; i++) {
                if (plateau.isPosableTuile(c, actual)) {
                    if (plateau.countPoint(c, actual) > ptsMax) {
                        ptsMax=plateau.countPoint(c, actual);
                        res.coord = c;
                        res.tuile = actual.clone();
                    }
                }
                actual.tournerD();
            }
        }
        return res;
    }

    public class Paire {
        Coordonnee coord;
        TuileDominoCarre tuile;

        Paire(Coordonnee c, TuileDominoCarre t) {
            this.coord = c;
            this.tuile = t;
        }
    }

}
