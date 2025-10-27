package model;

import java.io.Serializable;

public class Case implements Serializable{
    private static final long serialVersionUID = 6529685098267757690L;
    public Tuile tuile;
    public Coordonnee coord;

    public Case(Tuile t, Coordonnee c) {
        this.tuile = t;
        this.coord = c;

    }

    public Case() {
        this.tuile = null;
        this.coord = null;
    }
}
