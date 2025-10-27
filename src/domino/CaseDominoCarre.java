package domino;

import javax.swing.JPanel;

import model.Case;
import java.awt.*;

public class CaseDominoCarre extends Case {

    public void setTuile(TuileDominoCarre tuile) {
        this.tuile = tuile;
    }

    /**
     * @return Return la tuile de la case
     */
    public TuileDominoCarre getTuile() {
        return (TuileDominoCarre) tuile;
    }

    CaseDominoCarre() {
        super();
    }
    //retourne un pane affichant la tuile si la case possede une tuile
    public void getPaneCaseDomino(JPanel res) {
        if (tuile != null) {
            ((TuileDominoCarre) tuile).affichageModel(res,Color.white);
        }
    }

}
