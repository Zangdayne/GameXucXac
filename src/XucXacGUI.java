import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class XucXacGUI extends JFrame {
    private int[] dice = {6, 6, 6}; 
    private String message = "Chọn Chẵn hoặc Lẻ để bắt đầu!";
    private Random random = new Random();
    
   
    private JLabel lblResult;
    private JPanel drawPanel;
    private JButton btnChan, btnLe;
    private GameTimer gameTimer;
    private int currentUserChoice;

    public XucXacGUI() {
        setTitle("CHAO MUNG BAN DEN VOI GAME");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);

        gameTimer = new GameTimer( secondsLeft -> lblResult.setText("Xúc xắc đang được xoay... " + secondsLeft + " giây"), // Hành động mỗi giây
    e -> executeResult()                                                     
);
    

        drawPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawDice(g);
            }
        };
        drawPanel.setBackground(new Color(34, 139, 34)); 

        JPanel controlPanel = new JPanel();
        btnChan = new JButton("CHẴN");
        btnLe = new JButton("LẺ");
        Font buttonFont = new Font("Arial", Font.BOLD, 40);
        btnChan.setFont(buttonFont);
        btnLe.setFont(buttonFont);
        Dimension btnSize = new Dimension(300, 100);
        btnChan.setPreferredSize(btnSize);
        btnLe.setPreferredSize(btnSize);
        lblResult = new JLabel(message, SwingConstants.CENTER);
        lblResult.setFont(new Font("Arial", Font.BOLD, 50));
        lblResult.setForeground(Color.BLACK);
        lblResult.setPreferredSize(new Dimension(0, 150));
        

       
        btnChan.addActionListener(e -> startWaiting(0));
        btnLe.addActionListener(e -> startWaiting(1));

        controlPanel.add(btnChan);
        controlPanel.add(btnLe);
        
        add(drawPanel, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.NORTH);
        add(lblResult, BorderLayout.SOUTH);
    }
    private void startWaiting(int choice) {
        this.currentUserChoice = choice;
        
        btnChan.setEnabled(false);
        btnLe.setEnabled(false);
        
        gameTimer.start(5); 
    }

    
    private void executeResult() {
        int total = 0;
        for (int i = 0; i < 3; i++) {
            dice[i] = random.nextInt(6) + 1;
            total += dice[i];
        }

        String heThong = (total % 2 == 0) ? "CHẴN" : "LẺ";
        boolean win = (currentUserChoice == 0 && total % 2 == 0) || (currentUserChoice == 1 && total % 2 != 0);

        message = "Tổng: " + total + " (" + heThong + ") -> " + (win ? "BẠN THẮNG!" : "BẠN THUA!");
        lblResult.setText(message);
        
       
        drawPanel.repaint(); 
        
        btnChan.setEnabled(true);
        btnLe.setEnabled(true);
    }

   
    private void drawDice(Graphics g) {
    Graphics2D g2 = (Graphics2D) g;
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

    
    int w = drawPanel.getWidth();
    int h = drawPanel.getHeight();

    
    int diceSize = w / 8; 
    int gap = diceSize / 4; 
    int totalWidth = (3 * diceSize) + (2 * gap);

    
    int startX = (w - totalWidth) / 2;
    int startY = (h - diceSize) / 2;

    for (int i = 0; i < 3; i++) {
        int x = startX + (i * (diceSize + gap));
        int y = startY;

     
        g2.setColor(Color.WHITE);
        g2.fillRoundRect(x, y, diceSize, diceSize, 20, 20);
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(3)); 
        g2.drawRoundRect(x, y, diceSize, diceSize, 20, 20);

        
        drawDotsProportional(g2, x, y, diceSize, dice[i]);
    }
}

    private void drawDotsProportional(Graphics2D g2, int x, int y, int size, int value) {
    g2.setColor(Color.RED);
    int dotSize = size / 6; 
    
    
    int mid = size / 2 - dotSize / 2;
    
    int pos1 = (int)(size * 0.2);
    int pos2 = (int)(size * 0.8) - dotSize;

    if (value % 2 != 0) g2.fillOval(x + mid, y + mid, dotSize, dotSize); 
    if (value > 1) {
        g2.fillOval(x + pos1, y + pos1, dotSize, dotSize); 
        g2.fillOval(x + pos2, y + pos2, dotSize, dotSize); 
    }
    
}
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new XucXacGUI().setVisible(true));
    }
}