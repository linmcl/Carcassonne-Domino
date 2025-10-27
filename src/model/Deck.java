package model;

import java.io.Serializable;

import utilitaire.Shufflable;

public abstract class Deck implements Shufflable, Serializable{
    private static final long serialVersionUID = 6529685098267757690L;
    protected Tuile[] deck;
    protected int indexPositionDeck;

    public Tuile[] getDeck() {
        return deck;
    }

    public int getIndexPositionDeck() {
        return indexPositionDeck;
    }

    public void setDeck(Tuile[] deck) {
        this.deck = deck;
    }

    public void setIndexPositionDeck(int indexPositionDeck) {
        this.indexPositionDeck = indexPositionDeck;
    }

    public boolean isEmpty() {
        return indexPositionDeck>=deck.length;
    }
}
