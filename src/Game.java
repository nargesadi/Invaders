
import java.awt.Graphics;
import java.util.ArrayList;

public class Game {

    private Player player;
    private Missile missile;
    private int score = 0, width, height, invaderXSpeed = 5, invaderYSpeed = 10, missilSpeeed = 10;
    private int invaderDirection = 1;
    private ArrayList<Invader> alInvaders = new ArrayList<>();
    private ArrayList<Integer> alScores = new ArrayList<>();

    public Game(int width, int height) {
        this.width = width;
        this.height = height;
        for (int i = 0; i < alInvaders.size(); i++) {
            Invader inv = alInvaders.get(i);
            if (inv.getX() + invaderDirection * invaderXSpeed < inv.getX()) {
                invaderDirection = -1;
            }
        }
    }

    public Object[] toArray() {
        return alScores.toArray();
    }

    public void creatInvaders() {
        alInvaders.clear();

        int line = 0;
        int col = 0;
        int startX = 10;
        int startY = 10;
        int w = 20;
        int h = 20;
        int gap = 5;
        for (line = 0; line < 4; line++) {
            for (col = 0; col < 8; col++) {

                int x = startX + col * (w + gap);
                int y = startY + line * (h + gap);
                alInvaders.add(new Invader(x, y));
            }
        }

    }

    public void reset() {
        score = 0;
        invaderXSpeed = 5;
        missile = null;
        player = new Player(width / 2, height - 30);
        creatInvaders();
    }

    public void sortScores() {
        for (int i = 0; i < alScores.size() - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < alScores.size(); j++) {
                if (alScores.get(j) < alScores.get(minIndex)) {
                    minIndex = j;
                }
                if (minIndex != i) {
                    int tmp = alScores.get(i);
                    alScores.set(i, alScores.get(minIndex));
                    alScores.set(minIndex, tmp);
                }
            }

        }
    }

    public int getScoresAverage() {
        if (alScores.size() != 0) {
            int sum = 0;
            for (int i = 0; i < alScores.size(); i++) {
                sum += alScores.get(i);
            }
            return sum / alScores.size();
        } else {
            return 0;
        }
    }

    public int findFirstOutSide() {
        for (int i = 0; i < alInvaders.size(); i++) {
            Invader invader = alInvaders.get(i);
            int nextX = invader.getX() + invaderDirection * invaderXSpeed;
            if (nextX < 0 || nextX + invader.getWidth() > width) {
                return i;
            }
        }
        return -1;
    }

    public void doStep() {

        //point 1
        if (missile != null) {
            missile.setY(missile.getY() - missilSpeeed);

            if (missile.getY() + 8 < 0) {
                missile = null;
            } else {
                for (int i = alInvaders.size() - 1; i >= 0; i--) {
                    Invader invader = alInvaders.get(i);
                    if (missile != null && invader.collidesWith(missile)) {

                        alInvaders.remove(i);
                        score++;
                        missile = null;
                    }
                }
            }
        }
        if (alInvaders.isEmpty()) {
            invaderXSpeed = (int) (invaderXSpeed * 0.5 + invaderXSpeed);
            creatInvaders();
        }
        //point 2

        boolean hitWall = (findFirstOutSide() != -1);
        if (hitWall) {
            invaderDirection *= -1;
        }

        //point 3
        for (int i = 0; i < alInvaders.size(); i++) {
            Invader invader = alInvaders.get(i);
            invader.setX(invader.getX() + invaderXSpeed * invaderDirection);
        }
        if (hitWall) {
            for (int i = 0; i < alInvaders.size(); i++) {
                Invader invader = alInvaders.get(i);
                invader.setY(invader.getY() + invaderYSpeed);
            }
        }
        for (int i = alInvaders.size() - 1; i >= 0; i--) {
            Invader inv = alInvaders.get(i);
            if (inv.getY() + 20 > height) {
                alInvaders.remove(i);
            }
        }
    }

    public boolean checkGameOver() {

        for (int i = 0; i < alInvaders.size(); i++) {
            Invader invader = alInvaders.get(i);
            if (player != null) {

                if (invader.collidesWith(player)) {
                    alScores.add(score);
                    sortScores();
                    return true;
                }
            }
        }
        return false;

    }

    public String getScoreText() {
        if (score > getScoresAverage()) {
            return " !Score:" + score;
        } else {
            return "Score:" + score;
        }

    }

    public void newMissil() {
        if (player != null) {
            if (missile == null) {
                missile = new Missile(player.getX(), player.getY() - 2 - 8);

            }
        }
    }

    public void setPlayerXCenter(int xCenter) {
        if (player != null) {
            player.setX(xCenter);
        }

    }

    public void draw(Graphics g) {
        if (missile != null) {
            missile.draw(g);
        }
        if (player != null) {
            player.draw(g);
        }
        if (alInvaders != null) {
            for (int i = 0; i < alInvaders.size(); i++) {
                Invader inv = alInvaders.get(i);
                inv.draw(g);
            }
        }
    }
}
