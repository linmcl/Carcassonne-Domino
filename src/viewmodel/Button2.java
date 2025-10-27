package viewmodel;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseEvent;

import javax.swing.JButton;
import javax.swing.event.MouseInputListener;

public class Button2 extends JButton {
    
    public Button2(String m,int fontsize){
        super(m);
        setBackground(new Color(100,100,100,70));
        setForeground(new Color(230,230,230));
        setFocusPainted(false);
        setBorderPainted(false);
        setFont(new Font("Tahoma", Font.BOLD, fontsize));
        MouseInputListener p =  new MouseInputListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // TODO Auto-generated method stub
            }

            @Override
            public void mousePressed(MouseEvent e) {
                
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                // TODO Auto-generated method stub
                
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                setBackground(new Color(160,160,160,70));
                
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setBackground(new Color(100,100,100,70));
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                // TODO Auto-generated method stub
                
            }

            @Override
            public void mouseMoved(MouseEvent e) {
                
            }
            
            
        };
        this.addMouseMotionListener(p);
        this.addMouseListener(p);
    }

}
