package carcassonne;

import java.io.Serializable;

import javax.swing.Icon;

public abstract class Couleur implements Serializable{
    private static final long serialVersionUID = 6529685098267757690L;
    protected String couleur;
    protected Icon icon_Meeples;

    @Override
    public String toString() {
        return this.couleur;
    }

    public Icon getIcon() {
        return this.icon_Meeples;
    }
}
