package carcassonne;

import java.util.LinkedList;

import model.ActionJoueur;
import model.Joueur;

public class JoueurCarcassonne extends Joueur{
    protected int nbrMeeples;
    public ActionJoueur action;
    protected Couleur couleur;

    LinkedList<Meeples> listMeeples;

    public JoueurCarcassonne(String nom, Couleur couleur) {
        super(nom);
        this.nbrMeeples = 2;
        this.couleur = couleur;
        this.listMeeples = new LinkedList<>();
        for(int i = 0; i<8; i++){
            listMeeples.add(new Meeples(couleur));
        }
    }
    
    public Couleur getCouleur() {
        return couleur;
    }

    public void retire(){
        listMeeples.removeLast();
    }

    public LinkedList<Meeples> getListMeeples() {
        return listMeeples;
    }




}
