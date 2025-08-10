package stats;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/**
 * Standard deviation calculator GUI application.
 */
public class StandardDeviationGui extends JFrame {


  /**
   * Creates the main application window.
   */
  public StandardDeviationGui() {
    setTitle("Standard Deviation Calculator");
    setSize(450, 300);
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    setLocationRelativeTo(null);
    createUi();
  }

  /**
   * Launches the application.
   *
   * @param args command-line arguments
   */
  public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> new StandardDeviationGui().setVisible(true));
  }

  /**
   * Creates and arranges UI components in the window.
   */
  private void createUi() {
    JTextField inputField;
    JTextArea resultArea;
    final JLabel label = new JLabel("Enter numbers separated by commas:");
    inputField = new JTextField();
    JButton calculateButton = new JButton("Calculate");
    resultArea = new JTextArea();
    resultArea.setEditable(false);
    final JScrollPane scroll = new JScrollPane(resultArea);

    calculateButton.addActionListener(e -> {
      try {
        String input = inputField.getText();
        double[] numbers = parseInput(input);
        double stdDev = calculateStandardDeviation(numbers);
        resultArea.setText("Standard Deviation: " + stdDev);
      } catch (InvalidInputException ex) {
        resultArea.setText("Input Error: " + ex.getMessage());
      } catch (Exception ex) {
        resultArea.setText("Unexpected Error: " + ex.getMessage());
      }
    });


    setLayout(new GridLayout(5, 1));
    add(label);
    add(inputField);
    add(calculateButton);
    add(scroll);
  }

  /**
   * Parses user input into an array of doubles.
   *
   * @param input comma-separated numbers
   * @return array of doubles
   * @throws InvalidInputException if any number is invalid
   */
  private double[] parseInput(String input) throws InvalidInputException {
    if (input.trim().isEmpty()) {
      throw new InvalidInputException("Input cannot be empty.");
    }
    String[] tokens = input.split(",");
    double[] numbers = new double[tokens.length];
    for (int i = 0; i < tokens.length; i++) {
      try {
        numbers[i] = parseDouble(tokens[i].trim());
      } catch (NumberFormatException e) {
        throw new InvalidInputException(
            "Invalid number at position " + (i + 1) + ": '" + tokens[i].trim() + "'");
      }
    }
    return numbers;
  }

  /**
   * Parses a string into a double without using {@link Double#parseDouble(String)}.
   *
   * @param str string representation of a number
   * @return parsed double
   * @throws NumberFormatException if format is invalid
   */
  private double parseDouble(String str) throws NumberFormatException {
    double result = 0;
    boolean decimalSeen = false;
    double fractional = 0.1;
    boolean negative = false;
    if (str.startsWith("-")) {
      negative = true;
      str = str.substring(1);
    }
    for (int i = 0; i < str.length(); i++) {
      char c = str.charAt(i);
      if (c == '.') {
        if (decimalSeen) {
          throw new NumberFormatException("Multiple decimals");
        }
        decimalSeen = true;
      } else if (c >= '0' && c <= '9') {
        int digit = c - '0';
        if (!decimalSeen) {
          result = result * 10 + digit;
        } else {
          result = result + digit * fractional;
          fractional /= 10;
        }
      } else {
        throw new NumberFormatException("Invalid character: " + c);
      }
    }
    return negative ? -result : result;
  }

  /**
   * Calculates the standard deviation of the given data.
   *
   * @param data array of numbers
   * @return standard deviation
   */
  private double calculateStandardDeviation(double[] data) {
    int n = data.length;
    if (n == 0) {
      return 0;
    }
    double sum = 0;
    for (double v : data) {
      sum += v;
    }
    double mean = sum / n;
    double varianceSum = 0;
    for (double v : data) {
      varianceSum += (v - mean) * (v - mean);
    }
    double variance = varianceSum / n;
    return sqrt(variance);
  }

  /**
   * Computes the square root using Newton's method.
   *
   * @param number the number
   * @return square root
   */
  private double sqrt(double number) {
    double guess = number / 2.0;
    double epsilon = 0.00001;
    while (absolute(guess * guess - number) >= epsilon) {
      guess = (guess + number / guess) / 2.0;
    }
    return guess;
  }

  /**
   * Returns the absolute value of a number.
   *
   * @param value input number
   * @return absolute value
   */
  private double absolute(double value) {
    return value < 0 ? -value : value;
  }

  /**
   * Exception thrown when input is invalid.
   */
  public static class InvalidInputException extends Exception {

    /**
     * Constructs an D3.StandardDeviationGui.InvalidInputException with a specified message.
     *
     * @param message the detail message
     */
    public InvalidInputException(String message) {
      super(message);
    }

  }
}
