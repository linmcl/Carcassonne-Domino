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


public class TuileC15 extends TuileCarcassonne{
    //Route a droite, au milieu, a gauche et ville en haut
    public TuileC15(CarcassonneControler c, JoueurCarcassonne j){
        super(c,  j);
        Type [] mid = {new Route()};
        Type [] up = {new Ville(), new Ville(), new Ville()}; 
        Type [] right = {new Champ(), new Route(), new Champ()};
        Type [] bot = {new Champ(), new Champ(), new Champ()};
        Type [] left = {new Champ(), new Route(), new Champ()};

        SideCarcassonne[] side = {
            new SideCarcassonne(up),
            new SideCarcassonne(right), 
            new SideCarcassonne(bot), 
            new SideCarcassonne(left), 
            new SideCarcassonne(mid)
        };

        this.side = side;

        this.nom = "Tuile15";
        this.URLimage = "src/Images/imagesTuilesC80x80/T15.png";
        this.icon = new RotatedIcon(new ImageIcon(URLimage));

        this.URLimage2 = "src/Images/imagesTuilesC105x105/T15.png";
        this.icon2 = new RotatedIcon(new ImageIcon(URLimage2));
        this.bouclier = false;
        this.image = Toolkit.getDefaultToolkit().getImage("src/Images/imagesTuilesC80x80/T15.png");
        try{
            this.bufImage = ImageIO.read(new File(URLimage));
        }catch(Exception e){
            System.out.println("fichier inexistant");
        }
    }
}
