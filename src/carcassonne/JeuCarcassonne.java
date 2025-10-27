package carcassonne;

import java.io.Serializable;

import carcassonne.MVC.*;

public class JeuCarcassonne implements Serializable{
    private static final long serialVersionUID = 6529685098267757690L;
    private final JeuCarcassonneModel model;
    private final JeuCarcassonneView view;
    private final CarcassonneControler controler;
    public JeuCarcassonne(JeuCarcassonneModel model, JeuCarcassonneView view, CarcassonneControler controler){
        this.model = model;
        this.view = view;
        this.controler = controler;
    }

    public void start(){
        view.frame.setContentPane(view);
        view.refreshAll(true);
        model.jouer();
    }
}
