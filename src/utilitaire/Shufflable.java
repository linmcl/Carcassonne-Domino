package utilitaire;

import java.util.Random;

public interface Shufflable {
    void echange(int i , int j );
    int taille();

    /**@param t Un object qui implémente l'interface Shuffable
     * @effet melange les objects(ici des Tuiles) contenu dans t 
     */
    public static void shuffle(Shufflable t){
        Random rand = new Random();
        int r1;
        int r2;
        for(int i=0; i<t.taille()*2;i++){
            r1= rand.nextInt(t.taille());
            r2=rand.nextInt(t.taille());
            t.echange(r1,r2);
        }
    }
}