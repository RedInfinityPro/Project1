import java.awt.*;
import javax.swing.*;

public class Main extends JFrame {
    private Container cp;
    private static final int WINDOW_WIDTH = 960;
    private static final int WINDOW_HEIGHT = 540;
    // style
    public static final Color mainColor = Color.DARK_GRAY;
    public static final Font BASIC_FONT = new Font("Arial", Font.PLAIN, 11);
    public static final Font BOLD_FONT = new Font("Arial", Font.BOLD, 15);
    public static final Font TITLE_FONT = new Font("Arial", Font.BOLD, 20);

    public Main() {
        setTitle("Application");
        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        // Setup container
        cp = getContentPane();
        cp.setLayout(new BorderLayout(10, 10));
        cp.setBackground(mainColor);
        ((JComponent) cp).setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        // items
        MainDisplay main_display = new MainDisplay(this, cp);
        // Visible
        setVisible(true);
    }

    // run
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        SwingUtilities.invokeLater(Main::new);
    }
}