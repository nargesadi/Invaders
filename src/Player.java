
import java.awt.Color;
import java.awt.Graphics;


public class Player extends MovingObject{
    
    public Player(int xCenter, int y) {
        super(xCenter-10, y, 20, 20, Color.BLUE);
    }
    public void setNewXCenter(int xCenter , int width){
      
       if(xCenter-10 >= 0  &&   xCenter+10 <= width) {
           setX(xCenter);
       
       }
       
    }
     public void draw(Graphics g){
        g.setColor(Color.BLUE);
        g.drawLine(getX(), getY(), getX()-10, getY()+20);
        g.drawLine( getX()-10, getY()+20, getX()+10, getY()+20);
        g.drawLine( getX()+10, getY()+20, getX(), getY());
    }
}
