package domino;

import domino.MVC.*;

public class JeuDomino {
    private final JeuDominoModel model;
    private final JeuDominoView view;
    private final DominoControler controler;

    public JeuDomino(JeuDominoModel model, JeuDominoView view, DominoControler controler) {
        this.model = model;
        this.view = view;
        this.controler = controler;
    }

    public void start() {
        view.frame.setContentPane(view);
        view.refreshAll();
        model.jouer();

    }
}
