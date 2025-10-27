package app;

import java.awt.*;
import java.util.NoSuchElementException;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

import domino.JeuDomino;
import domino.MVC.DominoControler;
import domino.MVC.JeuDominoModel;
import domino.MVC.JeuDominoView;
import utilitaire.Shufflable;
import viewmodel.Button1;

public class MenuDomino extends JPanel {
    JButton retour;
    JPanel selectPlayer;
    JeuDominoModel model;
    int height = Launcher.height;
    int width = Launcher.width;

    // background
    Image banner = Toolkit.getDefaultToolkit().getImage("src/Images/rsz_linehexawp.jpg");

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(banner, 0, 0, null);

        this.repaint();
    }
    //////////// :

    MenuDomino(JFrame frame) {
        model = new JeuDominoModel();
        this.setLayout(null);
        selectPlayer = new SetPlayerPane(frame);
        selectPlayer.setBounds(0, 5 * height / 30, width, 7 * height / 9);
        this.add(selectPlayer);

        retour = new Button1("retour");
        retour.setBounds(0, 0, 100, 30);
        retour.addActionListener(
                (event) -> {
                    Menu m = new Menu(frame);
                    frame.setContentPane(m);
                    frame.revalidate();
                });
        this.add(retour);
        frame.repaint();
    }

    class SetPlayerPane extends JPanel {
        JButton play1;
        JButton play2;
        JButton play3;
        JButton play4;
        JButton play;
        JLabel title;

        SetPlayerPane(JFrame frame) {
            this.setOpaque(false);
            setLayout(null);

            GridBagConstraints gbc = new GridBagConstraints();

            title =new JLabel("Configurez vos Joueurs",JLabel.CENTER);
            title.setFont(new Font("Tahoma", Font.BOLD, 30));
            title.setForeground(new Color(30,30,30,200));
            title.setBounds(0,0,width,60);
            this.add(title);
            
            JPanel buttons = new JPanel(new GridBagLayout());
            buttons.setOpaque(false);
            buttons.setBounds(0, -130, width, height);
            // set player 1
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.gridwidth = 2;
            gbc.insets = new Insets(10, 0, 0, 0);
            play1 = new Button1("Joueur 1");
            model.setAPlayer(0, false, 1, false);
            play1.addActionListener(new PlayerActionListener(0, play1, model,this));
            play1.setPreferredSize(new Dimension(150, 50));
            play1.setBorder(new EmptyBorder(10, 10, 10, 10));
            buttons.add(play1, gbc);
            // set player 2
            gbc.gridx = 0;
            gbc.gridy++;
            gbc.insets = new Insets(10, 0, 0, 0);
            play2 = new Button1("Joueur 2");
            model.setAPlayer(1, false, 1, false);
            play2.addActionListener(new PlayerActionListener(1, play2, model,this));
            play2.setPreferredSize(new Dimension(150, 50));
            play2.setBorder(new EmptyBorder(10, 10, 10, 10));
            buttons.add(play2, gbc);
            // set player 3
            gbc.gridx = 0;
            gbc.gridy++;
            gbc.insets = new Insets(10, 0, 0, 0);
            play3 = new Button1("NONE ");
            model.setAPlayer(2, false, 1, true);

            play3.addActionListener(new PlayerActionListener(2, play3, model,this));
            play3.setPreferredSize(new Dimension(150, 50));
            play3.setBorder(new EmptyBorder(10, 10, 10, 10));
            buttons.add(play3, gbc);
            // set player 4
            gbc.gridx = 0;
            gbc.gridy++;
            gbc.insets = new Insets(10, 0, 0, 0);
            play4 = new Button1("NONE ");
            model.setAPlayer(3, false, 1, true);
            play4.addActionListener(new PlayerActionListener(3, play4, model,this));
            play4.setPreferredSize(new Dimension(150, 50));
            play4.setBorder(new EmptyBorder(10, 10, 10, 10));
            buttons.add(play4, gbc);
            add(buttons);

            play = new Button1("PLAY");
            play.addActionListener((event) -> {

                try {
                    Shufflable.shuffle(model.getJoueurSetuptab());
                    model.setJoueurs(model.getJoueurSetuptab().tabToList());
                    DominoControler controler = new DominoControler();
                    controler.setModel(model);
                    model.setControler(controler);
                    model.setActualJoueur(model.getJoueurs().getFirst());
                    JeuDominoView view = new JeuDominoView(frame, model, controler);
                    model.setView(view);
                    controler.setView(view);
                    JeuDomino jeu = new JeuDomino(model, view, controler);
                    jeu.start();
                } catch (NoSuchElementException e) {
                    System.out.println("Veuillez selectionnez au moins 1 joueur");
                }

            });
            play.setBounds(width/2-200/2,400,200,70);
            this.add(play);
        }
    }

}

class PlayerActionListener implements ActionListener {
    JButton j;
    int playerN;
    JeuDominoModel model;
    JPanel m ;

    PlayerActionListener(int playerNumber, JButton j, JeuDominoModel model,JPanel m ) {
        this.j = j;
        playerN = playerNumber;
        this.model = model;
        this.m=m;
    }

    public void actionPerformed(ActionEvent e) {
        if (j.getText().equals("Joueur " + (playerN+1))) {
            model.setAPlayer(playerN, true, 1, false);
            j.setText("AI " + (playerN+1));
        }

        else if (j.getText().equals("AI " + (playerN+1))) {
            model.setAPlayer(playerN, true, 2, false);
            j.setText("AI+ " + (playerN+1));

        } else if (j.getText().equals("AI+ " + (playerN+1))) {
            model.setAPlayer(playerN, true, 1, true);
            j.setText("NONE");
        }

        else {
            model.setAPlayer(playerN, false, 1, false);
            j.setText("Joueur " + (playerN+1));

        }
        m.revalidate();
        m.repaint();
    }


}
