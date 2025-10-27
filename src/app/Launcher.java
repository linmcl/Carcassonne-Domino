package app;

import java.awt.Dimension;
import java.awt.*;

import javax.swing.ImageIcon;
import javax.swing.JFrame;

public class Launcher extends JFrame {


    public static int width;
    public static int height;
    public Launcher() {
        this.setResizable(false);
        width=1365;
        height=768;
        this.setTitle("Monopoly v3");
        this.setVisible(true);
        this.setSize(new Dimension(width,height));
        this.setLocation(((int)Toolkit.getDefaultToolkit().getScreenSize().getWidth()-width)/2,((int)Toolkit.getDefaultToolkit().getScreenSize().getHeight()-height)/3);
        this.setLayout(new GridBagLayout());
        this.setContentPane(new Menu(this));
        this.repaint();
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setIconImage(new ImageIcon("src/Images/lol_icon.png").getImage());
    }

    public static void main(String[] args) {
        Launcher l = new Launcher();
        l.revalidate(); 
        

    }

}
