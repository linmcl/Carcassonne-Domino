package carcassonne;

import model.Case;

public class CaseCarcassonne extends Case{

    CaseCarcassonne(){
        super();
    }
    
    public void setTuile(TuileCarcassonne tuile) {
        this.tuile = tuile;
    }

    public TuileCarcassonne getTuile(){
        return (TuileCarcassonne)this.tuile;
    }
}
