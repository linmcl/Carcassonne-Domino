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


public class TuileC24 extends TuileCarcassonne{
    //Ville en haut et à gauche route à droite et en bas
    //bouclier
    public TuileC24(CarcassonneControler c, JoueurCarcassonne j){
        super(c, j);
        Type [] mid = {new Ville()};
        Type [] up = {new Ville(), new Ville(), new Ville()}; 
        Type [] right = {new Champ(), new Route(), new Champ()}; 
        Type [] bot = {new Champ(), new Route(), new Champ()}; 
        Type [] left = {new Ville(), new Ville(), new Ville()}; 

        SideCarcassonne[] side = {
            new SideCarcassonne(up),
            new SideCarcassonne(right), 
            new SideCarcassonne(bot), 
            new SideCarcassonne(left), 
            new SideCarcassonne(mid)
        };

        this.side = side;

        this.nom = "Tuile24";
        this.URLimage = "src/Images/imagesTuilesC80x80/T24.png";
        this.icon = new RotatedIcon(new ImageIcon(URLimage));

        this.URLimage2 = "src/Images/imagesTuilesC105x105/T24.png";
        this.icon2 = new RotatedIcon(new ImageIcon(URLimage2));
        this.bouclier = true;
        this.image = Toolkit.getDefaultToolkit().getImage("src/Images/imagesTuilesC80x80/T24.png");
        try{
            this.bufImage = ImageIO.read(new File(URLimage));
        }catch(Exception e){
            System.out.println("fichier inexistant");
        }
    }
}

