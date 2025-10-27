package domino.MVC;

import java.util.LinkedList;

import domino.AIDomino;
import domino.AIDominolvl2;
import domino.DeckDominoCarre;
import domino.JoueurDomino;
import domino.PlateauDominoCarre;
import domino.TuileDominoCarre;
import error.InvalidPosition;
import error.NoPlayerInGame;
import model.ActionJoueur;
import model.Coordonnee;
import model.Joueur;
import model.TabSetupJoueurs;
import utilitaire.Shufflable;

public class JeuDominoModel {

    private DeckDominoCarre deck;
    protected PlateauDominoCarre plateau;
    protected TabSetupJoueurs joueurSetuptab;
    protected LinkedList<Joueur> joueurs;
    protected JeuDominoView view;
    protected DominoControler controler;
    protected TuileDominoCarre tuileEnjeu;
    protected Coordonnee coord;
    protected Joueur actualJoueur;
    private int tempo;

    public JeuDominoModel() {
        deck = new DeckDominoCarre();
        for (int i = 0; i < 10; i++) {
            Shufflable.shuffle(deck);
        }
        plateau = new PlateauDominoCarre(deck.piocherUneTuile());
        tuileEnjeu = deck.piocherUneTuile();
        this.joueurs = new LinkedList<Joueur>();
        this.joueurSetuptab = new TabSetupJoueurs();
        tempo=2000;
    }

    public void setAPlayer(int pos, boolean bot, int botlvl, boolean remove) {
        if (remove == true) {
            joueurSetuptab.getTab()[pos] = null;
        } else if (bot) {

            joueurSetuptab.getTab()[pos] = (botlvl == 1) ? new AIDomino("AI " + (pos + 1))
                    : new AIDominolvl2("AI+ " + (pos + 1));
        } else {
            joueurSetuptab.getTab()[pos] = new JoueurDomino("PLAYER " + (pos + 1));
        }
    }

    public void setActualJoueur(Joueur actualJoueur) {
        this.actualJoueur = actualJoueur;
    }

    public TabSetupJoueurs getJoueurSetuptab() {
        return joueurSetuptab;
    }

    public void setJoueurs(LinkedList<Joueur> joueurs) {
        this.joueurs = joueurs;
    }

    public LinkedList<Joueur> getJoueurs() {
        return joueurs;
    }

    public void setView(JeuDominoView view) {
        this.view = view;
    }

    public void setControler(DominoControler controler) {
        this.controler = controler;
    }

    public TuileDominoCarre getTuileEnjeu() {
        return tuileEnjeu;
    }

    public JeuDominoView getView() {
        return view;
    }

    public PlateauDominoCarre getPlateau() {
        return plateau;
    }

    public int getTempo() {
        return tempo;
    }
    public void setTempo(int tempo) {
        this.tempo = tempo;
    }

    private GameThread trh = new GameThread();

    public GameThread getTrh() {
        return trh;
    }


    public void jouer() {
        trh.start();
    }

    class GameThread extends Thread {
       private boolean running = true;

        @Override
        public void run() {
            while (!deck.isEmpty() && tuileEnjeu != null && !allGaveUp()) {
                if (!running) {
                    break;
                }
                if (actualJoueur.getGaveUp()) {
                    actualJoueur = getNextJoueur();
                }
                view.refreshAll();
                if (actualJoueur instanceof AIDomino) {
                    try {
                        Thread.sleep(tempo);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    ((AIDomino) actualJoueur).jouerUnTour(JeuDominoModel.this);
                    tuileEnjeu = deck.piocherUneTuile();
                    actualJoueur.setAction(null);
                    actualJoueur = getNextJoueur();
                } else {
                    while (actualJoueur.getAction() == null) {
                        System.out.print("");
                    }
                    makeAction(actualJoueur);
                }
            }
            if (running) {
                view.setFinDePartie(finDePartie());
                running = false;
            }
        }

        public void terminate() {
            running = false;
        }

    };

    private void makeAction(Joueur j) {
        if (j.getAction() == null) {
            return;
        }
        switch (j.getAction()) {
            case Tourner:
                tuileEnjeu.tournerD();
                view.refreshAll();
                break;
            case Placer:
                try {
                    int pts = plateau.countPoint(coord, tuileEnjeu);
                    if (!plateau.ajouterTuile(coord, tuileEnjeu)) {
                        throw new InvalidPosition();
                    }
                    j.setScore(j.getScore() + pts);
                    view.previousAct.refreshPreviousAction(actualJoueur, ActionJoueur.Placer, coord);
                    actualJoueur = getNextJoueur();
                    tuileEnjeu = deck.piocherUneTuile();
                } catch (InvalidPosition e) {
                    System.out.println("Impossible de posé une tuile en (" + coord.px + "," + coord.py + ").");
                }
                break;
            case Defausser:
                view.previousAct.refreshPreviousAction(actualJoueur, ActionJoueur.Defausser, coord);
                tuileEnjeu = deck.piocherUneTuile();
                actualJoueur = getNextJoueur();

                break;
            case GiveUp:
                view.previousAct.refreshPreviousAction(actualJoueur, ActionJoueur.GiveUp, coord);
                actualJoueur.setGaveUp(true);
                actualJoueur = getNextJoueur();
                break;
            default:
                break;
        }
        j.setAction(null);
    }

    public String finDePartie() {
        try {
            if (joueurs.isEmpty()) {
                throw new NoPlayerInGame();
            }
            Joueur gagnant = joueurs.getFirst();
            for (Joueur j : joueurs) {
                if (gagnant.getScore() < j.getScore()) {
                    gagnant = j;
                }
            }
            String res = "";
            res += "Le vainqueur est " + gagnant.getNom() + " avec un incroyable score de " + gagnant.getScore() + " .";
            return res;
        } catch (NoPlayerInGame e) {
            return "?????";
        }
    }

    public Joueur getNextJoueur() {
        int act = joueurs.indexOf(actualJoueur);
        if (act == joueurs.size() - 1) {
            return joueurs.getFirst();
        }
        return joueurs.get(act + 1);
    }

    public boolean allGaveUp() {
        for (Joueur j : joueurs) {
            if (j.getGaveUp() == false) {
                return false;
            }
        }
        return true;
    }
}
