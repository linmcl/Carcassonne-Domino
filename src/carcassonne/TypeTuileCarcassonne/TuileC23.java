package carcassonne.TypeTuileCarcassonne;


import carcassonne.TuileCarcassonne;
import carcassonne.MVC.CarcassonneControler;
import carcassonne.ValeurSide.*;
import model.RotatedIcon;
import carcassonne.*;
import javax.imageio.ImageIO;
import javax.swing.*;

import java.awt.*;
import java.io.File;


public class TuileC23 extends TuileCarcassonne{
    //Ville à droite à gauche au milieu champ en bas et en haut
    //bouclier
    public TuileC23(CarcassonneControler c, JoueurCarcassonne j){
        super(c, j);
        Type [] mid = {new Ville()};
        Type [] up = {new Champ(), new Champ(), new Champ()}; 
        Type [] right = {new Ville(), new Ville(), new Ville()}; 
        Type [] bot = {new Champ(), new Champ(), new Champ()}; 
        Type [] left = {new Ville(), new Ville(), new Ville()}; 

        SideCarcassonne[] side = {
            new SideCarcassonne(up),
            new SideCarcassonne(right), 
            new SideCarcassonne(bot), 
            new SideCarcassonne(left), 
            new SideCarcassonne(mid)
        };

        this.side = side;

        this.nom = "Tuile23";
        this.URLimage = "src/Images/imagesTuilesC80x80/T23.png";
        this.icon = new RotatedIcon(new ImageIcon(URLimage));

        this.URLimage2 = "src/Images/imagesTuilesC105x105/T23.png";
        this.icon2 = new RotatedIcon(new ImageIcon(URLimage2));
        this.bouclier = true;
        this.image = Toolkit.getDefaultToolkit().getImage("src/Images/imagesTuilesC80x80/T23.png");
        try{
            this.bufImage = ImageIO.read(new File(URLimage));
        }catch(Exception e){
            System.out.println("fichier inexistant");
        }
    }
}

