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


public class TuileC10 extends TuileCarcassonne{
    //Ville en haut et à droite
    //Ces 2 villes sont censé être différentes mais on les laisse collés pour l'instant
    public TuileC10(CarcassonneControler c, JoueurCarcassonne j){
        super(c, j);
        Type [] mid = {new Champ()};
        Type [] up = {new Ville(), new Ville(), new Ville()}; 
        Type [] right = {new Ville(), new Ville(), new Ville()};
        Type [] bot = {new Champ(), new Champ(), new Champ()};
        Type [] left = {new Champ(), new Champ(), new Champ()};

        SideCarcassonne[] side = {
            new SideCarcassonne(up),
            new SideCarcassonne(right), 
            new SideCarcassonne(bot), 
            new SideCarcassonne(left), 
            new SideCarcassonne(mid)
        };

        this.side = side;

        this.nom = "Tuile10";
        this.URLimage = "src/Images/imagesTuilesC80x80/T10.png";
        this.icon = new RotatedIcon(new ImageIcon(URLimage));

        this.URLimage2 = "src/Images/imagesTuilesC105x105/T10.png";
        this.icon2 = new RotatedIcon(new ImageIcon(URLimage2));
        this.bouclier = false;
        this.image = Toolkit.getDefaultToolkit().getImage("src/Images/imagesTuilesC80x80/T10.png");
        try{
            this.bufImage = ImageIO.read(new File(URLimage));
        }catch(Exception e){
            System.out.println("fichier inexistant");
        }
    }
}
