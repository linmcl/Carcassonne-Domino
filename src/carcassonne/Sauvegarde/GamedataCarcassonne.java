package carcassonne.Sauvegarde;
import java.io.Serializable;

import carcassonne.MVC.JeuCarcassonneModel;

public class GamedataCarcassonne implements Serializable{
    private static final long serialVersionUID = 6529685098267757690L;
    private JeuCarcassonneModel model;
    
    public GamedataCarcassonne(){
        this.model = null;
    }

    public GamedataCarcassonne(JeuCarcassonneModel model){
        this.model = model;
    }

    public JeuCarcassonneModel getModel() {
        return model;
    }

    public void reset(){
        this.model = null;
    }

}
