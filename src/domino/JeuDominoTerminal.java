package domino;

import java.util.Scanner;

import error.InvalidPosition;
import error.NoPlayerInGame;
import model.ActionJoueur;
import model.Coordonnee;
import model.Joueur;
import model.TabSetupJoueurs;
import utilitaire.Shufflable;

public class JeuDominoTerminal {
    private DeckDominoCarre deck;
    public PlateauDominoCarre plateau;
    public TuileDominoCarre tuileEnjeu;
    // pour l'instant on a que 2 joueurs
    // on pourra en rajouter + plus tard

    private TabSetupJoueurs joueurs;

    private void affichage() {
        this.plateau.affichageTerminal();
        if (tuileEnjeu != null) {
            tuileEnjeu.affichageTerminal();
        }

    }

    private void scoreBoard() {
        if (!joueurs.isEmpty()) {
            for (Joueur j : joueurs) {
                System.out.println(j.getNom() + " : " + j.getScore() + " pts.");
            }
        }
    }

    private JeuDominoTerminal() {
        deck = new DeckDominoCarre();
        for (int i = 0; i < 10; i++) {
            Shufflable.shuffle(deck);
        }
        plateau = new PlateauDominoCarre(deck.piocherUneTuile());
        this.joueurs = new TabSetupJoueurs();
    }

    private void setPlayers() {
        for (int i = 0; i < joueurs.taille(); i++) {
            System.out.println(" Indiquer le statut du Joueur " + (i + 1) + " : Joueur (j) ; AI(a) ; No player (n)");
            Scanner sca = new Scanner(System.in);
            switch (sca.nextLine()) {
                case "j":
                    this.setAPlayer(i, false, false);
                    break;
                case "a":
                    this.setAPlayer(i, true, false);
                    break;
                case "n":
                    this.setAPlayer(i, false, true);
                    break;
                default:
                    System.out.println("Valeur incorrecte");
                    i -= 1;
                    break;
            }
        }
    }

    private void setAPlayer(int pos, boolean bot, boolean remove) {
        if (remove) {
            joueurs.getTab()[pos] = null;
        } else if (bot) {
            joueurs.getTab()[pos] = new AIDomino("AI " + (pos + 1));
        } else {
            joueurs.getTab()[pos] = new JoueurDomino("PLAYER " + (pos + 1));
        }
    }

    private void finDePartie() {
        try {
            if (joueurs.isEmpty()) {
                throw new NoPlayerInGame();
            }
            Joueur gagnant = joueurs.iterator().next();
            for (Joueur j : joueurs) {
                if (gagnant.getScore() < j.getScore()) {
                    gagnant = j;
                }
            }
            System.out.println(
                    "Le vainqueur est " + gagnant.getNom() + " avec un incroyable score de " + gagnant.getScore()
                            + " .");
            System.out.println("Le ScordBoard final  est : ");
            scoreBoard();
        } catch (NoPlayerInGame e) {
            System.out.println("???");
            return;
        }

    }

    private void jouer() throws InterruptedException {
        // si joueurs est vide c'est probleme
        while (joueurs.isEmpty()) {
            this.setPlayers();
            if (joueurs.isEmpty()) {
                System.out.println("Veuillez au moins selectionez un joueur ou AI");
            }
        }

        while (!deck.isEmpty()) {
            // System.out.println("i");
            for (Joueur j : joueurs) {

                if (deck.isEmpty()) {
                    this.finDePartie();
                    return;
                }
                tuileEnjeu = deck.piocherUneTuile();
                if (tuileEnjeu == null) {
                    this.finDePartie();
                    return;
                }
                this.scoreBoard();
                this.affichage();
                if (j instanceof AIDomino) {
                    System.out.println("Au tour de " + j.getNom() + " de jouer : ");
                    Thread.sleep(1000);
                    ((AIDomino) j).jouerunTourTerminal(this);
                } else {
                    this.makeAction(((JoueurDomino) j).jouerUntour(), (JoueurDomino) j);
                }
            }
        }
        this.finDePartie();

    }

    private void makeAction(ActionJoueur act, JoueurDomino j) {
        switch (act) {
            case Tourner:
                tuileEnjeu.tournerD();
                this.affichage();
                makeAction(j.jouerUntour(), j);
                break;
            case Placer:
                Coordonnee coord = j.askCoord();
                try {
                    int pts = plateau.countPoint(coord, tuileEnjeu);
                    if (!plateau.ajouterTuile(coord, tuileEnjeu)) {
                        throw new InvalidPosition();
                    }
                    j.setScore(j.getScore() + pts);
                } catch (InvalidPosition e) {
                    this.affichage();
                    j.jouerUntour();
                    System.out.println("Impossible de posé une tuile en (" + coord.px + "," + coord.py + ").");
                }

                break;
            case Defausser:
                break;
            default:
                break;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        JeuDominoTerminal jeu = new JeuDominoTerminal();
        jeu.jouer();
    }
}
