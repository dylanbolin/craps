/*
 * TCSS 305 - Craps Game
 * Fall 2026
 */
package view;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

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

/**
 * CrapsView is the Swing window for the craps game. It shows a start screen
 * for choosing a bankroll and a game screen for betting and rolling, and it
 * exposes listener hooks so a controller can respond to user actions.
 *
 * @author Dylan Bolin
 * @version 16 December 2026
 */
public class CrapsView extends JFrame {

    /** The name of the start screen card. */
    public static final String START_SCREEN = "START";

    /** The name of the game screen card. */
    public static final String GAME_SCREEN = "GAME";

    /**
     * The platform's menu shortcut modifier. Automatically resolves to
     * CTRL_DOWN_MASK (Windows/Linux) or META_DOWN_MASK (macOS).
     */
    private static final int SHORTCUT_MASK = Toolkit.getDefaultToolkit()
        .getMenuShortcutKeyMaskEx();

    /** The initial width of the window in pixels. */
    private static final int WINDOW_WIDTH = 420;

    /** The initial height of the window in pixels. */
    private static final int WINDOW_HEIGHT = 310;

    /** The gap, in pixels, between components in the layouts. */
    private static final int LAYOUT_GAP = 10;

    /** The font size of the title on the start screen. */
    private static final int TITLE_FONT_SIZE = 36;

    /** The font size of the dice display. */
    private static final int DICE_FONT_SIZE = 24;

    /** The width, in columns, of the bankroll and bet text fields. */
    private static final int TEXT_FIELD_COLUMNS = 5;

    /** The text shown in the dice label before the dice are rolled. */
    private static final String NO_DICE_TEXT = "Dice: [ - ] [ - ]";

    /** The text shown in the point label when no point is set. */
    private static final String NO_POINT_TEXT = "Point: OFF";

    /** The layout used to switch between the start and game screens. */
    private final CardLayout myCardLayout = new CardLayout();

    /** The panel that holds the start and game screens. */
    private final JPanel myCardPanel = new JPanel(myCardLayout);

    /** The menu item that starts a new game. */
    private final JMenuItem myNewGameItem = new JMenuItem("New Game");

    /** The menu item that exits the application. */
    private final JMenuItem myExitItem = new JMenuItem("Exit");

    /** The menu item that shows the game rules. */
    private final JMenuItem myRulesItem = new JMenuItem("Rules");

    /** The menu item that shows the About dialog. */
    private final JMenuItem myAboutItem = new JMenuItem("About");

    /** The menu item that toggles sound on and off. */
    private final JCheckBoxMenuItem myMuteItem = new JCheckBoxMenuItem("Mute Sound");

    /** The title label on the start screen. */
    private final JLabel myTitleLabel = new JLabel("Craps", SwingConstants.CENTER);

    /** The button that starts the game from the start screen. */
    private final JButton myStartButton = new JButton("Start");

    /** The button that shows the About dialog from the start screen. */
    private final JButton myAboutButton = new JButton("About");

    /** The label next to the starting bankroll field. */
    private final JLabel myBankrollLabel = new JLabel("Bank: $");

    /** The text field where the player enters a starting bankroll. */
    private final JTextField myBankrollField = new JTextField("100", TEXT_FIELD_COLUMNS);

    /** The label showing the number of player wins. */
    private final JLabel myPlayerWinLabel = new JLabel("Player Wins: 0");

    /** The label showing the number of house wins. */
    private final JLabel myHouseWinLabel = new JLabel("House Wins: 0");

    /** The label showing the current point. */
    private final JLabel myPointLabel = new JLabel(NO_POINT_TEXT);

    /** The label showing the dice values from the last roll. */
    private final JLabel myDiceLabel = new JLabel(NO_DICE_TEXT, SwingConstants.CENTER);

    /** The label showing the status message. */
    private final JLabel myStatusLabel = new JLabel("Place a bet and roll!", SwingConstants.CENTER);

    /** The text field where the player enters a bet. */
    private final JTextField myBetField = new JTextField("10", TEXT_FIELD_COLUMNS);

    /** The button that places the entered bet. */
    private final JButton myPlaceBetButton = new JButton("Place Bet");

    /** The button that rolls the dice. */
    private final JButton myRollButton = new JButton("Roll Dice");

    /** The label showing the player's current bankroll. */
    private final JLabel myBankDisplayLabel = new JLabel("Bankroll: $0");

    /**
     * Constructs the craps window, building the menu bar, both screens, and
     * the keyboard shortcuts. The window starts on the start screen.
     */
    public CrapsView() {
        setTitle("Craps - Game");
        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(LAYOUT_GAP, LAYOUT_GAP));

        setupMenuBar();
        setupLayout();
        setupButtonShortcuts();
    }

    /**
     * Shows the named screen and sets the default (ENTER) button to match it.
     *
     * @param name the screen to show, either START_SCREEN or GAME_SCREEN
     */
    public void showScreen(final String name) {
        myCardLayout.show(myCardPanel, name);
        getRootPane().setDefaultButton(
            GAME_SCREEN.equals(name) ? myPlaceBetButton : myStartButton);
    }

    /**
     * Registers a listener for the Roll Dice button.
     *
     * @param listener the listener to notify when the dice are rolled
     */
    public void addRollListener(final ActionListener listener) {
        myRollButton.addActionListener(listener);
    }

    /**
     * Registers a listener for the New Game menu item.
     *
     * @param listener the listener to notify when a new game is requested
     */
    public void addNewGameListener(final ActionListener listener) {
        myNewGameItem.addActionListener(listener);
    }

    /**
     * Registers a listener for the Exit menu item.
     *
     * @param listener the listener to notify when exit is requested
     */
    public void addExitListener(final ActionListener listener) {
        myExitItem.addActionListener(listener);
    }

    /**
     * Registers a listener for the Rules menu item.
     *
     * @param listener the listener to notify when the rules are requested
     */
    public void addRulesListener(final ActionListener listener) {
        myRulesItem.addActionListener(listener);
    }

    /**
     * Registers a listener for the About menu item and the About button.
     *
     * @param listener the listener to notify when About is requested
     */
    public void addAboutListener(final ActionListener listener) {
        myAboutItem.addActionListener(listener);
        myAboutButton.addActionListener(listener);
    }

    /**
     * Registers a listener for the Start button and for pressing ENTER in the
     * bankroll field.
     *
     * @param listener the listener to notify when the game is started
     */
    public void addStartListener(final ActionListener listener) {
        myStartButton.addActionListener(listener);
        myBankrollField.addActionListener(listener);
    }

    /**
     * Registers a listener for the Place Bet button and for pressing ENTER in
     * the bet field.
     *
     * @param listener the listener to notify when a bet is placed
     */
    public void addBetListener(final ActionListener listener) {
        myPlaceBetButton.addActionListener(listener);
        myBetField.addActionListener(listener);
    }

    /**
     * Registers a listener for the Mute Sound menu item.
     *
     * @param listener the listener to notify when mute is toggled
     */
    public void addMuteListener(final ActionListener listener) {
        myMuteItem.addActionListener(listener);
    }

    /**
     * Returns whether the Mute Sound menu item is checked.
     *
     * @return true if sound is muted
     */
    public boolean isMuteSelected() {
        return myMuteItem.isSelected();
    }

    /**
     * Reads the bet entered by the player, ignoring any whitespace.
     *
     * @return the bet amount
     * @throws NumberFormatException if the text is not a whole number
     */
    public int getBetInput() throws NumberFormatException {
        final String text = myBetField.getText().replaceAll("\\s", "");
        return Integer.parseInt(text);
    }

    /**
     * Reads the starting bankroll entered by the player.
     *
     * @return the starting bankroll
     * @throws NumberFormatException if the text is not a whole number
     */
    public int getBankrollInput() throws NumberFormatException {
        return Integer.parseInt(myBankrollField.getText().trim());
    }

    /**
     * Asks the player to confirm exiting the application.
     *
     * @return true if the player chose Yes
     */
    public boolean confirmExit() {
        final int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to EXIT?",
            "Confirm Exit",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
        return choice == JOptionPane.YES_OPTION;
    }

    /**
     * Refreshes every label and control from the given game state and shows
     * the screen that matches it.
     *
     * @param playerWins the number of player wins
     * @param houseWins the number of house wins
     * @param d1 the first die value, or 0 if not yet rolled
     * @param d2 the second die value, or 0 if not yet rolled
     * @param point the current point, or 0 if none
     * @param bankroll the player's bankroll in dollars
     * @param bet the current bet in dollars
     * @param status the status message to display
     * @param gameOver whether the game has ended
     * @param isBankrollSet whether the starting bankroll has been chosen
     * @param betPlaced whether a bet is currently in play
     */
    public void updateView(final int playerWins, final int houseWins, final int d1, final int d2,
                           final int point, final int bankroll, final int bet,
                           final String status, final boolean gameOver,
                           final boolean isBankrollSet, final boolean betPlaced) {
        myPlayerWinLabel.setText("Player Wins: " + playerWins);
        myHouseWinLabel.setText("House Wins: " + houseWins);
        myDiceLabel.setText(d1 == 0 ? NO_DICE_TEXT
            : String.format("Dice: [ %d ] [ %d ] (Sum: %d)", d1, d2, d1 + d2));
        myPointLabel.setText(point == 0 ? NO_POINT_TEXT : "Point: " + point);
        myBankDisplayLabel.setText("Bankroll: $" + bankroll);
        myBetField.setText(String.valueOf(bet));
        myStatusLabel.setText(status);

        myBetField.setEnabled(!betPlaced && !gameOver);
        myPlaceBetButton.setEnabled(!betPlaced && !gameOver);
        myRollButton.setEnabled(betPlaced && !gameOver);

        showScreen(isBankrollSet ? GAME_SCREEN : START_SCREEN);
    }

    /**
     * Shows an information dialog.
     *
     * @param title the dialog title
     * @param message the message to display
     */
    public void showDialog(final String title, final String message) {
        JOptionPane.showMessageDialog(this, message, title, JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Adds the start and game screens to the card panel and shows the start
     * screen.
     */
    private void setupLayout() {
        myCardPanel.add(buildStartPanel(), START_SCREEN);
        myCardPanel.add(buildGamePanel(), GAME_SCREEN);
        add(myCardPanel, BorderLayout.CENTER);
        showScreen(START_SCREEN);
    }

    /**
     * Builds the Game and Help menus, with mnemonics and accelerators, and
     * installs the menu bar.
     */
    private void setupMenuBar() {
        final JMenuBar menuBar = new JMenuBar();

        final JMenu gameMenu = new JMenu("Game");
        gameMenu.setMnemonic(KeyEvent.VK_G);
        gameMenu.setToolTipText("Alt + G");
        myNewGameItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N, SHORTCUT_MASK));
        myExitItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, SHORTCUT_MASK));
        myMuteItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_M, SHORTCUT_MASK));
        gameMenu.add(myNewGameItem);
        gameMenu.addSeparator();
        gameMenu.add(myMuteItem);
        gameMenu.addSeparator();
        gameMenu.add(myExitItem);

        final JMenu helpMenu = new JMenu("Help");
        helpMenu.setMnemonic(KeyEvent.VK_H);
        helpMenu.setToolTipText("Alt + H");
        myRulesItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_R, SHORTCUT_MASK));
        myAboutItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F1, 0));
        helpMenu.add(myRulesItem);
        helpMenu.addSeparator();
        helpMenu.add(myAboutItem);

        menuBar.add(gameMenu);
        menuBar.add(helpMenu);
        setJMenuBar(menuBar);
    }

    /**
     * Builds the start screen, which has the title, the Start and About
     * buttons, and the starting bankroll field.
     *
     * @return the start screen panel
     */
    private JPanel buildStartPanel() {
        final JPanel startPanel = new JPanel(new BorderLayout(LAYOUT_GAP, LAYOUT_GAP));

        myTitleLabel.setFont(new Font("SansSerif", Font.BOLD, TITLE_FONT_SIZE));
        startPanel.add(myTitleLabel, BorderLayout.NORTH);

        final JPanel buttonPanel = new JPanel(new GridLayout(2, 1, 0, LAYOUT_GAP));
        buttonPanel.add(myStartButton);
        buttonPanel.add(myAboutButton);

        final JPanel centerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, LAYOUT_GAP));
        centerPanel.add(buttonPanel);
        startPanel.add(centerPanel, BorderLayout.CENTER);

        final JPanel bankrollPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        myBankrollLabel.setText("Starting bankroll: $");
        myBankrollLabel.setLabelFor(myBankrollField);
        bankrollPanel.add(myBankrollLabel);
        bankrollPanel.add(myBankrollField);
        startPanel.add(bankrollPanel, BorderLayout.SOUTH);

        return startPanel;
    }

    /**
     * Builds the game screen, which has the score and point labels, the dice
     * and status display, the roll button, and the bet controls.
     *
     * @return the game screen panel
     */
    private JPanel buildGamePanel() {
        final JPanel gamePanel = new JPanel(new BorderLayout(LAYOUT_GAP, LAYOUT_GAP));

        final JPanel topPanel = new JPanel(new GridLayout(2, 1));
        topPanel.add(myBankDisplayLabel);
        topPanel.add(myPointLabel);
        topPanel.add(myPlayerWinLabel);
        topPanel.add(myHouseWinLabel);

        myDiceLabel.setFont(new Font("SansSerif", Font.BOLD, DICE_FONT_SIZE));
        final JPanel centerPanel = new JPanel(new GridLayout(2, 1));
        centerPanel.add(myDiceLabel);
        centerPanel.add(myStatusLabel);

        final JPanel rollPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        rollPanel.add(myRollButton);

        final JPanel betPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        myPlaceBetButton.setToolTipText("ENTER");

        betPanel.add(new JLabel("Bet: $"));
        betPanel.add(myBetField);
        betPanel.add(myPlaceBetButton);

        final JPanel southPanel = new JPanel(new GridLayout(2, 1));
        southPanel.add(rollPanel);
        southPanel.add(betPanel);

        gamePanel.add(topPanel, BorderLayout.NORTH);
        gamePanel.add(centerPanel, BorderLayout.CENTER);
        gamePanel.add(southPanel, BorderLayout.SOUTH);
        return gamePanel;
    }

    /**
     * Binds the SPACE key to the roll button, makes the buttons non-focusable
     * so keyboard shortcuts keep working, and sets the shortcut tooltips.
     */
    private void setupButtonShortcuts() {
        getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
            .put(KeyStroke.getKeyStroke(KeyEvent.VK_SPACE, 0), "roll");
        getRootPane().getActionMap().put("roll", new AbstractAction() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                myRollButton.doClick();
            }
        });

        myRollButton.setFocusable(false);
        myPlaceBetButton.setFocusable(false);
        myStartButton.setFocusable(false);
        myAboutButton.setFocusable(false);

        myRollButton.setToolTipText("SPACE");
        myPlaceBetButton.setToolTipText("ENTER");
    }

}