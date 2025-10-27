package model;

import java.io.Serializable;
import java.util.Map;

public abstract class Plateau implements Serializable{
   private static final long serialVersionUID = 6529685098267757690L;
   // protected Case[][] plateau ;
   public Map<Coordonnee, Case> plat;

   public int getMinKeyX() {// on suppose plat non vide ;
      int min = 0; // il y'aura tjr par default lorsque l'on crée un plateau une tuile au milieu ;
      for (Coordonnee c : plat.keySet()) {
         if (c.px < min) {
            min = c.px;
         }
      }
      return min;

   }

   public int getMaxKeyX() {
      int max = 0;
      for (Coordonnee c : plat.keySet()) {
         if (c.px > max) {
            max = c.px;
         }
      }
      return max;
   }

   public int getMinKeyY() {
      int min = 0;
      for (Coordonnee c : plat.keySet()) {
         if (c.py < min) {
            min = c.py;
         }
      }
      return min;
   }

   public int getMaxKeyY() {
      int max = 0;
      for (Coordonnee c : plat.keySet()) {
         if (c.py > max) {
            max = c.py;
         }
      }
      return max;
   }

   /** verifie si une tuile t est posable a une coordonée c */
   public boolean isPosableTuile(Coordonnee c, Tuile t) {
      if (plat.containsKey(c) && plat.get(c).tuile != null) {
         return false;
      }
      // on compare t avec les 4 tuiles autour de lui //si c'est null alors cela
      // signifie qu'il n 'y a pas de tuile
      Coordonnee tmp = new Coordonnee(c.px, c.py + 1);
      Tuile haut = (plat.get(tmp) == null) ? null : plat.get(tmp).tuile;
      if (haut != null) {
         if (!t.getSide()[0].isEquals(haut.getSide()[2])) {
            return false;
         }
      }

      tmp = new Coordonnee(c.px + 1, c.py);
      Tuile droite = (plat.get(tmp) == null) ? null : plat.get(tmp).tuile;
      if (droite != null) {
         if (!t.getSide()[1].isEquals(droite.getSide()[3])) {
            return false;
         }
      }

      tmp = new Coordonnee(c.px, c.py - 1);
      Tuile bas = (plat.get(tmp) == null) ? null : plat.get(tmp).tuile;
      if (bas != null) {
         if (!t.getSide()[2].isEquals(bas.getSide()[0])) {
            return false;
         }
      }

      tmp = new Coordonnee(c.px - 1, c.py);
      Tuile gauche = (plat.get(tmp) == null) ? null : plat.get(tmp).tuile;
      if (gauche != null) {
         if (!t.getSide()[3].isEquals(gauche.getSide()[1])) {
            return false;
         }
      }

      if (haut == null && droite == null && gauche == null && bas == null && c.px != 0 && c.py != 0) {
         return false;
      }
      return true;
   }

   /**
    * @return true si on peut poser la tuile false sinon
    *         ;verifie d'abord si la tuile est posable puis pose la tuile et enfin
    *         rajoute les case vide qui represente les cases ou on peut poser une
    *         tuile
    */
   public boolean ajouterTuile(Coordonnee c, Tuile t) {
      // on rajoute != equals a 0 0 car on veut poser la premiere tuile indépendament
      // des conditions de si on peut poser ou pas
      if (!this.isPosableTuile(c, t) && !c.equals(new Coordonnee(0, 0))) {
         return false;
      }
      plat.put(c, new Case(t, c));
      Coordonnee tmp = new Coordonnee(c.px, c.py + 1);
      if (!plat.containsKey(tmp) || plat.get(tmp).tuile == null) {
         plat.put(tmp, new Case(null, c));
      }

      tmp = new Coordonnee(c.px + 1, c.py);
      if (!plat.containsKey(tmp) || plat.get(tmp).tuile == null) {
         plat.put(tmp, new Case(null, c));
      }

      tmp = new Coordonnee(c.px, c.py - 1);
      if (!plat.containsKey(tmp) || plat.get(tmp).tuile == null) {
         plat.put(tmp, new Case(null, c));
      }

      tmp = new Coordonnee(c.px - 1, c.py);
      if (!plat.containsKey(tmp) || plat.get(tmp).tuile == null) {
         plat.put(tmp, new Case(null, c));
      }
      return true;
   }

}
