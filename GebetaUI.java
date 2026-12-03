/* Group Members
1. Rabiya Abduljelil
2. Leul General
3. Mikiyas Dereje
4. Elham Saleh
5. Nuhamin Ambaye
6. Amdebrhan Worku
7. Ezedin Nassir
8. Yoseph Asfaw
9. Simret Daniel

*/

import java.awt.event.*;
import javax.swing.*;



class GamePanel extends JFrame implements ActionListener{
  
  // for keeping tracking of turns and scores
  boolean player1 = true;
  boolean player2 = false;
  int score1 = 0;
  int score2 = 0;

  // Tracks and builds the holes and buttons for the game.
  int holes[] = new int[12];
  JButton[] buttons = new JButton[12];
  JButton rules = new JButton("Game Rules");
  JButton saveButton = new JButton("Save Game");
  JButton loadButton = new JButton("Load Game");

  // for displaying turns and scores
  String player1Turn = "Player 1's Turn!";
  String player2Turn = "Player 2's Turn!";
  JLabel playerTurn = new JLabel(player1Turn);
  JLabel player1Score = new JLabel("Player 1 Score: " + score1 + "    ||   ");
  JLabel player2Score = new JLabel("Player 2 Score: " + score2);

  GamePanel(){

    // treats the game panel as a border layout to allow for easier placement of the board and score/turn labels.
    setLayout(new java.awt.BorderLayout());


    /* puts the score and turn labels in a panel and
    at the bottom and top of the game panel, respectively.*/
    JPanel scorePanel = new JPanel();
    JPanel turnPanel = new JPanel();
    turnPanel.add(playerTurn);
    scorePanel.add(player1Score);
    scorePanel.add(player2Score);
    add(turnPanel, java.awt.BorderLayout.NORTH);
    add(scorePanel, java.awt.BorderLayout.SOUTH);


    //puts the buttons in a panel in the bottom of the game panel.
    JPanel board = new JPanel();
    board.setLayout(new java.awt.GridLayout(2, 6));
    board.setBounds(200, 200, 900, 300);
    add(board, java.awt.BorderLayout.CENTER);


    // Creating buttons(holes) and assigning 4 stones in each hole.
    for (int i=0; i<12; i++){
      holes[i]=4;
      buttons[i] = new JButton("" + 4);

      // traces the button clicks and sends them to the actionPerformed method.
      buttons[i].addActionListener(this);
    }
    rules.addActionListener(this);
    saveButton.addActionListener(this);
    scorePanel.add(saveButton);
    loadButton.addActionListener(this);
    scorePanel.add(loadButton);
    
    turnPanel.add(rules);
   /* Button Layout for easier counter clockwise sowing of stones.
    5  4  3  2  1  0
    6  7  8  9 10 11  */

    // 1st row
    board.add(buttons[5]);
    board.add(buttons[4]);
    board.add(buttons[3]);
    board.add(buttons[2]);
    board.add(buttons[1]);
    board.add(buttons[0]);
    // 2nd row
    board.add(buttons[6]);
    board.add(buttons[7]);
    board.add(buttons[8]);
    board.add(buttons[9]);
    board.add(buttons[10]);
    board.add(buttons[11]);
  }
  
  // Replays to the button clicks
  @Override
  public void actionPerformed(java.awt.event.ActionEvent e) {

    if (e.getSource() == saveButton) {
      // saveGameResult("In Progress");
      JOptionPane.showMessageDialog(this, "Game saved!");
      return;
    }

    if (e.getSource() == rules) {
      String rulesText = "This is a 2 player's game. Determine the first player by flipping a coin.\n" +
                      "1. Select one of your own holes that has stones.\n" +
                      "2. The game will automatically pick up all stones and\n" + 
                      "   sow one by one counter-clockwise.\n" +
                      "3. If the last stone lands in a non-empty hole, the game will\n" + 
                      "   keep sowing from there.\n" +
                      "4. If the last stone lands in an empty hole, the stones are collected in the opposite hole as points.\n" +
                      "5. After collecting, it's the next player's turn to pick a new hole and go.\n" +
                      "6. If your side is empty on your turn, all remaining stones from the opponent's\n" + 
                      " side are scored by opponent and the game ends.";
      JOptionPane.showMessageDialog(this, rulesText, "Game Rules", JOptionPane.INFORMATION_MESSAGE);
      return;
    }

    if (e.getSource() == loadButton) {
      // loadGame();
      return;
    }

    for (int i=0; i<12; i++){
      if(e.getSource() == buttons[i]){
        System.out.println("Button " + (i + 1) + " - clicked! ");

        // Resticting bottom row for player1 and top row for player2
        if(player1 == true){
          
          if(i < 6){
            String message = "Player 1 can only sow from the bottom row! Pick another hole to sow from.";
            System.out.println(message);
            JOptionPane.showMessageDialog(this, message);
            return;
          }
        } else if(player2 == true){
          if(i > 5){
            String message = "Player 2 can only sow from the top row! Pick another hole to sow from.";
            System.out.println(message);
            JOptionPane.showMessageDialog(this, message);
            return;
          }
        }

        
        int stones = holes[i];

        if (stones == 0){
          String message = "This hole is empty. Pick another hole to sow from.";
          System.out.println(message);
          JOptionPane.showMessageDialog(this, message);
         return;
        }

        else{
          holes[i] = 0;
          buttons[i].setText("" + holes[i]);
          int currentHole = i;

         while (stones > 0){
            currentHole++;
            currentHole = currentHole % 12;
            holes[currentHole]++;
            buttons[currentHole].setText("" + holes[currentHole]);
            stones--;

           if(stones == 0){
              if(holes[currentHole] == 1){
                String message = "Result: ";
                System.out.println("Last stone landed in an empty hole.");

                if (player1 == true) {

                  if (isRowEmpty(6, 11)) {
                    collectRemainingStones(0, 5, true);
                    showResultAndEnd();
                  }

                  else{
                  score1 += holes[11 - currentHole];
                  JOptionPane.showMessageDialog(this, message + " You scored " + holes[11 - currentHole] + " points.");
                  player1Score.setText("Player 1 Score: " + score1 + "    ||   ");
                  holes[11 - currentHole] = 0;
                  buttons[11 - currentHole].setText("" + holes[11 - currentHole]);
                  player1 = false; 
                  player2 = true;
                  playerTurn.setText(player2Turn);

                  if (isRowEmpty(0, 5)) {
                    collectRemainingStones(6, 11, false);
                    showResultAndEnd();
                  }

                  JOptionPane.showMessageDialog(this, player2Turn);
                  return;}
                } 


                  if (player2 == true) {

                  score2 += holes[11 - currentHole];

                  if (isRowEmpty(0, 5)) {
                    collectRemainingStones(6, 11, false);
                    showResultAndEnd();
                  }
                  
                  else{
                  JOptionPane.showMessageDialog(this, message + " You scored " + holes[11 - currentHole] + " points.");
                  player2Score.setText("Player 2 Score: " + score2);
                  holes[11 - currentHole] = 0;
                  buttons[11 - currentHole].setText("" + holes[11 - currentHole]);
                  player1 = true; 
                  player2 = false;
                  playerTurn.setText(player1Turn);

                  if (isRowEmpty(6, 11)) {
                    collectRemainingStones(0, 5, true);
                    showResultAndEnd();
                  }

                  JOptionPane.showMessageDialog(this, player1Turn);
                  return;}
                }

              }
          
              else if (holes[currentHole] > 1) { 
                stones += holes[currentHole];
                holes[currentHole] = 0;
                buttons[currentHole].setText("" + holes[currentHole]);
              }
            
            }
          }

        
        }  
      }
       
    }
      
      
  }

  boolean isRowEmpty(int start, int end) {
  for (int k = start; k <= end; k++) {
    if (holes[k] != 0) {
      return false;
    }
  }
  return true;
}

void collectRemainingStones(int start, int end, boolean addToScore1) {
  int total = 0;
  for (int k = start; k <= end; k++) {
    total += holes[k];
    holes[k] = 0;
    buttons[k].setText("" + holes[k]);
  }
  if (addToScore1) {
    score1 += total;
    player1Score.setText("Player 1 Score: " + score1 + "    ||   ");
  } else {
    score2 += total;
    player2Score.setText("Player 2 Score: " + score2);
  }
}

void showResultAndEnd() {
  String result;
  if (score1 > score2) {
    result = "Player 1 WINS!";
  } else if (score2 > score1) {
    result = "Player 2 WINS!";
  } else {
    result = "It's a Tie!";
  }
  JOptionPane.showMessageDialog(this, result);
  // saveGameResult(result);
  JOptionPane.showMessageDialog(this, "Game ended. GoodBye!");
  System.exit(0);
}



}

  







public class GebetaUI {
  public static void main(String args[]) {
    GamePanel gamePanel = new GamePanel();
    gamePanel.setVisible(true);
    gamePanel.setSize(900, 500);
    gamePanel.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    gamePanel.setTitle("Gebeta Game - Joom Effes - By Us");
    gamePanel.setResizable(true);
    gamePanel.setLocationRelativeTo(null);
  }
}
