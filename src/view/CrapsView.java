package view;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

public class CrapsView extends JFrame {

    /* Automatically resolves to CTRL_DOWN_MASK (Windows/Linux) or META_DOWN_MASK (macOS) */
    private static final int shortcutMask = Toolkit.getDefaultToolkit()
        .getMenuShortcutKeyMaskEx();

    public static final String START_SCREEN = "START";
    public static final String GAME_SCREEN = "GAME";

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel cardPanel = new JPanel(cardLayout);

    private final JMenuItem newGameItem = new JMenuItem("New Game");
    private final JMenuItem exitItem = new JMenuItem("Exit");
    private final JMenuItem rulesItem = new JMenuItem("Rules");
    private final JMenuItem aboutItem = new JMenuItem("About");
    private final JCheckBoxMenuItem muteItem = new JCheckBoxMenuItem("Mute Sound");

    private final JLabel titleLabel = new JLabel("Craps", SwingConstants.CENTER);
    private final JButton startButton = new JButton("Start");
    private final JButton aboutButton = new JButton("About");
    private final JLabel bankrollLabel = new JLabel("Bank: $");
    private final JTextField bankrollField = new JTextField("100", 5);

    private final JLabel playerWinLabel = new JLabel("Player Wins: 0");
    private final JLabel houseWinLabel = new JLabel("House Wins: 0");
    private final JLabel pointLabel = new JLabel("Point: OFF");
    private final JLabel diceLabel = new JLabel("Dice: [ - ] [ - ]", SwingConstants.CENTER);
    private final JLabel statusLabel = new JLabel("Place a bet and roll!", SwingConstants.CENTER);
    private final JTextField betField = new JTextField("10", 5);
    private final JButton placeBetButton = new JButton("Place Bet");
    private final JButton rollButton = new JButton("Roll Dice");
    private final JLabel bankDisplayLabel = new JLabel("Bankroll: $0");

    public CrapsView() {
        setTitle("Craps - Game");
        setSize(420, 310);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        setupMenuBar();
        setupLayout();
        setupButtonShortcuts();
    }

    private void setupLayout() {
        cardPanel.add(buildStartPanel(), START_SCREEN);
        cardPanel.add(buildGamePanel(), GAME_SCREEN);
        add(cardPanel, BorderLayout.CENTER);
        showScreen(START_SCREEN);
    }

    private void setupMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu gameMenu = new JMenu("Game");
        gameMenu.setMnemonic(KeyEvent.VK_G);
        gameMenu.setToolTipText("Alt + G");
        newGameItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N, shortcutMask));
        exitItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, shortcutMask));
        muteItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_M, shortcutMask));
        gameMenu.add(newGameItem);
        gameMenu.addSeparator();
        gameMenu.add(muteItem);
        gameMenu.addSeparator();
        gameMenu.add(exitItem);

        JMenu helpMenu = new JMenu("Help");
        helpMenu.setMnemonic(KeyEvent.VK_H);
        helpMenu.setToolTipText("Alt + H");
        rulesItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_R, shortcutMask));
        aboutItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F1, 0));
        helpMenu.add(rulesItem);
        helpMenu.addSeparator();
        helpMenu.add(aboutItem);

        menuBar.add(gameMenu);
        menuBar.add(helpMenu);
        setJMenuBar(menuBar);
    }

    private JPanel buildStartPanel() {
        JPanel startPanel = new JPanel(new BorderLayout(10, 10));

        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 36));
        startPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(2, 1, 0, 10));
        buttonPanel.add(startButton);
        buttonPanel.add(aboutButton);

        JPanel centerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 10));
        centerPanel.add(buttonPanel);
        startPanel.add(centerPanel, BorderLayout.CENTER);

        JPanel bankrollPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bankrollLabel.setText("Starting bankroll: $");
        bankrollLabel.setLabelFor(bankrollField);
        bankrollPanel.add(bankrollLabel);
        bankrollPanel.add(bankrollField);
        startPanel.add(bankrollPanel, BorderLayout.SOUTH);

        return startPanel;
    }

    private JPanel buildGamePanel() {
        JPanel gamePanel = new JPanel(new BorderLayout(10, 10));

        JPanel topPanel = new JPanel(new GridLayout(2, 1));
        topPanel.add(bankDisplayLabel);
        topPanel.add(pointLabel);
        topPanel.add(playerWinLabel);
        topPanel.add(houseWinLabel);

        diceLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        JPanel centerPanel = new JPanel(new GridLayout(2, 1));
        centerPanel.add(diceLabel);
        centerPanel.add(statusLabel);

        JPanel rollPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        rollPanel.add(rollButton);

        JPanel betPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        placeBetButton.setToolTipText("ENTER");

        betPanel.add(new JLabel("Bet: $"));
        betPanel.add(betField);
        betPanel.add(placeBetButton);

        JPanel southPanel = new JPanel(new GridLayout(2, 1));
        southPanel.add(rollPanel);
        southPanel.add(betPanel);

        gamePanel.add(topPanel, BorderLayout.NORTH);
        gamePanel.add(centerPanel, BorderLayout.CENTER);
        gamePanel.add(southPanel, BorderLayout.SOUTH);
        return gamePanel;
    }

    private void setupButtonShortcuts() {
        getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
            .put(KeyStroke.getKeyStroke(KeyEvent.VK_SPACE, 0), "roll");
        getRootPane().getActionMap().put("roll", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                rollButton.doClick();
            }
        });

        rollButton.setFocusable(false);
        placeBetButton.setFocusable(false);
        startButton.setFocusable(false);
        aboutButton.setFocusable(false);

        rollButton.setToolTipText("SPACE");
        placeBetButton.setToolTipText("ENTER");
    }

    public void showScreen(String name) {
        cardLayout.show(cardPanel, name);
        getRootPane().setDefaultButton(
            GAME_SCREEN.equals(name) ? placeBetButton : startButton);
    }

    public void addRollListener(ActionListener listener) {
        rollButton.addActionListener(listener);
    }
    public void addNewGameListener(ActionListener listener) {
        newGameItem.addActionListener(listener);
    }
    public void addExitListener(ActionListener listener) {
        exitItem.addActionListener(listener);
    }
    public void addRulesListener(ActionListener listener) {
        rulesItem.addActionListener(listener);
    }
    public void addAboutListener(ActionListener listener) {
        aboutItem.addActionListener(listener);
        aboutButton.addActionListener(listener);
    }
    public void addStartListener(ActionListener listener) {
        startButton.addActionListener(listener);
        bankrollField.addActionListener(listener);
    }
    public void addBetListener(ActionListener listener) {
        placeBetButton.addActionListener(listener);
        betField.addActionListener(listener);
    }
    public void addMuteListener(ActionListener listener) {
        muteItem.addActionListener(listener);
    }

    public boolean isMuteSelected() {
        return muteItem.isSelected();
    }

    public int getBetInput() throws NumberFormatException {
        String text = betField.getText().replaceAll("\\s", "");
        return Integer.parseInt(text);
    }

    public int getBankrollInput() throws NumberFormatException {
        return Integer.parseInt(bankrollField.getText().trim());
    }

    public boolean confirmExit() {
        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to EXIT?",
            "Confirm Exit",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
        return choice == JOptionPane.YES_OPTION;
    }

    public void updateView(int playerWins, int houseWins, int d1, int d2, int point, int bankroll, int bet,
                           String status, boolean gameOver, boolean isBankrollSet, boolean betPlaced) {
        playerWinLabel.setText("Player Wins: " + playerWins);
        houseWinLabel.setText("House Wins: " + houseWins);
        diceLabel.setText(d1 == 0 ? "Dice: [ - ] [ - ]"
            : String.format("Dice: [ %d ] [ %d ] (Sum: %d)", d1, d2, d1 + d2));
        pointLabel.setText(point == 0 ? "Point: OFF" : "Point: " + point);
        bankDisplayLabel.setText("Bankroll: $" + bankroll);
        betField.setText(String.valueOf(bet));
        statusLabel.setText(status);

        betField.setEnabled(!betPlaced && !gameOver);
        placeBetButton.setEnabled(!betPlaced && !gameOver);
        rollButton.setEnabled(betPlaced && !gameOver);

        showScreen(isBankrollSet ? GAME_SCREEN : START_SCREEN);
    }

    public void showDialog(String title, String message) {
        JOptionPane.showMessageDialog(this, message, title, JOptionPane.INFORMATION_MESSAGE);
    }

}
