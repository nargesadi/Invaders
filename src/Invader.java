
import java.awt.Color;
import java.awt.Graphics;

public class Invader extends MovingObject {

    public Invader(int x, int y) {
        super(x, y, 20, 20, null);
        setColor(getRandomColor());
    }

    public Color getRandomColor() {
        int r = (int) (Math.random() * 256);
        int g = (int) (Math.random() * 256);
        int b = (int) (Math.random() * 256);
        return new Color(r, g, b);
    }

    public boolean collidesWith(MovingObject mo) {

        return (mo.getX() + mo.getWidth() >= getX()// right edge of mo >= left edge of invader
                && mo.getX() < getX() + getWidth() // left edge of mo < right edge of invader
                && mo.getY() + mo.getHeight() >= getY() // bottom edge of mo >= top edge of invader
                && mo.getY() < getY() + getHeight());	// top edge of mo < bottom edge of invader
    }

    public void draw(Graphics g) {
        super.draw(g);
        g.drawOval(getX(), getY(), 20, 20);
        g.drawLine(getX() + 10, getY(), getX() + 10, getY() + 20);
        g.drawLine(getX(), getY() + 10, getX() + 20, getY() + 10);
        g.drawLine(getX() + 20, getY(), getX(), getY() + 20);
        g.drawLine(getX(), getY(), getX() + 20, getY() + 20);
    }
}
