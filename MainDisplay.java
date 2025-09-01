import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

import javax.swing.*;

public class MainDisplay {
    private JFrame parentFrame;
    private Container cp;
    // game
    private Timer timer;
    private JPanel[] properties_display;
    private ArrayList<Color> properties_colors;
    private int playerLocation;
    private JButton dice1, dice2;
    private int roll1 = 1;
    private int roll2 = 1;
    private int dice_value = 0;
    // style
    public static final Color borderColor = Color.WHITE;
    public static final Color panelColor = Color.GRAY;
    public static final Color WHITE_COLOR = new Color(255, 255, 255);
    
    MainDisplay(JFrame parentFrame, Container cp) {
        this.parentFrame = parentFrame;
        this.cp = cp;
        initialize();
    }

    private void initialize() {
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor, 3),
                BorderFactory.createEmptyBorder(25, 25, 25, 25)));
        mainPanel.setBackground(panelColor);
        // items
        TopPanel(mainPanel);
        CenterPanel(mainPanel);
        // visable
        cp.add(mainPanel);
    }
    
    private void TopPanel(JPanel mainPanel) {
        JLabel welcomeLabel = new JLabel("Welcome", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 20));
        welcomeLabel.setForeground(WHITE_COLOR);
        welcomeLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        mainPanel.add(welcomeLabel, BorderLayout.NORTH);
    }

    private void CenterPanel(JPanel mainPanel) {
        properties_display = new JPanel[3];
        properties_colors = new ArrayList<Color>();
        AddColors_to_PanelColors(100, properties_colors);
        // displayObject_panel
        JPanel displayObject_panel= new JPanel();
        displayObject_panel.setBackground(Color.WHITE);
        displayObject_panel.setLayout(new GridLayout(1, 3, 20, 15));
        // items
        for (int i = 0; i < 3; i++) {
            JPanel item_panel = new Properties(i == 1, properties_colors.get(i));
            properties_display[i] = item_panel;
            displayObject_panel.add(item_panel);
        }
        // move logic
        JPanel moveDisplay_panel= new JPanel();
        moveDisplay_panel.setBackground(Color.WHITE);

        dice1 = new JButton(String.format("Roll: %,d", roll1));
        dice2 = new JButton(String.format("Roll: %,d", roll2));
        dice1.setBackground(Color.WHITE);
        dice1.addActionListener(e -> StartMoving());
        dice2.setBackground(Color.WHITE);
        dice2.addActionListener(e -> StartMoving());
        moveDisplay_panel.add(dice1);
        moveDisplay_panel.add(dice2);
        // apply
        mainPanel.add(displayObject_panel, BorderLayout.CENTER);
        mainPanel.add(moveDisplay_panel, BorderLayout.SOUTH);
    }

    private ArrayList<Color> AddColors_to_PanelColors(Integer amount, ArrayList<Color> panel_colors) {
        Random randint = new Random();
        for (int i = 0; i < amount; i++) {
            int R = randint.nextInt(255);
            int B = randint.nextInt(255);
            int G = randint.nextInt(255);
            panel_colors.add(new Color(R, G, B));
        }
        return panel_colors;
    }
    
    private static class Properties extends JPanel {
        private Boolean active;
        private Color deactivateColor;
        private Color activeColor;
        private Color currentColor;
        private String type;

        private Properties(Boolean active, Color activeColor) {
            this.active = active;
            this.activeColor = activeColor;
            this.deactivateColor = create_DeactivateColor(this.activeColor);
        }

        public void set_Active(Boolean active) {
            this.active = active;
            repaint();
        }

        private Color create_DeactivateColor(Color activeColor) {
            Color new_deactivateColor = activeColor.darker();
            return new_deactivateColor;
        }

        // update
        private void set_DeactivateColor(Color new_deactivateColor) {
            this.deactivateColor = new_deactivateColor.darker();
        }

        private void set_ActiveColor(Color new_activeColor) {
            this.activeColor = new_activeColor;
        }

        private void set_CurrentColor(Color new_Color) {
            this.currentColor = new_Color;
            setBackground(this.currentColor);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (active) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(new Color(255, 255, 255, 255/2));
                g2.fillRoundRect(5, getHeight() - 15, getWidth() - 10, 10, 10, 10);
                g2.dispose();
                set_CurrentColor(this.activeColor);
                this.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Color.BLACK, 5),
                    BorderFactory.createEmptyBorder(25, 25, 25, 25)));
            } else {
                set_CurrentColor(this.deactivateColor);
                this.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Color.DARK_GRAY, 3),
                    BorderFactory.createEmptyBorder(25, 25, 25, 25)));
            }
            ApplyWords();
        }

        private void ApplyWords() {
            Random r = new Random();
            int propertyChance = r.nextInt(100);
            
            if (type == null) {
                if (propertyChance > 30 && propertyChance < 41) {
                    type = "Specal";
                    JLabel specal = new JLabel("Specal");
                    this.add(specal, BorderLayout.NORTH);
                } else {
                    type = "Normal";
                    JLabel normal = new JLabel("Normal");
                    this.add(normal, BorderLayout.NORTH);
                }
            } 
        }
    }

    private void StartMoving() {
        if (timer == null || !timer.isRunning()) {
            timer = new Timer(400, e -> MovePlayer());
            timer.start();
        }
    }

    private void StopMoving() {
        if (timer!= null) {
            timer.stop();
        }
    }

    private void MoveForword() {
        // reset player location
        if (playerLocation + 3 <= properties_colors.size()) {
            playerLocation += 1;
        } else {
            playerLocation = 0;
        }

        for (int i = 0; i < 3; i++) {
            int index = (playerLocation + i) % properties_colors.size();
            Properties panel = (Properties) properties_display[i];
            panel.set_DeactivateColor(properties_colors.get(index));
            panel.set_ActiveColor(properties_colors.get(index));
            panel.set_Active(i == 1);
            panel.set_CurrentColor(panel.deactivateColor);
            ((Properties)properties_display[i]).set_Active(i == 1);
        }
        cp.revalidate();
        cp.repaint();
    }

    private void MovePlayer() {
        Random random = new Random();
        int max = 7;
        int min = 1;
        if (dice_value <= 0) {
            StopMoving();
            roll1 = random.nextInt(max - min) + min;
            roll2 = random.nextInt(max - min) + min;
            dice_value = roll1 + roll2;
        } else {
            MoveForword();
            dice1.setText(String.format("Roll: %,d", roll1));
            dice2.setText(String.format("Roll: %,d", roll2));
            if (roll1 > 0) roll1--;
            if (roll2 > 0) roll2--;
            // Ensure dice_value never drops below 0
            if (dice_value <= 0) {
                dice_value = 0;
            } else {
                dice_value = roll1 + roll2;
            }
        }
    }
}
