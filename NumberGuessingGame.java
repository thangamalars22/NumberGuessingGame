package NumberGuessingGame;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import javax.sound.sampled.*;
import java.io.File;
class NumberGuessingGame extends JFrame implements ActionListener {
    private static final long serialVersionUID = 1L;
    private Random random = new Random();
    private int numberToGuess = random.nextInt(100) + 1;
    private int attempts = 0;

    private JTextField guessField;
    private JLabel messageLabel, attemptsLabel;
    private JButton guessButton, restartButton;

    public NumberGuessingGame () {
        setTitle("Number Guessing Game 🎯");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window
        setLayout(new GridLayout(6, 1));
        getContentPane().setBackground(new Color(230, 240, 255)); // Light background

        messageLabel = new JLabel("Guess a number between 1 and 100:", SwingConstants.CENTER);
        messageLabel.setFont(new Font("Arial", Font.BOLD, 16));

        guessField = new JTextField();
        guessField.setHorizontalAlignment(JTextField.CENTER);

        attemptsLabel = new JLabel("Attempts: 0", SwingConstants.CENTER);
        attemptsLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        guessButton = new JButton("Submit Guess");
        guessButton.setBackground(new Color(130, 200, 255));
        guessButton.setFont(new Font("Arial", Font.BOLD, 14));
        guessButton.addActionListener(this);

        restartButton = new JButton("Restart Game");
        restartButton.setBackground(new Color(255, 170, 170));
        restartButton.setFont(new Font("Arial", Font.BOLD, 14));
        restartButton.addActionListener(e -> restartGame());

        add(messageLabel);
        add(guessField);
        add(guessButton);
        add(attemptsLabel);
        add(restartButton);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String userText = guessField.getText();
        try {
            int userGuess = Integer.parseInt(userText);
            attempts++;
            attemptsLabel.setText("Attempts: " + attempts);

            if (userGuess == numberToGuess) {
                playSuccessSound();
                JOptionPane.showMessageDialog(this, 
                    "🎉 Correct! You guessed it in " + attempts + " attempts!",
                    "Winner!", JOptionPane.INFORMATION_MESSAGE);
            } else if (userGuess < numberToGuess) {
                messageLabel.setText("Too Low! Try Again ⬆️");
            } else {
                messageLabel.setText("Too High! Try Again ⬇️");
            }
        } catch (NumberFormatException ex) {
            messageLabel.setText("❌ Please enter a valid number!");
        }
    }

    private void restartGame() {
        numberToGuess = random.nextInt(100) + 1;
        attempts = 0;
        attemptsLabel.setText("Attempts: 0");
        messageLabel.setText("Guess a number between 1 and 100:");
        guessField.setText("");
    }

    private void playSuccessSound() {
        try {
            // You can add any .wav sound file in your project folder
            File soundFile = new File("success.wav");
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
        } catch (Exception ex) {
            System.out.println("Sound error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new NumberGuessingGame();
    }
}
