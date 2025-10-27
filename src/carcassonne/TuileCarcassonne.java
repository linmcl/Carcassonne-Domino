package carcassonne;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

import java.awt.*;
import java.awt.image.BufferedImage;

import app.Launcher;
import carcassonne.MVC.CarcassonneControler;
import model.Side;
import model.Tuile;
import viewmodel.ButtonMeeples;
import model.RotatedIcon;

public abstract class TuileCarcassonne extends Tuile {
    protected RotatedIcon icon;
    protected RotatedIcon icon2;

    protected transient Image image;
    protected transient BufferedImage bufImage;

    double degre;
    public boolean affichePan = true;
    public boolean a_pose = false;

    protected String URLimage; // image pour le plateau
    protected String URLimage2; // image pour la vue joueur

    int height = Launcher.height;
    int width = Launcher.width;
    int platwidth = Launcher.width * 6 / 10;
    int boardwidth = Launcher.width * 4 / 10;

    private CarcassonneControler c;
    private JoueurCarcassonne j;

    protected boolean bouclier;

    public int rotation;

    private JPanel panBoutons = new JPanel(new GridLayout(3, 3));
    private ButtonMeeples[] tab_but = new ButtonMeeples[9];

    protected TuileCarcassonne(CarcassonneControler c, JoueurCarcassonne j) {
        side = new SideCarcassonne[5];
        for (int i = 0; i < side.length; i++) {
            side[i] = new SideCarcassonne();
        }
        degre = 0;
        this.c = c;
        this.j = j;
        rotation=0;

        for (int i = 0; i < tab_but.length; i++) {
            tab_but[i] = new ButtonMeeples();
        }
    }

    @Override
    public String toString() {
        return null;
    }

    public String afficheLigne(SideCarcassonne side) {
        return side.toString();
    }

    public void setJ(JoueurCarcassonne j) {
        this.j = j;
    }

    public String afficheCol(SideCarcassonne side) {
        String str = "";
        str += side.get0() + " " + side.get1() + " " + side.get2();
        return str;
    }

    public String afficheMilieu(SideCarcassonne side) {
        return side.get0().toString();
    }

    @Override
    public void affichageTerminal() {
        for (Side side2 : side) {
            System.out.print(side2 + " ");
        }
        System.out.println(this.bufImage);
    }

    public Side[] getSide() {
        if (this.side instanceof SideCarcassonne[]) {
            return (SideCarcassonne[]) this.side;
        }
        return null;
    }

    public RotatedIcon getIcon() {
        return icon;
    }

    public String getURLimage() {
        return URLimage;
    }

    public RotatedIcon getIcon2() {
        return icon2;
    }

    public String getURLimage2() {
        return URLimage2;
    }

    public int getBoutonHeight() {
        return tab_but[0].getHeight();
    }

    @Override
    public Tuile tournerD() {
        Side tmp = side[3];
        for (int i = 3; i > 0; i--) {
            side[i] = side[i - 1];
        }
        side[0] = tmp;
        this.icon.setDegrees(this.icon.getDegrees() + 90 % 360);
        this.icon2.setDegrees(this.icon2.getDegrees() + 90 % 360);
        degre += 90 % 360;
        Image tmpp = rotate(bufImage, degre);
        rotation= (rotation+1)%4;
        this.image = tmpp;
        return this;
    }

    public Icon getIconVert() {
        return new ImageIcon("src/Images/Meeples/meeplesVert.png");
    }

    public Icon getIconBleu() {
        return new ImageIcon("src/Images/Meeples/meeplesBleu.png");
    }

    public Icon getIconJaune() {
        return new ImageIcon("src/Images/Meeples/meeplesJaune.png");
    }

    public Icon getIconRouge() {
        return new ImageIcon("src/Images/Meeples/meeplesRouge.png");
    }

    public static BufferedImage rotate(BufferedImage bimg, Double angle) {
        double sin = Math.abs(Math.sin(Math.toRadians(angle))),
                cos = Math.abs(Math.cos(Math.toRadians(angle)));
        int w = bimg.getWidth();
        int h = bimg.getHeight();
        int neww = (int) Math.floor(w * cos + h * sin),
                newh = (int) Math.floor(h * cos + w * sin);
        BufferedImage rotated = new BufferedImage(neww, newh, bimg.getType());
        Graphics2D graphic = rotated.createGraphics();
        graphic.translate((neww - w) / 2, (newh - h) / 2);
        graphic.rotate(Math.toRadians(angle), w / 2, h / 2);
        graphic.drawRenderedImage(bimg, null);
        graphic.dispose();
        return rotated;
    }

    @Override
    public Tuile tournerD(int nombreDeFois) {
        Tuile tmp = this;
        for (int i = 0; i != nombreDeFois; i++) {
            tmp = tournerD();
        }
        return tmp;
    }

    public void setC(CarcassonneControler c) {
        this.c = c;
    }

    public void setmeeplebtn(int n) {
        for (int i = 0; i < tab_but.length; i++) {
            if (n == i) {
                tab_but[i].setIcon(j.getCouleur().getIcon());
                tab_but[i].setDisabledIcon(j.getCouleur().getIcon());
                tab_but[i].setEnabled(false);
                tab_but[i].setOpaque(false);
                tab_but[i].setBorderPainted(false);
            } else {
                tab_but[i].setVisible(false);
            }
        }
        a_pose = true;
        c.posMeeples();
        j.retire();
    }

    public JPanel affichageModel(JPanel res, Color c) {
        if (res.getHeight() == 0) {
            // Tuile sur le plateau
            res.removeAll();
            res = new JPanel() {
                {
                    tab_but[0].addActionListener(event -> TuileCarcassonne.this.setmeeplebtn(0));
                    tab_but[1].addActionListener(event -> TuileCarcassonne.this.setmeeplebtn(1));
                    tab_but[2].addActionListener(event -> TuileCarcassonne.this.setmeeplebtn(2));
                    tab_but[3].addActionListener(event -> TuileCarcassonne.this.setmeeplebtn(3));
                    tab_but[4].addActionListener(event -> TuileCarcassonne.this.setmeeplebtn(4));
                    tab_but[5].addActionListener(event -> TuileCarcassonne.this.setmeeplebtn(5));
                    tab_but[6].addActionListener(event -> TuileCarcassonne.this.setmeeplebtn(6));
                    tab_but[7].addActionListener(event -> TuileCarcassonne.this.setmeeplebtn(7));
                    tab_but[8].addActionListener(event -> TuileCarcassonne.this.setmeeplebtn(8));

                    for (int i = 0; i < tab_but.length; i++) {
                        panBoutons.add(tab_but[i]);
                    }

                    panBoutons.setVisible(false);
                    panBoutons.setBounds(0, 0, 80, 80);
                    panBoutons.setOpaque(false);
                    this.setLayout(null);
                    this.setPreferredSize(new Dimension(80, 80));
                    this.setOpaque(false);
                }

                // L'image créée par une icone est le premier panel afficher
                // j'ai changé pour une image si tu trouves une meilleure technique
                // j'suis preneur
                // @Override
                // public void paint(Graphics g) {
                // super.paint(g);
                // icon.paintIcon(this, g, 0, 0);
                // }

                @Override
                public void paintComponent(Graphics g) {
                    g.drawImage(image, 0, 0, this);
                    super.paintComponent(g);
                }

                {
                    this.add(panBoutons);
                }

            };
            return res;
        } else {
            // Cas par défaut au cas où une tuile s'affiche mal
            res.removeAll();
            res.setLayout(new BorderLayout());
            res.add(new JLabel(afficheCol((SideCarcassonne) side[0]), JLabel.CENTER), BorderLayout.NORTH);
            res.add(new JLabel(afficheLigne((SideCarcassonne) side[1]), JLabel.CENTER), BorderLayout.EAST);
            res.add(new JLabel(afficheCol((SideCarcassonne) side[2]), JLabel.CENTER), BorderLayout.SOUTH);
            res.add(new JLabel(afficheLigne((SideCarcassonne) side[3]), JLabel.CENTER), BorderLayout.WEST);
            res.add(new JLabel(afficheMilieu((SideCarcassonne) side[4]), JLabel.CENTER), BorderLayout.CENTER);
            return res;
        }
    }

    public void affichePanBoutons() {
        this.panBoutons.setVisible(true);
        affichePan = false;
    }

    public void setPanBoutonVisible(boolean enable) {
        this.panBoutons.setVisible(enable);
    }

    public void setVisible(boolean enable) {
        for (int i = 0; i < tab_but.length; i++) {
            tab_but[i].setVisible(true);
        }
    }
    public void setBufImage(BufferedImage bufImage) {
        this.bufImage = bufImage;
    }
    public BufferedImage getBufImage() {
        return bufImage;
    }
    public void setImage(Image image) {
        this.image = image;
    }
    public double getDegre() {
        return degre;
    }
    public void setDegre(double degre) {
        this.degre = degre;
    }
}