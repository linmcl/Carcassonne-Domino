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


public class TuileC7 extends TuileCarcassonne{
    //Route en haut et en bas
    public TuileC7(CarcassonneControler c, JoueurCarcassonne j){
        super(c, j);
        Type [] mid = {new Route()};
        Type [] up = {new Champ(), new Route(), new Champ()}; 
        Type [] right = {new Champ(), new Champ(), new Champ()};
        Type [] bot = {new Champ(), new Route(), new Champ()};
        Type [] left = {new Champ(), new Champ(), new Champ()};

        SideCarcassonne[] side = {
            new SideCarcassonne(up),
            new SideCarcassonne(right), 
            new SideCarcassonne(bot), 
            new SideCarcassonne(left), 
            new SideCarcassonne(mid)
        };

        this.side = side;

        this.nom = "Tuile7";
        this.URLimage = "src/Images/imagesTuilesC80x80/T7.png";
        this.icon = new RotatedIcon(new ImageIcon(URLimage));

        this.URLimage2 = "src/Images/imagesTuilesC105x105/T7.png";
        this.icon2 = new RotatedIcon(new ImageIcon(URLimage2));
        this.bouclier = false;
        this.image = Toolkit.getDefaultToolkit().getImage("src/Images/imagesTuilesC80x80/T7.png");
        try{
            this.bufImage = ImageIO.read(new File(URLimage));
        }catch(Exception e){
            System.out.println("fichier inexistant");
        }
    }
}
