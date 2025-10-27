package model;

import java.io.Serializable;

public abstract class Side implements Cloneable, Serializable{
    private static final long serialVersionUID = 6529685098267757690L;

    public abstract void affichageTerminal();

    public abstract boolean isEquals(Side s);

    public abstract Side clone();
        
}
