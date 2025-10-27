package model;
import java.awt.Component;
import java.awt.Graphics2D;
import java.awt.Graphics;
import java.awt.RenderingHints;
import java.io.Serializable;

import javax.swing.Icon;
import javax.swing.ImageIcon;


public class RotatedIcon implements Icon, Serializable{
	private static final long serialVersionUID = 6529685098267757690L;
	private Icon icon;
	private ImageIcon image;

	private double degrees;
	
	public RotatedIcon(ImageIcon icon) {
		this(icon, 0);
		this.image = icon;
	}
	
	public RotatedIcon(Icon icon, double degrees) {
		this.icon = icon;
		this.degrees = degrees;
	}

	public ImageIcon getImage() {
		return image;
	}

	public Icon getIcon() {
		return icon;
	}

	
	public double getDegrees() {
		return degrees;
	}

	public void setDegrees(double degrees) {
		this.degrees = degrees;
	}

	@Override
	public int getIconWidth() {
			double radians = Math.toRadians(degrees);
			double sin = Math.abs(Math.sin(radians));
			double cos = Math.abs(Math.cos(radians));
			int width = (int) Math.floor(icon.getIconWidth() * cos + icon.getIconHeight() * sin);
			return width;
		
	}

	@Override
	public int getIconHeight() {
			double radians = Math.toRadians(degrees);
			double sin = Math.abs(Math.sin(radians));
			double cos = Math.abs(Math.cos(radians));
			int height = (int) Math.floor(icon.getIconHeight() * cos + icon.getIconWidth() * sin);
			return height;
		
	}

	@Override
	public void paintIcon(Component c, Graphics g, int x, int y) {
		Graphics2D g2 = (Graphics2D) g.create();

		int cWidth = icon.getIconWidth() / 2;
		int cHeight = icon.getIconHeight() / 2;

		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2.setClip(x, y, getIconWidth(), getIconHeight());
		g2.translate((getIconWidth() - icon.getIconWidth()) / 2, (getIconHeight() - icon.getIconHeight()) / 2);
		g2.rotate(Math.toRadians(degrees), x + cWidth, y + cHeight);
		icon.paintIcon(c, g2, x, y);

		g2.dispose();
	}
}
