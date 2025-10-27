package viewmodel;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.event.MouseInputListener;

public class Button3 extends JButton {
    Font font;

    public Button3(String m){
        super(m);
        setBackground(new Color(6,64,122,220));
        setForeground(new Color(250,164,6));
        setFocusPainted(false);
        setBorderPainted(true);
        font = new Font("Monotype Corsiva", Font.BOLD, 18);
        this.setFont(font);
        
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
                setBackground(new Color(36,64,140,240));
                setBorderPainted(true);
                setBorder(BorderFactory.createLineBorder(new Color(250,164,6,200)));
                
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setBorderPainted(false);
                setBackground(new Color(6,64,140,220));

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

}
