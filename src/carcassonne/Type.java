package carcassonne;

import java.io.Serializable;

public class Type implements Serializable{
    private static final long serialVersionUID = 6529685098267757690L;
    protected String nom;

    @Override
    public String toString() {
        return this.nom.charAt(0)+"";
    }

    public boolean isEquals(Type e){
        return this.toString().equals(e.toString());
    }
}
