package ui;

import java.awt.CardLayout;
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;

// eto naman yung main frame ng game para sa card layout at pag lipat ng panel 
public class MainFrame {

    private static MainFrame instance;
    private JFrame frame;
    private CardLayout cardLayout;
    private JPanel mainPanel;
    // dito start ang main frame ng game para sa card layout at pag lipat lipat ng panel/scene
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                MainFrame window = new MainFrame();
                window.frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
    public static MainFrame getInstance() {
        if (instance == null) {
            instance = new MainFrame();
        }
        return instance;
    }

    public MainFrame() {
        initialize();
        instance = this;
    }
    // eto naman yung pag initialize para sa card layout at pag lipat ng panel
    /**
     * @wbp.parser.entryPoint
     */
    private void initialize() {
        frame = new JFrame();
        frame.setTitle("A E T H E R M O O R");
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        frame.getContentPane().add(mainPanel);
    }
    // eto naman yung pag add ng panel para sa card layout
    public void addPanel(JPanel panel, String name) {
        mainPanel.add(panel, name);
    }
    // eto naman yung pag show ng panel para sa card layout
    public void showPanel(String name) {
        cardLayout.show(mainPanel, name);
    }
    // eto naman yung pag set ng visibility ng frame para sa card layout
    public void setVisible(boolean b) {
        frame.setVisible(b);
    }
    // eto naman yung pag get ng frame para sa card layout
    public JFrame getFrame() {
        return frame;
    }
}
