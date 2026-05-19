package ui;

import engine.Party;
import characters.*;
import characters.Character;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Image;
import java.io.File;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;

import util.AssetLoader;
import util.InputHandler;

public class CharacterSelectPanel extends JPanel {

    private final Color bgColor = new Color(15, 18, 22);
    private final Color accentColor = new Color(180, 150, 100);
    private final Color fgColor = new Color(220, 215, 200);

    public static Party selectedParty = new Party();
    private JLabel partyStatusLabel;
    private JButton startAdventureBtn;

    public CharacterSelectPanel() {
        initialize();
    }

    private void initialize() {
        setLayout(new BorderLayout());
        setBackground(bgColor);

        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setOpaque(false);

        JLabel header = new JLabel("BUILD YOUR PARTY", SwingConstants.CENTER);
        header.setFont(new Font("Serif", Font.BOLD, 48));
        header.setForeground(accentColor);
        header.setAlignmentX(Component.CENTER_ALIGNMENT);
        header.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        headerPanel.add(header);

        partyStatusLabel = new JLabel("Selected: 0/5", SwingConstants.CENTER);
        partyStatusLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        partyStatusLabel.setForeground(fgColor);
        partyStatusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        partyStatusLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        headerPanel.add(partyStatusLabel);

        add(headerPanel, BorderLayout.NORTH);

        // Character Grid
        JPanel gridPanel = new JPanel(new GridLayout(2, 3, 20, 20));
        gridPanel.setOpaque(false);
        gridPanel.setBorder(BorderFactory.createEmptyBorder(0, 30, 20, 30));

        gridPanel.add(createCharacterCard("ERYN VOSS", "The Exiled Scholar",
                "\"I was right. I was always right. Now I'll prove it.\"",
                "High damage. Low defense. Raw power mechanic.", new Eryn(), "char_mage"));

        gridPanel.add(createCharacterCard("BRENNAN ASHVANE", "The Oathbreaker",
                "\"I did something I can never undo. That doesn't mean I stop.\"",
                "High HP. Strong defense. Rage mechanic.", new Brennan(), "char_knight"));

        gridPanel.add(createCharacterCard("SOLIA REN", "The Faithless Healer",
                "\"I don't know if anyone is listening. I'll pray anyway.\"",
                "Balanced. Healer. Faith mechanic.", new Solia(), "char_priest"));

        gridPanel.add(createCharacterCard("MIRA CAEL", "The Ghost",
                "\"One minute for Lena. Then I go to work.\"",
                "High speed. Stealth. Shadow strike — steals truth for those the Greying poisoned.", new Mira(), "char_mira"));

        gridPanel.add(createCharacterCard("SERA CALDWELL", "The Eastern Scout",
                "\"I mentioned the wire. Watch the ground specifically.\"",
                "Ranged specialist. Focused shot — knows the road where peace was murdered.", new Sera(), "char_sera"));

        JScrollPane scrollPane = new JScrollPane(gridPanel);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);

        // Bottom Panel
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.setOpaque(false);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 30, 0));

        startAdventureBtn = new JButton("START ADVENTURE");
        startAdventureBtn.setFont(new Font("SansSerif", Font.BOLD, 24));
        startAdventureBtn.setForeground(Color.BLACK);
        startAdventureBtn.setBackground(accentColor);
        startAdventureBtn.setFocusPainted(false);
        startAdventureBtn.setPreferredSize(new Dimension(300, 60));
        startAdventureBtn.setEnabled(false); // Disabled until at least 1 is selected
        startAdventureBtn.addActionListener(e -> {
            InputHandler.submitInput("START");
        });

        bottomPanel.add(startAdventureBtn);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private JPanel createCharacterCard(String name, String sub, String quote, String desc, Character charObj,
            String baseImgName) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(new Color(25, 28, 35));
        card.setBorder(BorderFactory.createLineBorder(new Color(45, 48, 55), 2));
        card.setPreferredSize(new Dimension(280, 420));

        JPanel portraitContainer = new JPanel(new BorderLayout());
        portraitContainer.setOpaque(false);
        portraitContainer.setPreferredSize(new Dimension(280, 200));
        portraitContainer.setMaximumSize(new Dimension(280, 200));

        Image finalImg = null;
        for (String ext : new String[] { ".png", ".gif" }) {
            File f = AssetLoader.resolveImageFile(baseImgName + ext);
            if (f != null) {
                finalImg = new ImageIcon(f.getAbsolutePath()).getImage();
                break;
            }
        }

        if (finalImg != null) {
            final Image imgToDraw = finalImg;
            JPanel portrait = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    if (imgToDraw != null) {
                        int iw = imgToDraw.getWidth(this);
                        int ih = imgToDraw.getHeight(this);
                        if (iw > 0 && ih > 0) {
                            double aspect = (double) iw / ih;
                            int targetH = getHeight() - 10;
                            int targetW = (int) (targetH * aspect);
                            if (targetW > getWidth() - 10) {
                                targetW = getWidth() - 10;
                                targetH = (int) (targetW / aspect);
                            }
                            int x = (getWidth() - targetW) / 2;
                            int y = (getHeight() - targetH) / 2;
                            g.drawImage(imgToDraw, x, y, targetW, targetH, this);
                        }
                    }
                }
            };
            portrait.setOpaque(false);
            portraitContainer.add(portrait, BorderLayout.CENTER);
        } else {
            JLabel missing = new JLabel("[Portrait Missing]", SwingConstants.CENTER);
            missing.setForeground(Color.GRAY);
            portraitContainer.add(missing, BorderLayout.CENTER);
        }

        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(portraitContainer);
        card.add(Box.createRigidArea(new Dimension(0, 10)));

        JLabel nameLbl = new JLabel(name.trim(), SwingConstants.CENTER);
        nameLbl.setFont(new Font("Serif", Font.BOLD, 22));
        nameLbl.setForeground(accentColor);
        nameLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(nameLbl);

        JLabel subLbl = new JLabel(sub, SwingConstants.CENTER);
        subLbl.setFont(new Font("SansSerif", Font.ITALIC, 16));
        subLbl.setForeground(fgColor.darker());
        subLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(subLbl);

        card.add(Box.createRigidArea(new Dimension(0, 5)));

        String htmlQuote = quote.trim().replace("\n\n", "\n").replace("\n", "<br/>");
        JLabel quoteLbl = new JLabel(
                "<html><div style='text-align: center; width: 240px;'><i>" + htmlQuote + "</i></div></html>",
                SwingConstants.CENTER);
        quoteLbl.setFont(new Font("Serif", Font.PLAIN, 14));
        quoteLbl.setForeground(fgColor);
        quoteLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(quoteLbl);

        String htmlDesc = desc.trim().replace("\n\n", "\n").replace("\n", "<br/>");
        JLabel descLbl = new JLabel(
                "<html><div style='text-align: center; width: 240px;'>" + htmlDesc + "</div></html>",
                SwingConstants.CENTER);
        descLbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
        descLbl.setForeground(accentColor.darker());
        descLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(Box.createRigidArea(new Dimension(0, 5)));
        card.add(descLbl);

        card.add(Box.createVerticalGlue());

        JButton selectBtn = new JButton("ADD TO PARTY");
        selectBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        selectBtn.setForeground(Color.BLACK);
        selectBtn.setBackground(accentColor);
        selectBtn.setFocusPainted(false);
        selectBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        selectBtn.setMaximumSize(new Dimension(150, 35));
        selectBtn.addActionListener(e -> {
            if (selectBtn.getText().equals("ADD TO PARTY") && selectedParty.getPartySize() < 5) {
                selectedParty.addMember(charObj);
                selectBtn.setText("SELECTED");
                selectBtn.setBackground(new Color(100, 180, 100)); // Green for selected
            } else if (selectBtn.getText().equals("SELECTED")) {
                selectedParty.removeMember(charObj);
                selectBtn.setText("ADD TO PARTY");
                selectBtn.setBackground(accentColor);
            }
            partyStatusLabel.setText("Selected: " + selectedParty.getPartySize() + "/5");
            startAdventureBtn.setEnabled(selectedParty.getPartySize() > 0);
        });

        card.add(selectBtn);
        card.add(Box.createRigidArea(new Dimension(0, 15)));

        return card;
    }
}
