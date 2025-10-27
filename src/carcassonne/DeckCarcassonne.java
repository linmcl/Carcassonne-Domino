package carcassonne;

import model.Tuile;
import carcassonne.MVC.CarcassonneControler;
import carcassonne.TypeTuileCarcassonne.*;
import model.Deck;

public class DeckCarcassonne extends Deck {

    public DeckCarcassonne(CarcassonneControler c) {
        deck = new TuileCarcassonne[72];
        int index = 0;
        indexPositionDeck = -1;

        for (int i = 0; i < 10; i++) {
            deck[index] = new TuileC1(c, null);
            index += 1;
        }

        for (int i = 0; i < 3; i++) {
            deck[index] = new TuileC2(c, null);
            index += 1;
        }

        for (int i = 0; i < 3; i++) {
            deck[index] = new TuileC3(c, null);
            index += 1;
        }

        for (int i = 0; i < 1; i++) {
            deck[index] = new TuileC4(c, null);
            index += 1;
        }

        for (int i = 0; i < 3; i++) {
            deck[index] = new TuileC5(c, null);
            index += 1;
        }

        for (int i = 0; i < 3; i++) {
            deck[index] = new TuileC6(c, null);
            index += 1;
        }

        for (int i = 0; i < 8; i++) {
            deck[index] = new TuileC7(c, null);
            index += 1;
        }

        for (int i = 0; i < 4; i++) {
            deck[index] = new TuileC8(c, null);
            index += 1;
        }

        for (int i = 0; i < 5; i++) {
            deck[index] = new TuileC9(c, null);
            index += 1;
        }

        for (int i = 0; i < 2; i++) {
            deck[index] = new TuileC10(c, null);
            index += 1;
        }

        for (int i = 0; i < 4; i++) {
            deck[index] = new TuileC11(c, null);
            index += 1;
        }

        for (int i = 0; i < 2; i++) {
            deck[index] = new TuileC12(c, null);
            index += 1;
        }

        for (int i = 0; i < 2; i++) {
            deck[index] = new TuileC13(c, null);
            index += 1;
        }

        for (int i = 0; i < 1; i++) {
            deck[index] = new TuileC14(c, null);
            index += 1;
        }

        for (int i = 0; i < 3; i++) {
            deck[index] = new TuileC15(c, null);
            index += 1;
        }

        for (int i = 0; i < 3; i++) {
            deck[index] = new TuileC16(c, null);
            index += 1;
        }

        for (int i = 0; i < 1; i++) {
            deck[index] = new TuileC17(c, null);
            index += 1;
        }

        for (int i = 0; i < 1; i++) {
            deck[index] = new TuileC18(c, null);
            index += 1;
        }

        for (int i = 0; i < 3; i++) {
            deck[index] = new TuileC19(c, null);
            index += 1;
        }

        for (int i = 0; i < 3; i++) {
            deck[index] = new TuileC20(c, null);
            index += 1;
        }

        for (int i = 0; i < 1; i++) {
            deck[index] = new TuileC21(c, null);
            index += 1;
        }

        for (int i = 0; i < 2; i++) {
            deck[index] = new TuileC22(c, null);
            index += 1;
        }

        for (int i = 0; i < 2; i++) {
            deck[index] = new TuileC23(c, null);
            index += 1;
        }

        for (int i = 0; i < 2; i++) {
            deck[index] = new TuileC24(c, null);
            index += 1;
        }
    }

    public TuileCarcassonne piocheTuile() {
        indexPositionDeck += 1;
        if (!this.isEmpty()) {
            return (TuileCarcassonne) deck[indexPositionDeck];
        } else {
            System.out.println("deck vide");
            return null;
        }
    }

    @Override
    public boolean isEmpty() {
        return indexPositionDeck >= deck.length;
    }

    @Override
    public void echange(int i1, int i2) {
        Tuile tmp = deck[i1];
        deck[i1] = deck[i2];
        deck[i2] = tmp;
    }

    @Override
    public int taille() {
        return this.deck.length;
    }

    public int size() {
        int i = 0;
        for (TuileCarcassonne tuile : (TuileCarcassonne[]) deck) {
            if (tuile != null) {
                i++;
            }
        }
        return i;
    }

}
