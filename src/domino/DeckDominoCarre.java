package domino;

import domino.TypeTuileDominoCarre.*;
import model.Deck;
import model.Tuile;

public class DeckDominoCarre extends Deck {

    @Override
    public void echange(int i1, int i2) {
        Tuile tmp = deck[i1];
        deck[i1] = deck[i2];
        deck[i2] = tmp;
    }

    @Override
    public int taille() {
        return deck.length;
    }

    public DeckDominoCarre() {
        deck = new TuileDominoCarre[28 + 19];
        int idx = 0;
        for (int i = 0; i < 3; i++) {
            deck[idx++] = new TuileDC1();
        }
        for (int i = 0; i < 2; i++) {
            deck[idx++] = new TuileDC2();
        }
        for (int i = 0; i < 5; i++) {
            deck[idx++] = new TuileDC3();
        }
        for (int i = 0; i < 5; i++) {
            deck[idx++] = new TuileDC4();
        }
        for (int i = 0; i < 4; i++) {
            deck[idx++] = new TuileDC5();
        }
        for (int i = 0; i < 9; i++) {
            deck[idx++] = new TuileDC6();
        }
        for (int i = 0; i < 3; i++) {
            deck[idx++] = new TuileDC7();
        }
        for (int i = 0; i < 9; i++) {
            deck[idx++] = new TuileDC8();
        }
        for (int i = 0; i < 4; i++) {
            deck[idx++] = new TuileDC9();
        }
        for (int i = 0; i < 3; i++) {
            deck[idx++] = new TuileDC10();
        }
    }
    
    public TuileDominoCarre piocherUneTuile() {
        if (!this.isEmpty()) {
            return (TuileDominoCarre) deck[indexPositionDeck++];
        }
        return null;
    }
}
