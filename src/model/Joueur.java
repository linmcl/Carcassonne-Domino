package model;

import java.io.Serializable;

public class Joueur implements Serializable{
   private static final long serialVersionUID = 6529685098267757690L;
   protected String nom;
   protected int score;
   protected ActionJoueur action;// gui
   protected boolean gaveUp;

   protected Joueur(String nom) {
      this.nom = nom;
      gaveUp = false;
   }

   public void setGaveUp(boolean gaveUp) {
      this.gaveUp = gaveUp;
   }

   public boolean getGaveUp() {
      return gaveUp;
   }

   public void setScore(int score) {
      this.score = score;
   }

   public int getScore() {
      return score;
   }

   public String getNom() {
      return nom;
   }

   public void setNom(String nom) {
      this.nom = nom;
   }

   public void setAction(ActionJoueur action) {
      this.action = action;
   }

   public ActionJoueur getAction() {
      return action;
   }

}
