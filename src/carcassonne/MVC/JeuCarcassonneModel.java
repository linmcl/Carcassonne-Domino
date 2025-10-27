package carcassonne.MVC;

import java.io.File;
import java.io.Serializable;
import java.util.LinkedList;
import java.util.Random;

import javax.imageio.ImageIO;

import carcassonne.AICarcassonne;
import carcassonne.Couleur;
import carcassonne.DeckCarcassonne;
import carcassonne.JoueurCarcassonne;
import carcassonne.PlateauCarcassonne;
import carcassonne.TuileCarcassonne;
import error.InvalidPosition;
import error.NoPlayerInGame;
import model.ActionJoueur;
import model.Case;
import model.Coordonnee;
import model.Joueur;
import model.TabSetupJoueurs;
import utilitaire.Shufflable;

public class JeuCarcassonneModel implements Serializable {

    private static final long serialVersionUID = 6529685098267757690L;
    protected DeckCarcassonne deck;
    protected Joueur joueurActuel;
    protected Coordonnee coord;
    protected TuileCarcassonne tuileEnJeu;
    protected LinkedList<Joueur> joueurs;
    protected PlateauCarcassonne plateau;
    protected TabSetupJoueurs joueursSetupTab;
    protected JeuCarcassonneView view;
    protected CarcassonneControler controler;
    private int tempo;

    public JeuCarcassonneModel() {
        this.deck = new DeckCarcassonne(controler);
        for (int i = 0; i < 10; i++) {
            Shufflable.shuffle(deck);
        }
        this.plateau = new PlateauCarcassonne(deck.piocheTuile());
        this.tuileEnJeu = deck.piocheTuile();
        this.tuileEnJeu.setPanBoutonVisible(false);
        this.joueurs = new LinkedList<Joueur>();
        this.joueursSetupTab = new TabSetupJoueurs();
        tempo = 2000;

    }

    public void setView(JeuCarcassonneView view) {
        this.view = view;
    }

    public DeckCarcassonne getDeck() {
        return deck;
    }

    public JeuCarcassonneView getView() {
        return view;
    }

    public void setControler(CarcassonneControler controler) {
        this.controler = controler;
    }

    public void setJoueurActuel(Joueur joueurActuel) {
        this.joueurActuel = joueurActuel;
    }

    public void setJoueurs(LinkedList<Joueur> joueurs) {
        this.joueurs = joueurs;
    }

    public LinkedList<Joueur> getJoueurs() {
        return joueurs;
    }

    public TabSetupJoueurs getJoueursSetupTab() {
        return joueursSetupTab;
    }

    public TuileCarcassonne getTuileEnJeu() {
        return tuileEnJeu;
    }

    public PlateauCarcassonne getPlateau() {
        return plateau;
    }

    public void setPlateau(PlateauCarcassonne plateau) {
        this.plateau = plateau;
    }

    public void setAPlayer(int pos, boolean bot, int botlvl, boolean remove, Couleur couleur) {
        if (remove == true) {
            joueursSetupTab.getTab()[pos] = null;
        } else if (bot) {

            joueursSetupTab.getTab()[pos] = new AICarcassonne("AI" + (pos + 1), couleur);
        } else {
            joueursSetupTab.getTab()[pos] = new JoueurCarcassonne("PLAYER " + (pos + 1), couleur);
        }
    }

    public void setTempo(int tempo) {
        this.tempo = tempo;
    }

    public int getTempo() {
        return tempo;
    }

    public String getNameTempo() {
        switch (tempo) {
            case 2000:
                return " x 1 ";
            case 700:
                return " x 2 ";
            default:
                return " x 3 ";
        }
    }

    private void makeAction(Joueur j) {
        boolean enable = true;
        if (j.getAction() == null) {
            return;
        }
        switch (j.getAction()) {
            case Tourner:
                tuileEnJeu.tournerD();
                break;
            case Placer:
                try {
                    if (!plateau.ajouterTuile(coord, tuileEnJeu)) {
                        throw new InvalidPosition();
                    }
                    view.previousAct.refreshPreviousAction(joueurActuel, ActionJoueur.Placer, coord);
                    view.panMeempls.setVisible(true);
                    view.tounerTuile.setEnabled(false);
                    view.defauser.setEnabled(false);
                    enable = false;
                } catch (InvalidPosition e) {
                    System.out.println("Impossible de posé une tuile en (" + coord.px + "," + coord.py + ").");
                }
                break;
            case Defausser:
                view.previousAct.refreshPreviousAction(joueurActuel, ActionJoueur.Defausser, coord);
                tuileEnJeu = deck.piocheTuile();
                joueurActuel = getNextJoueur();

                break;
            case GiveUp:
                view.previousAct.refreshPreviousAction(joueurActuel, ActionJoueur.GiveUp, coord);
                joueurActuel.setGaveUp(true);
                joueurActuel = getNextJoueur();
                view.panMeempls.setVisible(false);
                view.tounerTuile.setEnabled(true);
                view.defauser.setEnabled(true);
                break;
            case NonMeeples:
                tuileEnJeu = deck.piocheTuile();
                joueurActuel = getNextJoueur();
                view.panMeempls.setVisible(false);
                view.tounerTuile.setEnabled(true);
                view.defauser.setEnabled(true);
                break;

            case BoutonMeeples:
                tuileEnJeu = deck.piocheTuile();
                joueurActuel = getNextJoueur();
                view.panMeempls.setVisible(false);
                view.tounerTuile.setEnabled(true);
                view.defauser.setEnabled(true);
                break;
            default:
                break;
        }
        view.refreshAll(enable);
        j.setAction(null);
    }

    private GameThread trh = new GameThread();

    public GameThread getTrh() {
        return trh;
    }

    public void jouer() {
        trh.start();
    }

    public class GameThread extends Thread implements Serializable {
        boolean running = true;

        @Override
        public void run() {
            while (!deck.isEmpty() && tuileEnJeu != null && !allGaveUp()) {
                if (!running) {
                    break;
                }
                if (joueurActuel.getGaveUp()) {
                    joueurActuel = getNextJoueur();
                }
                if (joueurActuel instanceof AICarcassonne) {
                    view.refreshAll(false);
                    try {
                        Thread.sleep(tempo);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    ((AICarcassonne) joueurActuel).jouerUnTour(JeuCarcassonneModel.this);
                    if (!((AICarcassonne) joueurActuel).getListMeeples().isEmpty()) {
                        if (new Random().nextInt(10) == 5) {

                            tuileEnJeu.setJ(((JoueurCarcassonne) joueurActuel));
                            tuileEnJeu.setC(controler);
                            Random r = new Random();
                            int rand = r.nextInt(9);
                            tuileEnJeu.setmeeplebtn(rand);
                        }
                    }
                    tuileEnJeu.affichePan = false;
                    tuileEnJeu = deck.piocheTuile();
                    joueurActuel.setAction(null);
                    joueurActuel = getNextJoueur();
                    view.refreshAll(!(joueurActuel instanceof AICarcassonne));

                } else {
                    while (joueurActuel.getAction() == null) {
                        System.out.print("");
                    }
                    makeAction(joueurActuel);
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

    public Joueur getNextJoueur() {
        int act = joueurs.indexOf(joueurActuel);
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

    public void rewriteImage() {
        for (int i = 0; i < deck.getDeck().length; i++) {
            TuileCarcassonne tuile = (TuileCarcassonne) deck.getDeck()[i];
            try {
                tuile.setImage(ImageIO.read(new File(tuile.getURLimage())));
                tuile.setBufImage(ImageIO.read(new File(tuile.getURLimage())));
            } catch (Exception e) {
                System.out.println(e);
            }

        }
        for (Case c : plateau.plat.values()) {
            TuileCarcassonne tuile = (TuileCarcassonne) c.tuile;
            if (c.tuile != null) {
                try {
                    tuile.setImage(TuileCarcassonne.rotate(tuile.getBufImage(), tuile.getDegre()));

                } catch (Exception e) {
                    System.out.println(e);
                }
            }
        }

    }
}
