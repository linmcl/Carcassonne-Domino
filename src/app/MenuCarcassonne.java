package app;

import carcassonne.JeuCarcassonne;
import carcassonne.CouleurJoueur.Bleu;
import carcassonne.CouleurJoueur.Jaune;
import carcassonne.CouleurJoueur.Rouge;
import carcassonne.CouleurJoueur.Vert;
import carcassonne.MVC.CarcassonneControler;
import carcassonne.MVC.JeuCarcassonneModel;
import carcassonne.MVC.JeuCarcassonneView;
import carcassonne.Sauvegarde.GamedataCarcassonne;
import utilitaire.Shufflable;
import viewmodel.Button3;
import javax.swing.*;

import java.awt.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.NoSuchElementException;

public class MenuCarcassonne extends JPanel {
    // Background
    private JButton retour;
    private JButton loadSave;
    private JButton removeSave;
    private transient Image bg = Toolkit.getDefaultToolkit().getImage("src/Images/carcassonneBackGround.jpg");

    Toolkit dim = Toolkit.getDefaultToolkit();
    private int height = Launcher.height;
    private int width = Launcher.width;

    private JeuCarcassonneModel model;

    GridBagConstraints gbc = new GridBagConstraints();

    private JPanel paneJoueurs = new JPanel();

    public MenuCarcassonne(JFrame frame) {
        this.model = new JeuCarcassonneModel();
        this.setLayout(null);
        paneJoueurs = new PaneJoueur(frame);
        paneJoueurs.setOpaque(false);
        File file = new File("bin/carcassonne/Sauvegarde/sauvegarde.data");

        retour = new Button3("retour");
        loadSave = new Button3("Charge Sauvegarde");
        loadSave.setBounds(width - 200, 0, 200, 30);

        if (!file.exists()) {
            loadSave.setEnabled(false);
        }

        loadSave.addActionListener((event) -> {
            if (file.exists()) {
                try {
                    FileInputStream fis = new FileInputStream(file);
                    ObjectInputStream ois = new ObjectInputStream(fis);
                    GamedataCarcassonne data = (GamedataCarcassonne) ois.readObject();
                    ois.close();
                    fis.close();

                    CarcassonneControler controler = new CarcassonneControler();
                    JeuCarcassonneModel model = data.getModel();
                    controler.setModel(model);
                    model.setControler(controler);
                    model.setJoueurActuel(data.getModel().getJoueurs().getFirst());
                    JeuCarcassonneView view = new JeuCarcassonneView(frame, model, controler);
                    model.setView(view);
                    controler.setView(view);

                    model.rewriteImage();
                    JeuCarcassonne jeu = new JeuCarcassonne(model, view, controler);
                    jeu.start();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

        });
        removeSave = new Button3("Supprime Sauvegarde");
        removeSave.setBounds(width - 200, 40, 200, 30);
        removeSave.addActionListener(
                (event) -> {
                    if (file.exists()) {
                        file.delete();
                        loadSave.setEnabled(false);
                    }
                });

        if (file.exists()) {

        } else {
            loadSave.setEnabled(false);
        }

        retour.setBounds(0, 0, 100, 30);
        retour.addActionListener(
                (event) -> {
                    Menu m = new Menu(frame);
                    frame.setContentPane(m);
                    frame.revalidate();
                });
        this.add(loadSave);
        this.add(removeSave);
        this.add(retour);
        this.add(paneJoueurs);
        frame.repaint();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(bg, 0, 0, null);
        this.repaint();
    }

    public class PaneJoueur extends JPanel {

        GridBagConstraints gbc = new GridBagConstraints();

        private JButton player1 = new Button3("Joueur BLEU");
        private JButton player2 = new Button3("Joueur ROUGE");
        private JButton player3 = new Button3("NONE");
        private JButton player4 = new Button3("NONE");
        private JButton play = new Button3("JOUER");

        public PaneJoueur(JFrame frame) {
            this.setOpaque(false);
            this.setLayout(new GridBagLayout());
            this.setBounds(700, 140, width / 6, 7 * height / 9);

            JPanel buttons = new JPanel(new GridBagLayout());
            buttons.setOpaque(false);
            buttons.setMinimumSize(new Dimension(700, 600));
            gbc.weightx = 1;

            // player1
            gbc.gridx = 0;
            gbc.gridy = 1;
            gbc.gridwidth = 2;
            gbc.insets = new Insets(0, 0, 10, 0);

            model.setAPlayer(0, false, 0, false, new Bleu());
            player1.addActionListener((event) -> {
                switch (player1.getText()) {
                    case "Joueur BLEU":
                        model.setAPlayer(0, true, 0, false, new Bleu());
                        player1.setText("AI 1");
                        break;
                    case "AI 1":
                        model.setAPlayer(0, true, 0, true, null);
                        player1.setText("NONE");
                        break;
                    default:
                        model.setAPlayer(0, false, 0, false, new Bleu());
                        player1.setText("Joueur BLEU");
                        break;
                }
            });

            player1.setBorder(null);
            player1.setPreferredSize(new Dimension(170, 60));
            buttons.add(player1, gbc);

            // player2
            gbc.gridx = 0;
            gbc.gridy++;

            model.setAPlayer(1, false, 0, false, new Rouge());
            player2.addActionListener((event) -> {
                switch (player2.getText()) {
                    case "Joueur ROUGE":
                        model.setAPlayer(1, true, 0, false, new Rouge());
                        player2.setText("AI 2");
                        break;
                    case "AI 2":
                        model.setAPlayer(1, true, 0, true, null);
                        player2.setText("NONE");
                        break;
                    default:
                        model.setAPlayer(1, false, 0, false, new Rouge());
                        player2.setText("Joueur ROUGE");
                        break;
                }
            });
            player2.setPreferredSize(new Dimension(170, 60));
            player2.setBorder(null);
            buttons.add(player2, gbc);

            // player3
            gbc.gridx = 0;
            gbc.gridy++;

            model.setAPlayer(2, false, 0, true, null);
            player3.addActionListener((event) -> {
                switch (player3.getText()) {
                    case "Joueur VERT":
                        model.setAPlayer(2, true, 0, false, new Vert());
                        player3.setText("AI 3");
                        break;
                    case "AI 3":
                        model.setAPlayer(2, true, 0, true, null);
                        player3.setText("NONE");
                        break;
                    default:
                        model.setAPlayer(2, false, 0, false, new Vert());
                        player3.setText("Joueur VERT");
                        break;
                }
            });
            player3.setPreferredSize(new Dimension(170, 60));
            player3.setBorder(null);
            buttons.add(player3, gbc);

            // player4
            gbc.gridx = 0;
            gbc.gridy++;

            model.setAPlayer(3, false, 0, true, null);
            player4.addActionListener((event) -> {
                switch (player4.getText()) {
                    case "Joueur JAUNE":
                        model.setAPlayer(3, true, 0, false, new Jaune());
                        player4.setText("AI 4");
                        break;
                    case "AI 4":
                        model.setAPlayer(3, true, 0, true, null);
                        player4.setText("NONE");
                        break;
                    default:
                        model.setAPlayer(3, false, 0, false, new Jaune());
                        player4.setText("Joueur JAUNE");
                        break;
                }
                this.revalidate();
                this.repaint();
            });
            player4.setPreferredSize(new Dimension(170, 60));
            player4.setBorder(null);
            buttons.add(player4, gbc);

            gbc.gridx = 0;
            gbc.gridy = 0;
            this.add(buttons, gbc);

            // jouer
            gbc.gridx = 0;
            gbc.gridy = 1;
            gbc.gridwidth = 2;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            play.addActionListener((event) -> {
                try {
                    Shufflable.shuffle(model.getJoueursSetupTab());
                    model.setJoueurs(model.getJoueursSetupTab().tabToList());
                    CarcassonneControler controler = new CarcassonneControler();
                    controler.setModel(model);
                    model.setControler(controler);
                    model.setJoueurActuel(model.getJoueurs().getFirst());
                    JeuCarcassonneView view = new JeuCarcassonneView(frame, model, controler);
                    model.setView(view);
                    controler.setView(view);
                    JeuCarcassonne jeu = new JeuCarcassonne(model, view, controler);
                    jeu.start();
                } catch (NoSuchElementException e) {
                    System.out.println("Veuillez selectionnez au moins 1 joueur");
                }
            });

            play.setPreferredSize(new Dimension(200, 70));
            play.setBorder(null);
            this.add(play, gbc);

        }
    }

}
