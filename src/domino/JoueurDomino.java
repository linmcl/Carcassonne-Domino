package domino;

import java.util.InputMismatchException;
import java.util.Scanner;

import model.ActionJoueur;
import model.Coordonnee;
import model.Joueur;

public class JoueurDomino extends Joueur {
   
    public JoueurDomino(String nom) {
        super(nom);
    }

    /////////////////////////////////////////////////:::TERMINAL /////////////////////////////////
    protected ActionJoueur jouerUntour() {
        String action = "";
        Scanner scanner =new Scanner(System.in);
        do {
            System.out.println(nom + " a votre tour de jouer  ! ");
            System.out.println(
                    "Choisissez votre action : placer la tuile (p) , tourner la carte (t) ou défausser sa tuile (d) ");
            action=scanner.next();
        } while (!actionValid(action));
        switch (action) {
            case "t":
                return ActionJoueur.Tourner;
            case "(t)":
                return ActionJoueur.Tourner;
            case "p":
                return ActionJoueur.Placer;
            case "(p)":
                return ActionJoueur.Placer;
            default:
                return ActionJoueur.Defausser;
        }

    }

    protected boolean actionValid(String m) {
        if (m.equals("t") || m.equals("(t)")) {
            return true;
        }
        if (m.equals("d") || m.equals("(d)")) {
            return true;
        }
        if (m.equals("p") || m.equals("(p)")) {
            return true;
        }
        System.out.println("Action Invalide !!! ");
        return false;

    }

    
    protected Coordonnee askCoord() {
        int coordX = 0;
        int coordY = 0;
        System.out.println("indiquer votre x ");
        Scanner sca = new Scanner(System.in);
        try {
            coordX = sca.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("coordonée x impossible");
            this.askCoord();
        }
        System.out.println("indiquer votre y ");

        sca = new Scanner(System.in);
        try {
            coordY = sca.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("coordonée y impossible");
            this.askCoord();
        }
        return new Coordonnee(coordX, coordY);
    }
    ///////////////////////::------------------TERMINAL /////////////////////////
}
