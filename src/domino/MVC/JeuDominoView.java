package domino.MVC;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import app.Launcher;
import app.Menu;
import model.ActionJoueur;
import model.Coordonnee;
import model.Joueur;
import viewmodel.Button2;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;

import domino.TuileDominoCarre;

public class JeuDominoView extends JPanel {

    int height = Launcher.height;
    int platwidth = Launcher.width * 6 / 10;
    int boardwidth = Launcher.width * 4 / 10;

    JeuDominoModel model; // model du jeu
    DominoControler controler; // controler du jeu
    public JFrame frame; // frame general

    JScrollPane plateauview; // Pane du plateau
    JPanel plateauInnerview = new JPanel() {
        Image bg = Toolkit.getDefaultToolkit().getImage("src/Images/cerf.png");

        @Override
        public void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(bg, 0, 0, null);
            this.repaint();
        }
    };
    interfaceviewPlayer interfaceview; // Pane des info utilisateurs

    Map<Joueur, JLabel> joueurslabel; //
    protected JPanel actualTuile;
    JButton turnActualTuile;
    JButton defauser;
    JButton abandonner;
    JButton retour;
    JButton vitesse;
    labelAquiLeTour aQuiLeTour;
    ScordBoard scoreboard;
    public labelPreviousAction previousAct;

    public JeuDominoView(JFrame frame, JeuDominoModel model, DominoControler controler) {
        this.model = model;
        this.frame = frame;
        this.controler = controler;
        this.setLayout(null);
        if (model != null) {
            plateauview = new JScrollPane(plateauInnerview);
            plateauview.addMouseMotionListener(null);
            plateauview.setBounds(boardwidth + 1, 0, platwidth - 15, height - 35);
            this.add(plateauview);
            interfaceview = new interfaceviewPlayer();
            interfaceview.setBounds(0, 0, boardwidth, height);
            this.add(interfaceview);
            this.setOpaque(false);
            plateauInnerview.setOpaque(false);
            plateauview.setOpaque(false);
            JeuDominoView.this.refreshAll();
        }
    }

    public void setModel(JeuDominoModel jeu) {
        this.model = jeu;

    }

    class interfaceviewPlayer extends JPanel {
        Image bg = Toolkit.getDefaultToolkit().getImage("src/Images/lack.jpg");

        @Override
        public void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(bg, 0, 0, null);
            this.repaint();
        }

        public JPanel getActualTuile() {
            return actualTuile;
        }

        interfaceviewPlayer() {

            this.setOpaque(false);
            setLayout(null);

            retour = new Button2("retour", 20);
            retour.setBounds(0, 0, 100, 30);
            retour.addActionListener(
                    (event) -> {
                        model.getTrh().terminate();
                        Menu m = new Menu(frame);
                        frame.setContentPane(m);
                        frame.revalidate();

                    });
            add(retour);

            vitesse = new Button2(" x 1 ", 20);
            vitesse.setBounds(boardwidth - 100, 0, 100, 30);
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
            });
            add(vitesse);

            aQuiLeTour = new labelAquiLeTour();
            aQuiLeTour.setBounds(0, height * 10 / 100, boardwidth, 50);
            add(aQuiLeTour);

            JLabel tuileTxtlabel = new JLabel(
                    "<html><h1><strong><font color = 'white'> Tuile à jouer  : </strong></html>", JLabel.CENTER);
            tuileTxtlabel.setBounds(0, height * 20 / 100, boardwidth, 30);
            add(tuileTxtlabel);

            actualTuile = new JPanel();
            actualTuile.setPreferredSize(new Dimension(80, 80));
            actualTuile.setBackground(new Color(205, 205, 205, 230));
            model.tuileEnjeu.affichageModel(actualTuile, new Color(33, 33, 33));
            actualTuile.setBounds(boardwidth / 2 - 50, height * 25 / 100, 100, 100);
            add(actualTuile);

            turnActualTuile = new Button2("Tourner >", 13);
            turnActualTuile.addActionListener(event -> {
                controler.tourneActualTuile();
            });

            turnActualTuile.setBounds(boardwidth / 2 - 50, height * 25 / 100 + 120, 100, 25);
            add(turnActualTuile);

            abandonner = new Button2("Abandonner", 13);
            abandonner.addActionListener(event -> controler.giveUp());
            abandonner.setBounds(boardwidth / 2 - 50 - 175, height * 25 / 100 + 50, 125, 25);
            add(abandonner);

            defauser = new Button2("Defausser", 13);
            defauser.addActionListener(event -> {
                controler.defausser();
            });
            defauser.setBounds(boardwidth / 2 - 50 + 150, height * 25 / 100 + 50, 100, 25);
            add(defauser);

            JLabel score = new JLabel("<html><h1><strong><font color = 'white'>Score global  : </strong></html>",
                    JLabel.CENTER);
            score.setBounds(0, height * 47 / 100, boardwidth, 30);
            add(score);

            scoreboard = new ScordBoard();
            scoreboard.setBounds(0, height * 55 / 100, boardwidth, 200);
            add(scoreboard);

            previousAct = new labelPreviousAction();
            previousAct.setBounds(0, height * 85 / 100, boardwidth, 50);
            add(previousAct);

        }
    }

    class ScordBoard extends JPanel {
        ScordBoard() {
            this.setLayout(new GridLayout(4, 1));
            this.setOpaque(false);
            this.setMinimumSize(new Dimension(700, 700));
            GridBagConstraints gbc = new GridBagConstraints();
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
                add(joueurslabel.get(j));
            }
        }
    }

    class labelAquiLeTour extends JLabel {
        labelAquiLeTour() {
            super("<html><h1><strong><font color = 'white'>" + model.actualJoueur.getNom()
                    + " a votre tour de jouer :  </strong></html>", JLabel.CENTER);
        }

        private void refreshAquiLeTour() {
            this.setText("<html><h1><strong><font color = 'white'>" + model.actualJoueur.getNom()
                    + " a votre tour de jouer :  </strong></html>");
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

    private void refreshJoueurLabel() {
        for (Joueur j : joueurslabel.keySet()) {
            joueurslabel.get(j)
                    .setText("<html><font color = 'white'>" + j.getNom() + " :  " + j.getScore() + "</html>");
            joueurslabel.get(j).setPreferredSize(new Dimension(200, 50));
            joueurslabel.get(j).setBorder(new EmptyBorder(10, 10, 10, 10));
        }
    }

    public void refreshAll() {

        this.affichagePlateauModel(plateauInnerview, frame, interfaceview.getActualTuile());
        model.tuileEnjeu.affichageModel(actualTuile, new Color(33, 33, 33));
        aQuiLeTour.refreshAquiLeTour();
        refreshJoueurLabel();
        frame.revalidate();
        frame.repaint();
    }

    public void affichagePlateauModel(JPanel res, JFrame frame, JPanel actualTuile) {
        Map<Coordonnee, JButton> posableButton = new HashMap<Coordonnee, JButton>();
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
                        tmp.setPreferredSize(new Dimension(80, 80));

                        tmp.setBackground(new Color(140, 140, 140, 200));

                        tmp = ((TuileDominoCarre) model.plateau.plat.get(new Coordonnee(x, y)).tuile)
                                .affichageModel(tmp, Color.white);
                        tmp.setForeground(Color.white);
                        res.add(tmp, gbc);
                    } else {
                        posableButton.put(new Coordonnee(x, y), new JButton(new Coordonnee(x, y).toString()));
                        JButton bt = posableButton.get(new Coordonnee(x, y));
                        bt.setForeground(Color.white);
                        bt.setBackground(new Color(234, 234, 234, 20));
                        bt.setPreferredSize(new Dimension(80, 80));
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
        }
    }

    public class finDePartiePane extends JPanel {
        private JLabel vainqueur;

        Image bg = Toolkit.getDefaultToolkit().getImage("src/Images/lack.jpg");

        @Override
        public void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(bg, 0, 0, null);
            this.repaint();
        }

        public JPanel getActualTuile() {
            return actualTuile;
        }

        finDePartiePane(String n) {
            this.setLayout(null);

            add(retour);

            vainqueur = new JLabel("<html><h1><strong>" + n + "</strong></html>", JLabel.CENTER);
            vainqueur.setForeground(Color.white);

            vainqueur.setBounds(0, height / 4, boardwidth + platwidth, 50);
            JPanel scoreboard = new JPanel(new GridLayout(4, 1));
            scoreboard.setBounds(1370 / 2 - 350, height / 3, 700, 300);
            for (Joueur j : joueurslabel.keySet()) {
                joueurslabel.get(j).setText(j.getNom() + " : " + j.getScore());
                joueurslabel.get(j).setForeground(Color.white);
                joueurslabel.get(j).setBorder(new EmptyBorder(10, 10, 10, 10));
                joueurslabel.get(j).setHorizontalAlignment(SwingConstants.CENTER);
                scoreboard.add(joueurslabel.get(j));
            }
            frame.revalidate();
            frame.repaint();
            scoreboard.setOpaque(false);
            this.add(scoreboard);

            this.add(vainqueur);
        }
    }

    public void setFinDePartie(String m) {
        frame.setLayout(new BorderLayout());
        this.frame.setContentPane(new finDePartiePane(m));
        frame.repaint();
        frame.revalidate();
    }
}
