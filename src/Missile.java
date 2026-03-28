
import java.awt.Color;
import java.awt.Graphics;


public class Missile extends MovingObject{
  

    public Missile(int xCenter, int y) {
        super(xCenter-5/2, y, 5, 8, Color.red);
    }
    
    public void draw(Graphics g){
      g.setColor(Color.red);
      g.fillRect(getX()-5/2, getY(), 5, 8);  
    }
}
