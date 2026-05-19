package ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import util.InputHandler;

public class CreditsPanel extends JPanel {

    private final Color bgColor = new Color(10, 12, 15);
    private final Color accentColor = new Color(180, 150, 100);
    private final Color fgColor = new Color(220, 215, 200);

    public CreditsPanel() {
        initialize();
    }

    private void initialize() {
        setLayout(new BorderLayout());
        setBackground(bgColor);

        JPanel contentPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(25, 30, 40), 0, getHeight(), Color.BLACK);
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        contentPanel.setLayout(new BorderLayout());
        add(contentPanel, BorderLayout.CENTER);

        // Title Section
        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBorder(BorderFactory.createEmptyBorder(60, 0, 40, 0));

        JLabel lblTitle = new JLabel("C R E D I T S");
        lblTitle.setFont(new Font("Serif", Font.BOLD, 80));
        lblTitle.setForeground(accentColor);
        lblTitle.setAlignmentX(JPanel.CENTER_ALIGNMENT);
        titlePanel.add(lblTitle);

        contentPanel.add(titlePanel, BorderLayout.NORTH);

        // Credits Content
        JPanel infoPanel = new JPanel();
        infoPanel.setOpaque(false);
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));

        addCreditLine(infoPanel, "GAME DESIGN & PROGRAMMING", "Gian");
        addCreditLine(infoPanel, "UI & VISUAL AESTHETICS", "Gian");
        addCreditLine(infoPanel, "STORY & WORLD BUILDING", "Gian & Harry");
        addCreditLine(infoPanel, "TAMA PABA TONG GINAGAWA KO?", "HAHAHAHAHAHAHAHA");

        infoPanel.add(Box.createVerticalGlue());

        JButton btnBack = createStyledButton("BACK TO MENU");
        btnBack.addActionListener(e -> InputHandler.submitInput(""));
        btnBack.setAlignmentX(JPanel.CENTER_ALIGNMENT);

        infoPanel.add(btnBack);
        infoPanel.add(Box.createRigidArea(new Dimension(0, 80)));

        contentPanel.add(infoPanel, BorderLayout.CENTER);
    }

    private void addCreditLine(JPanel panel, String role, String name) {
        JLabel lblRole = new JLabel(role);
        lblRole.setFont(new Font("SansSerif", Font.PLAIN, 18));
        lblRole.setForeground(accentColor);
        lblRole.setAlignmentX(JPanel.CENTER_ALIGNMENT);

        JLabel lblName = new JLabel(name);
        lblName.setFont(new Font("Serif", Font.BOLD, 32));
        lblName.setForeground(fgColor);
        lblName.setAlignmentX(JPanel.CENTER_ALIGNMENT);

        panel.add(lblRole);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(lblName);
        panel.add(Box.createRigidArea(new Dimension(0, 30)));
    }

    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("SansSerif", Font.BOLD, 22));
        btn.setForeground(fgColor);
        btn.setBackground(new Color(30, 35, 45));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(accentColor, 1),
                BorderFactory.createEmptyBorder(15, 40, 15, 40)));
        btn.setMaximumSize(new Dimension(400, 60));

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(accentColor);
                btn.setForeground(Color.BLACK);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(new Color(30, 35, 45));
                btn.setForeground(fgColor);
            }
        });

        return btn;
    }
}
