package game;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;

public class Game extends JFrame {
 
    private static Game game_game;
    private static long last_frame_time;
    private static Image fon;
    private static Image gift;
    private static Image end;
    private static float gift_left = 200;
    private static float gift_top = -100;
    private static float gift_v = 400; 
    private static int score = 0;
    private static boolean game_over = false;
    private static final int GIFT_WIDTH = 50;
    private static final int GIFT_HEIGHT = 50;

    public static void main(String[] args) throws IOException {
       fon = ImageIO.read(Game.class.getResourceAsStream("fon.jpg"));
       gift = ImageIO.read(Game.class.getResourceAsStream("gift.png"));
       end = ImageIO.read(Game.class.getResourceAsStream("end.png"));
       game_game = new Game();
       game_game.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
       game_game.setLocation(200, 50);
       game_game.setSize(1200, 800);
       game_game.setResizable(false);
       last_frame_time = System.nanoTime();
       GameField game_field = new GameField();
       game_field.addMouseListener(new MouseAdapter() { 
            @Override
            public void mousePressed(MouseEvent e) {
                if (game_over) return;
                
                int x = e.getX();
                int y = e.getY();
                float gift_right = gift_left + GIFT_WIDTH; 
                float gift_bottom = gift_top + GIFT_HEIGHT; 
                boolean is_gift = x >= gift_left && x <= gift_right && y >= gift_top && y <= gift_bottom;
                
                if (is_gift) {
                    gift_top = -100; 
                    gift_left = (int) (Math.random() * (game_field.getWidth() - GIFT_WIDTH)); 
                    gift_v = gift_v + 10; 
                    score++; 
                    game_game.setTitle("Score: " + score); 
                }
            }
        });

       game_game.add(game_field);
       game_game.setVisible(true);
    }
    
    private static void onRepaint(Graphics g){
        long current_time = System.nanoTime();
        float delta_time = (current_time - last_frame_time) * 0.000000001f;
        last_frame_time = current_time;
        
        g.drawImage(fon, 0, 0, null);
        
        if (!game_over) {
            gift_top = gift_top + gift_v * delta_time;
            g.drawImage(gift, (int) gift_left, (int) gift_top, GIFT_WIDTH, GIFT_HEIGHT, null);
            
            if (gift_top > game_game.getHeight()) {
                game_over = true;
            }
        } else {
            g.drawImage(end, 0, 0, game_game.getWidth(), game_game.getHeight(), null);
        }
    }
    
    private static class GameField extends JPanel{
        @Override 
        protected void paintComponent(Graphics g){
            super.paintComponent(g);
            onRepaint(g);
            repaint();
        }
    } 
}