package ch16;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;

public class QuizCardPlayer {
  // List to store quiz cards
  private ArrayList<QuizCard> cardList;

  // Index of the current card being shown
  private int currentCardIndex;

  // The currently displayed card
  private QuizCard currentCard;

  // GUI components
  private JTextArea display;
  private JFrame frame;
  private JButton nextButton;

  // Flag to track whether to show question or answer
  private boolean isShowAnswer;

  public static void main(String[] args) {
    // Launch the application
    QuizCardPlayer reader = new QuizCardPlayer();
    reader.go();
  }

  // Sets up the GUI
  public void go() {
    frame = new JFrame("Quiz Card Player");

    JPanel mainPanel = new JPanel();
    Font bigFont = new Font("sanserif", Font.BOLD, 24);

    // Text area to display question or answer
    display = new JTextArea(10, 20);
    display.setFont(bigFont);
    display.setLineWrap(true);
    display.setEditable(false);

    // Add scrollbars to the text area
    JScrollPane scroller = new JScrollPane(display);
    scroller.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
    scroller.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
    mainPanel.add(scroller);

    // Button to toggle between showing question and answer
    nextButton = new JButton("Show Question");
    nextButton.addActionListener(e -> nextCard());
    mainPanel.add(nextButton);

    // Create a menu to load card sets
    JMenuBar menuBar = new JMenuBar();
    JMenu fileMenu = new JMenu("File");

    JMenuItem loadMenuItem = new JMenuItem("Load card set");
    loadMenuItem.addActionListener(e -> open());

    fileMenu.add(loadMenuItem);
    menuBar.add(fileMenu);
    frame.setJMenuBar(menuBar);

    // Add everything to the frame
    frame.getContentPane().add(BorderLayout.CENTER, mainPanel);
    frame.setSize(500, 400);
    frame.setVisible(true);
  }

  // Logic for when the user clicks the button
  private void nextCard() {
    if (isShowAnswer) {
      // Show the answer if the question was just shown
      display.setText(currentCard.getAnswer());
      nextButton.setText("Next Card");
      isShowAnswer = false;
    } else {
      // Otherwise, show the next question
      if (currentCardIndex < cardList.size()) {
        showNextCard();
      } else {
        // No more cards left
        display.setText("That was last card");
        nextButton.setEnabled(false);
      }
    }
  }

  // Opens a file chooser dialog and loads selected card file
  private void open() {
    JFileChooser fileOpen = new JFileChooser();
    fileOpen.showOpenDialog(frame);
    loadFile(fileOpen.getSelectedFile());
  }

  // Loads quiz cards from a file
  private void loadFile(File file) {
    cardList = new ArrayList<>();
    currentCardIndex = 0;

    try {
      BufferedReader reader = new BufferedReader(new FileReader(file));
      String line;
      while ((line = reader.readLine()) != null) {
        makeCard(line); // Convert line to QuizCard
      }
      reader.close();
    } catch (IOException e) {
      System.out.println("Couldn't write the cardList out: " + e.getMessage());
    }

    // Show the first card
    showNextCard();
  }

  // Parses a line from the file and adds a new QuizCard to the list
  private void makeCard(String lineToParse) {
    String[] result = lineToParse.split("/"); // Assumes format: question/answer
    QuizCard card = new QuizCard(result[0], result[1]);
    cardList.add(card);
    System.out.println("made a card");
  }

  // Displays the next quiz card question
  private void showNextCard() {
    currentCard = cardList.get(currentCardIndex);
    currentCardIndex++;
    display.setText(currentCard.getQuestion());
    nextButton.setText("Show Answer");
    isShowAnswer = true;
  }
}
