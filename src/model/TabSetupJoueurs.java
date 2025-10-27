package model;

import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedList;

import utilitaire.Shufflable;

public class TabSetupJoueurs implements Iterable<Joueur>, Shufflable, Serializable{
    private static final long serialVersionUID = 6529685098267757690L;
    private Joueur[] tab;

    public TabSetupJoueurs() {
        tab = new Joueur[4];
       // tab[0] = new Joueur("Joueur 1");
    }

    public Joueur getFirst() {
        return tab[0];
    }
    public Joueur[] getTab() {
        return tab;
    }
    
    public boolean isEmpty() {
        for(Joueur j : this){
            if(j!=null){
                return false;
            }
        }
        return true;
    }

    @Override
    public Iterator<Joueur> iterator() {
        return new Iterator<Joueur>() {
            int index = 0;

            @Override
            public boolean hasNext() {

                if (index >= tab.length) {
                    return false;
                }
                for (int i = index; i < tab.length; i++) {
                    if (tab[i] != null) {
                        return true;
                    }
                }
                return false;
            }

            @Override
            public Joueur next() {
                while (this.hasNext()) {
                    if (tab[index] != null) {
                        return tab[index++];
                    }
                    index++;
                }
                throw new IllegalStateException();
            }
        };
    }

    @Override
    public void echange(int i, int j) {
        Joueur tmp = tab[i];
        tab[i] = tab[j];
        tab[j] = tmp;
    }

    @Override
    public int taille() {
        return 4;
    }

    public LinkedList<Joueur> tabToList(){
        LinkedList<Joueur> res = new LinkedList<Joueur>();
        for(Joueur j : this){
            res.add(j);
        }
        return res;
    }

}
