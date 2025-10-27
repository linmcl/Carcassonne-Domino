 

public class Menu extends JPanel {
    private JButton game1;
    private JButton game2;
    private int height = Launcher.height;
    private int width = Launcher.width;
    private JLabel title;

    // background
    private Image img = Toolkit.getDefaultToolkit().getImage("src/Images/rsz_linehexawp.jpg");

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(img, 0, 0, null);
        this.repaint();
    }
    //////////// :

    public Menu(JFrame frame) {
        title = new JLabel("DOMINO / CARCASONNE", JLabel.CENTER);
        title.setFont(new Font("Tahoma", Font.BOLD, 80));
        title.setForeground(new Color(30, 30, 30, 200));
        title.setBounds(0, 6 * height / 30, width, 80);
        add(title);

        this.setOpaque(false);
        this.setLayout(null);
        game1 = new Button1("Carcasonne ");
        game1.setBounds(width / 2 - 300 / 2, 5 * height / 10, 300, 80);
        game1.addActionListener(
                (event) -> {
                    MenuCarcassonne m = new MenuCarcassonne(frame);
                    frame.setContentPane(m);
                    frame.revalidate();
                });
        this.add(game1);
        game2 = new Button1("Domino");
        game2.setBounds(width / 2 - 300 / 2, 7 * height / 10, 300, 80);
        game2.addActionListener(
                (event) -> {
                    MenuDomino m = new MenuDomino(frame);
                    frame.setContentPane(m);
                    frame.revalidate();

                });
        this.add(game2, -1);

        frame.repaint();
        frame.revalidate();
    }

}
