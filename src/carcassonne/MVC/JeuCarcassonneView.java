package carcassonne.MVC;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

import javax.swing.border.EmptyBorder;
import javax.swing.event.MouseInputListener;

import app.Launcher;
import app.MenuCarcassonne;

import java.util.HashMap;
import java.util.Map;

import javax.swing.*;
import model.ActionJoueur;
import model.Coordonnee;
import model.Joueur;
import viewmodel.Button2;
import carcassonne.JoueurCarcassonne;
import carcassonne.TuileCarcassonne;
import carcassonne.Sauvegarde.GamedataCarcassonne;

public class JeuCarcassonneView extends JPanel{
    private static final long serialVersionUID = 6529685098267757690L;
    protected JeuCarcassonneModel model;
    protected CarcassonneControler controler;
    public JFrame frame;

    int height = Launcher.height;
    int width = Launcher.width;
    int platwidth = Launcher.width * 6 / 10;
    int boardwidth = Launcher.width * 4 / 10;

    protected JScrollPane plateauview;
    protected JPanel plateauInnerview = new JPanel() {
        transient Image bg = Toolkit.getDefaultToolkit().getImage("src/Images/2.png");

        @Override
        public void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(bg, 0, 0, null);
            this.repaint();
        }
    };

    protected interfaceViewPlayer intereview;

    protected Map<Joueur, JLabel> joueurslabel;
    protected JPanel tuileActuelle = new JPanel();
    JButton defauser;
    JButton abandonner;
    JButton retour;
    JButton sauvegarder;
    JButton vitesse;
    labelAquiLeTour aQuiLeTour;
    public labelPreviousAction previousAct;
    labelPlaceMeeples placeMeeples;
    meeplesRestant meeplesRestant;
    JPanel panMeempls;
    Map<Coordonnee, JButton> posableButton = new HashMap<Coordonnee, JButton>();

    JButton tounerTuile = new Button2("Tourner >", 13);
    JButton non = new Button2("Non", 13);

    public JeuCarcassonneView(JFrame frame, JeuCarcassonneModel model, CarcassonneControler controler) {
        this.model = model;
        this.controler = controler;
        this.frame = frame;

        this.setLayout(null);

        if (model != null) {
            plateauview = new JScrollPane(plateauInnerview);
            plateauview.addMouseListener(null);
            plateauview.setAutoscrolls(true);
            plateauview.setBounds(boardwidth + 1, 0, platwidth - 15, height - 35);
            plateauview.setOpaque(false);
            this.add(plateauview);

            intereview = new interfaceViewPlayer();
            intereview.setBounds(0, 0, boardwidth, height);
            this.add(intereview);
            this.setOpaque(false);
            plateauInnerview.setOpaque(false);
            this.refreshAll(true);
        }
    }

    public void refreshAll(boolean enable) {
        this.affichagePlateauModel(plateauInnerview, frame, intereview.getTuileActuelle(), enable, true);
        try {
            model.tuileEnJeu.affichageModel(tuileActuelle,null);
        } catch (Exception e) {
            setFinDePartie("");
        }
        aQuiLeTour.refreshAquiLeTour();
        meeplesRestant.refreshmeeplesRestant();
        frame.revalidate();
        frame.repaint();
    }

    void refreshJoueurLabel() {
        for (Joueur j : joueurslabel.keySet()) {
            joueurslabel.get(j)
                    .setText("<html><font color = 'white'>" + j.getNom() + " :  " + j.getScore() + "</html>");
            joueurslabel.get(j).setPreferredSize(new Dimension(200, 50));
            joueurslabel.get(j).setBorder(new EmptyBorder(10, 10, 10, 10));
        }
    }

    public void affichagePlateauModel(JPanel res, JFrame frame, JPanel actualTuile, boolean enable,
            boolean posMeeples) {
        res.removeAll();
        res.setLayout(new GridBagLayout());
        int i = -1;
        int j = -1;
        JPanel tmp;
        GridBagConstraints gbc = new GridBagConstraints();
        for (int y = model.plateau.getMaxKeyY(); y >= model.plateau.getMinKeyY(); y--) {
            i = 0;
            j++;
            for (int x = model.plateau.getMinKeyX(); x <= model.plateau.getMaxKeyX(); x++) {
                i++;
                if (model.plateau.plat.get(new Coordonnee(x, y)) != null) {
                    gbc.gridx = i;
                    gbc.gridy = j;
                    gbc.insets = new Insets(2, 2, 2, 2);
                    if (model.plateau.plat.get(new Coordonnee(x, y)).tuile != null) {
                        tmp = new JPanel();
                        ((TuileCarcassonne) model.plateau.plat.get(new Coordonnee(x, y)).tuile).setC(controler);
                        ((TuileCarcassonne) model.plateau.plat.get(new Coordonnee(x, y)).tuile)
                                .setJ((JoueurCarcassonne) model.joueurActuel);
                        tmp = ((TuileCarcassonne) model.plateau.plat.get(new Coordonnee(x, y)).tuile)
                                .affichageModel(tmp,null);
                        JoueurCarcassonne joueurtmp = (JoueurCarcassonne) model.joueurActuel;
                        int xtmp = x;
                        int ytmp = y;

                        // afficherra toujours au moins une seule fois le panMeeples
                        if (!joueurtmp.getListMeeples().isEmpty()) {
                            if (((TuileCarcassonne) model.plateau.plat
                                    .get(new Coordonnee(xtmp, ytmp)).tuile).affichePan) {
                                ((TuileCarcassonne) model.plateau.plat.get(new Coordonnee(xtmp, ytmp)).tuile)
                                        .affichePanBoutons();
                            } else {
                                EventQueue.invokeLater(() -> {
                                    if (((TuileCarcassonne) model.plateau.plat
                                            .get(new Coordonnee(xtmp, ytmp)).tuile).a_pose) {
                                        ((TuileCarcassonne) model.plateau.plat.get(new Coordonnee(xtmp, ytmp)).tuile)
                                                .affichePanBoutons();
                                    }
                                });
                            }
                        } else {
                            EventQueue.invokeLater(() -> {
                                if (((TuileCarcassonne) model.plateau.plat
                                        .get(new Coordonnee(xtmp, ytmp)).tuile).a_pose) {
                                    ((TuileCarcassonne) model.plateau.plat.get(new Coordonnee(xtmp, ytmp)).tuile)
                                            .affichePanBoutons();
                                } else {
                                    ((TuileCarcassonne) model.plateau.plat
                                            .get(new Coordonnee(xtmp, ytmp)).tuile).affichePan = false;
                                }

                            });
                        }
                        res.add(tmp, gbc);
                    } else {
                        posableButton.put(new Coordonnee(x, y), new JButton(new Coordonnee(x, y).toString()));
                        JButton bt = posableButton.get(new Coordonnee(x, y));
                        bt.setPreferredSize(new Dimension(80, 80));
                        bt.setBackground(new Color(6,64,122,20));
                        bt.setForeground(Color.white);
                        bt.setBorder(BorderFactory.createLineBorder(new Color(250,164,6,200)));
                        bt.addMouseListener(new MouseInputListener() {

                            @Override
                            public void mouseClicked(MouseEvent e) {
                                // TODO Auto-generated method stub

                            }

                            @Override
                            public void mousePressed(MouseEvent e) {
                                // TODO Auto-generated method stub

                            }

                            @Override
                            public void mouseReleased(MouseEvent e) {
                                // TODO Auto-generated method stub

                            }

                            @Override
                            public void mouseEntered(MouseEvent e) {
                                bt.setBorderPainted(true);
                                bt.setBorder(BorderFactory.createLineBorder(new Color(231, 62, 1)));
                                bt.setBackground(new Color(6,64,122,30));

                            }

                            @Override
                            public void mouseExited(MouseEvent e) {
                                bt.setBorder(BorderFactory.createLineBorder(new Color(250,164,6,200)));
                                bt.setBackground(new Color(6,64,122,20));

                            }

                            @Override
                            public void mouseDragged(MouseEvent e) {
                                // TODO Auto-generated method stub

                            }

                            @Override
                            public void mouseMoved(MouseEvent e) {
                                // TODO Auto-generated method stub

                            }

                        });
                        res.add(bt, gbc);
                    }
                }
            }
        }
        for (Coordonnee coord : posableButton.keySet()) {
            JButton bt = posableButton.get(coord);
            bt.addActionListener(event -> {
                controler.ajouterTuile(coord);
            });
            bt.setVisible(enable);
        }
    }

    public class interfaceViewPlayer extends JPanel {
        transient Image background = Toolkit.getDefaultToolkit().getImage("src/Images/lack.jpg");

        GridBagConstraints gbc = new GridBagConstraints();

        @Override
        public void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(background, 0, 0, null);
            this.repaint();
        }

        public JPanel getTuileActuelle() {
            return tuileActuelle;
        }

        interfaceViewPlayer() {
            this.setOpaque(false);
            this.setBounds(0, 0, 100, 30);
            this.setLayout(null);

            retour = new Button2("retour", 13);
            retour.setBounds(0, 0, 100, 30);
            retour.addActionListener(
                    (event) -> {
                        model.getTrh().terminate();
                        MenuCarcassonne m = new MenuCarcassonne(frame);
                        frame.setContentPane(m);
                        frame.revalidate();
                    });
            add(retour);
            
            vitesse = new Button2(model.getNameTempo(), 20);
            vitesse.setBounds(boardwidth - 100, 30, 100, 30);
            vitesse.addActionListener((event) -> {
                switch (vitesse.getText()) {
                    case " x 1 ":
                        model.setTempo(700);
                        vitesse.setText(" x 2 ");
                        break;
                    case " x 2 ":
                        model.setTempo(300);
                        vitesse.setText(" x 3 ");
                        break;
                    default:
                        model.setTempo(2000);
                        vitesse.setText(" x 1 ");
                        break;
                }
                System.out.println(model.getTempo());
            });
            add(vitesse);

            aQuiLeTour = new labelAquiLeTour();
            aQuiLeTour.setBounds(0, height * 10 / 100, boardwidth, 50);
            add(aQuiLeTour);

            JLabel tuileTxtlabel = new JLabel(
                    "<html><h1><strong><font color = 'white'> Tuile à jouer  : </strong></html>", JLabel.CENTER);
            tuileTxtlabel.setBounds(0, height * 20 / 100, boardwidth, 30);
            add(tuileTxtlabel);

            tuileActuelle.removeAll();
            tuileActuelle.setLayout(null);
            tuileActuelle = new JPanel() {

                @Override
                public void paint(Graphics g) {
                    super.paint(g);
                    try {
                        model.tuileEnJeu.getIcon2().paintIcon(this, g, 0, 0);
                    } catch (Exception e) {
                        setFinDePartie("");
                    }
                }
            };
            tuileActuelle.setBackground(Color.green);
            tuileActuelle.setBounds(boardwidth / 2 - 50, height * 25 / 100, 105, 105);
            add(tuileActuelle);

            tounerTuile.addActionListener((event) -> {
                controler.tourneActualTuile();
            });
            tounerTuile.setBounds(boardwidth / 2 - 50, height * 25 / 100 + 120, 100, 25);
            add(tounerTuile);

            abandonner = new Button2("Abandonner", 13);
            abandonner.addActionListener(event -> controler.giveUp());
            abandonner.setBounds(boardwidth / 2 - 50 - 150, height * 25 / 100 + 50, 120, 25);
            add(abandonner);

            defauser = new Button2("Defausser", 13);
            defauser.addActionListener(event -> {
                controler.defausser();
            });
            defauser.setBounds(boardwidth / 2 - 50 + 150, height * 25 / 100 + 50, 100, 25);
            add(defauser);

            sauvegarder = new Button2("Sauvegarder", 13);
            sauvegarder.setBounds(350, 0, 200, 30);
            sauvegarder.addActionListener(event -> {
                File file = new File("bin/carcassonne/Sauvegarde/sauvegarde.data");
                file.delete();
                try {
                    FileOutputStream fos = new FileOutputStream("bin/carcassonne/Sauvegarde/sauvegarde.data");
                    ObjectOutputStream oos = new ObjectOutputStream(fos);
                    GamedataCarcassonne data = new GamedataCarcassonne(model);
                    oos.writeObject(data);
                    oos.close();
                    fos.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
            add(sauvegarder);

            /*
             * JLabel score = new
             * JLabel("<html><h1><strong><font color = 'white'>Score global  : </strong></html>"
             * ,
             * JLabel.CENTER);
             * score.setBounds(0, height * 47 / 100, boardwidth, 30);
             * add(score);
             * 
             * JPanel scoreboard = new JPanel(new GridLayout(4, 1));
             * scoreboard.setOpaque(false);
             * scoreboard.setMinimumSize(new Dimension(700, 700));
             */

            joueurslabel = new HashMap<Joueur, JLabel>();
            for (Joueur j : model.joueurs) {
                joueurslabel.put(j, new JLabel());
            }
            gbc.insets = new Insets(10, 0, 0, 0);
            for (Joueur j : joueurslabel.keySet()) {
                joueurslabel.get(j).setText(j.getNom() + " : " + j.getScore());
                joueurslabel.get(j).setPreferredSize(new Dimension(200, 100));
                joueurslabel.get(j).setBorder(new EmptyBorder(10, 10, 10, 10));
                joueurslabel.get(j).setHorizontalAlignment(SwingConstants.CENTER);
                // scoreboard.add(joueurslabel.get(j));
            }

            // scoreboard.setBounds(0, height * 50 / 100, boardwidth, 200);
            // add(scoreboard);

            panMeempls = new JPanel();
            panMeempls.setVisible(false);
            panMeempls.setLayout(null);
            panMeempls.setBounds(0, height * 75 / 100, boardwidth + 20, 100);
            panMeempls.setOpaque(false);
            panMeempls.setBackground(Color.black);

            placeMeeples = new labelPlaceMeeples();
            placeMeeples.setBounds(0, 0, boardwidth, 40);

            non.setBounds(210, 40, 100, 25);


            non.addActionListener((event) -> {
                controler.nonMeeples();
            });
            panMeempls.add(placeMeeples);
            add(panMeempls);

            panMeempls.add(non);

            meeplesRestant = new meeplesRestant();
            meeplesRestant.setBounds(0, height * 55 / 100, boardwidth + 20, 100);
            add(meeplesRestant);

            previousAct = new labelPreviousAction();
            previousAct.setBounds(0, height * 87 / 100, boardwidth, 50);
            add(previousAct);
        }
    }

    public class labelPlaceMeeples extends JLabel {
        labelPlaceMeeples() {
            super("<html><h3><strong><font color = 'white'> Voulez-vous placer " +
                    "un Meeples ? </strong></html>", JLabel.CENTER);
        }
    }

    class labelAquiLeTour extends JLabel {
        labelAquiLeTour() {
            super("<html><h1><strong><font color = 'white'>" + model.joueurActuel.getNom()
                    + " a votre tour de jouer :  </strong></html>", JLabel.CENTER);
        }

        void refreshAquiLeTour() {
            this.setText("<html><h1><strong><font color = 'white'>" + model.joueurActuel.getNom()
                    + " a votre tour de jouer :  </strong></html>");
        }
    }

    class meeplesRestant extends JLabel {
        meeplesRestant() {
            super("<html><h3><strong><font color = 'white'>Il vous reste "
                    + ((JoueurCarcassonne) model.joueurActuel).getListMeeples().size()
                    + " Meeples</strong></html>", JLabel.CENTER);
        }

        void refreshmeeplesRestant() {
            this.setText("<html><h3><strong><font color = 'white'>Il vous reste "
                    + ((JoueurCarcassonne) model.joueurActuel).getListMeeples().size()
                    + " Meeples</strong></html>");
        }
    }

    public class labelPreviousAction extends JLabel {
        labelPreviousAction() {
            super("<html><h3><strong><font color = 'white'>Debut de la partie ! </strong></html>", JLabel.CENTER);
        }

        public void refreshPreviousAction(Joueur j, ActionJoueur act, Coordonnee coord) {
            String res = "<html><h3><strong><font color = 'white'>" + j.getNom() + " à ";
            switch (act) {
                case Placer:
                    res += " placer une tuile en (" + coord.px + " " + coord.py + ").";
                    break;
                case Defausser:
                    res += " defausser sa carte.";
                    break;
                case GiveUp:
                    res += "à abandonner.";
                    break;
                default:
                    ;
            }
            res += " </strong></html>";
            this.setText(res);
        }
    }

    public void setFinDePartie(String m) {
        frame.setLayout(new BorderLayout());
        this.frame.setContentPane(new finDePartiePane(m));
        frame.repaint();
        frame.revalidate();
    }

    public class finDePartiePane extends JPanel {
       private JLabel vainqueur;

        transient Image bg = Toolkit.getDefaultToolkit().getImage("src/Images/lack.jpg");

        @Override
        public void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(bg, 0, 0, null);
            this.repaint();
        }

        public JPanel getTuileActuelle() {
            return tuileActuelle;
        }

        finDePartiePane(String n) {
            this.setLayout(null);

            add(retour);

            vainqueur = new JLabel("<html><h1><strong>" + n + "</strong></html>", JLabel.CENTER);
            vainqueur.setForeground(Color.white);

            vainqueur.setBounds(0, height / 4, boardwidth + platwidth, 50);
            frame.revalidate();
            frame.repaint();

            this.add(vainqueur);
        }
    }

}
