package viewmodel;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.event.MouseInputListener;

public class ButtonMeeples extends JButton {
    Font font;

    public ButtonMeeples(){
        super("");
        setBackground(new Color(6,64,122,220));
        setFocusPainted(false);
        setBorderPainted(true);
        this.addMouseListener(new MouseInputListener() {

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
                setBackground(new Color(6,64,122,70));
                
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setBackground(new Color(6,64,122,220));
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
    }

    public void setmeeple(){
        this.setIcon(new ImageIcon(""));
        this.setEnabled(false);
        this.setOpaque(false);
    }

}
