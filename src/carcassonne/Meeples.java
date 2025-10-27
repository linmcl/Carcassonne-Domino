package carcassonne;

import java.io.Serializable;

public class Meeples implements Serializable{
    private static final long serialVersionUID = 6529685098267757690L;
    protected Couleur couleur;

    public Meeples(Couleur couleur) {
        this.couleur = couleur;
    }

}
