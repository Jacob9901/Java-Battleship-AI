package BattleshipGame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class Frame extends JFrame implements ActionListener{ // GUI for the game
    private boolean isTargetSuccessful;
    private boolean isPlacementSuccessful;
    private final JButton submitButton;
    private final JTextField userInputTextField;
    private final GameLogic gameLogic;
    private final MessageGrabber messageGrabber;
    private final JTextArea historyTextArea;
    private final JTextArea instructionsTextArea;
    private final JComboBox<String> shipDropDown;
    private String selectedShip = "PatrolBoat";
    private final JScrollPane historyScrollPane;
    private final GridPanel shipGrid;
    private final GridPanel targetGrid;
    private final JPanel titlePanel;
    private final JPanel bannerPanel;
    private final JPanel extraPanel;
    private final JPanel boardPanel;
    private final JPanel textPanel;
    private final JLabel letterCoordinateLabel;
    private final JLabel letterCoordinateLabelTwo;
    private final JLabel numberCoordinateLabel;
    private final JLabel gridNamesLabel;
    private final JLabel titleLabel;

    public Frame(){
        submitButton = new JButton("Submit");
        submitButton.addActionListener(this);
        submitButton.setFocusable(false);
        submitButton.setPreferredSize(new Dimension(100,40));
        submitButton.setBorder(BorderFactory.createEtchedBorder());

        userInputTextField = new JTextField();
        userInputTextField.setBackground(new Color(224,224,224));
        userInputTextField.setPreferredSize(new Dimension(350,40));
        userInputTextField.setBorder(BorderFactory.createEtchedBorder());

        historyTextArea = new JTextArea(1,30);
        historyTextArea.setBackground(new Color(180,206,215));
        historyTextArea.setWrapStyleWord(true);
        historyTextArea.setLineWrap(true);
        historyTextArea.setEditable(false);

        historyScrollPane = new JScrollPane(historyTextArea);
        historyScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        historyScrollPane.setPreferredSize(new Dimension(350,500));
        historyScrollPane.setBorder(BorderFactory.createEtchedBorder());

        instructionsTextArea = new JTextArea(1,1);
        instructionsTextArea.setPreferredSize(new Dimension(350,80));
        instructionsTextArea.setBackground(new Color(180,206,215));
        instructionsTextArea.setLineWrap(true);
        instructionsTextArea.setWrapStyleWord(true);
        instructionsTextArea.setEditable(false);
        instructionsTextArea.setBorder(BorderFactory.createEtchedBorder());

        shipGrid = new GridPanel();
        shipGrid.setPreferredSize(new Dimension(660,660));

        targetGrid = new GridPanel();
        targetGrid.setPreferredSize(new Dimension(660,660));

        letterCoordinateLabel = new JLabel();
        letterCoordinateLabel.setText("<HTML>A<br>B<br>C<br>D<br>E<br>F<br>G<br>H<br>I<br>J</HTML>");
        letterCoordinateLabel.setPreferredSize(new Dimension(50,660));
        letterCoordinateLabel.setFont(new Font("Times New Roman", Font.BOLD,58));
        letterCoordinateLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        letterCoordinateLabel.setBackground(new Color(0,0,153));
        letterCoordinateLabel.setOpaque(true);
        letterCoordinateLabel.setForeground(Color.black);

        letterCoordinateLabelTwo = new JLabel();
        letterCoordinateLabelTwo.setText("<HTML>A<br>B<br>C<br>D<br>E<br>F<br>G<br>H<br>I<br>J</HTML>");
        letterCoordinateLabelTwo.setPreferredSize(new Dimension(50,660));
        letterCoordinateLabelTwo.setFont(new Font("Times New Roman", Font.BOLD,58));
        letterCoordinateLabelTwo.setHorizontalAlignment(SwingConstants.RIGHT);
        letterCoordinateLabelTwo.setBackground(new Color(0,0,153));
        letterCoordinateLabelTwo.setOpaque(true);
        letterCoordinateLabelTwo.setForeground(Color.black);

        numberCoordinateLabel = new JLabel();
        numberCoordinateLabel.setText(" 1  2   3   4  5  6   7  8  9  10    1   2   3  4  5  6   7   8  9  10");
        numberCoordinateLabel.setPreferredSize(new Dimension(1368,70));
        numberCoordinateLabel.setFont(new Font("Times New Roman", Font.BOLD,58));
        numberCoordinateLabel.setForeground(Color.black);
        numberCoordinateLabel.setOpaque(true);
        numberCoordinateLabel.setBackground(new Color(0,0,153));
        numberCoordinateLabel.setVerticalAlignment(SwingConstants.BOTTOM);

        gridNamesLabel = new JLabel();
        gridNamesLabel.setText("              Ship Grid                            Target Grid");
        gridNamesLabel.setFont(new Font("Times New Roman", Font.BOLD,58));
        gridNamesLabel.setPreferredSize(new Dimension(1368,100));
        gridNamesLabel.setForeground(Color.black);
        gridNamesLabel.setBackground(new Color(0,0,153));
        gridNamesLabel.setOpaque(true);
        gridNamesLabel.setBorder(BorderFactory.createEtchedBorder());

        titleLabel = new JLabel();
        titleLabel.setText("BATTLESHIP");
        titleLabel.setPreferredSize(new Dimension(412,170));
        titleLabel.setFont(new Font("Times New Roman", Font.BOLD,60));
        titleLabel.setBorder(BorderFactory.createLineBorder(Color.red,12));
        titleLabel.setForeground(Color.red);
        titleLabel.setBackground(new Color(148,194,218));
        titleLabel.setOpaque(true);

        String[] ships = {"PatrolBoat","Destroyer","Submarine","Carrier","Battleship"};
        shipDropDown = new JComboBox<>(ships);
        shipDropDown.addActionListener(this);
        shipDropDown.setPreferredSize(new Dimension(250,40));
        shipDropDown.setBorder(BorderFactory.createEtchedBorder());

        titlePanel = new JPanel(new FlowLayout(FlowLayout.CENTER,0,0));
        titlePanel.setPreferredSize(new Dimension(412,170));
        titlePanel.setOpaque(false);
        titlePanel.setBackground(Color.green);
        titlePanel.add(titleLabel);

        bannerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER,0,0));
        bannerPanel.setPreferredSize(new Dimension(1368,170));
        bannerPanel.setOpaque(false);
        bannerPanel.setBackground(Color.red);
        bannerPanel.add(gridNamesLabel);
        bannerPanel.add(numberCoordinateLabel);

        extraPanel = new JPanel();
        extraPanel.setPreferredSize(new Dimension(1780,170));
        extraPanel.setOpaque(false);
        extraPanel.setBackground(Color.ORANGE);

        textPanel = new JPanel(new FlowLayout(FlowLayout.CENTER,0,0));
        textPanel.setOpaque(false);
        textPanel.setBackground(Color.gray);
        textPanel.setPreferredSize(new Dimension(360,660));
        textPanel.add(instructionsTextArea);
        textPanel.add(shipDropDown);
        textPanel.add(submitButton);
        textPanel.add(userInputTextField);
        textPanel.add(historyScrollPane);

        boardPanel = new JPanel(new FlowLayout(FlowLayout.CENTER,0,0));
        boardPanel.setOpaque(false);
        boardPanel.setBackground(Color.MAGENTA);
        boardPanel.setPreferredSize(new Dimension(1430,660));
        boardPanel.add(letterCoordinateLabel);
        boardPanel.add(shipGrid);
        boardPanel.add(letterCoordinateLabelTwo);
        boardPanel.add(targetGrid);

        this.setLayout(new FlowLayout(FlowLayout.CENTER,0,0));
        this.setTitle("BattleShip");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1820,1040);
        this.setResizable(false);
        this.setVisible(true);
        this.getContentPane().setBackground(new Color(148,194,218));
        this.add(titlePanel);
        this.add(bannerPanel);
        this.add(textPanel);
        this.add(boardPanel);
        this.add(extraPanel);
        userInputTextField.requestFocusInWindow();

        messageGrabber = new MessageGrabber(historyTextArea,instructionsTextArea);
        gameLogic = new GameLogic(messageGrabber, 1, 10);
        messageGrabber.sendInstructionStatement("Welcome! Use the dropdown menu to select a ship to place, then enter an appropriate number of coordinate pairs like \"A5\" and hit the submit button.");
    }
    private void updateBoard(String actionType){ // Method to update the game's boards on the GUI
        if (actionType.equals("placement")){
            List<Cell> shipPlacement = gameLogic.getLastPlacedShip();
            String shipType = gameLogic.getLastPlacedShipType();
            List<String> idList = new ArrayList<>();
            List<Integer> intList = new ArrayList<>();
            for (Cell c: shipPlacement){
                idList.add(c.getId());
            }
            for (String id: idList){
                intList.add(cellIDToIndex(id));
            }
            for (Integer integer: intList){
                shipGrid.grid.get(integer).setBackground(Color.gray);
                shipGrid.grid.get(integer).setText(shipType);
            }
        }
        if (actionType.equals("target")){
            if (isTargetSuccessful){
                Cell playerTarget = gameLogic.getLastTargetCell();
                String playerTargetID = playerTarget.getId();
                int playerTargetIndex = cellIDToIndex(playerTargetID);
                Peg pegOne = playerTarget.getOccupyingPeg();
                if (pegOne.getColor().equals("Red")){
                    targetGrid.grid.get(playerTargetIndex).setBackground(Color.red);
                }
                if (pegOne.getColor().equals("White")){
                    targetGrid.grid.get(playerTargetIndex).setBackground(Color.white);
                }
                Cell AITarget = gameLogic.getLastAITargetCell();
                String AITargetID = AITarget.getId();
                int AITargetIndex = cellIDToIndex(AITargetID);
                Peg pegTwo = AITarget.getOccupyingPeg();
                if (pegTwo.getColor().equals("Red")){
                    shipGrid.grid.get(AITargetIndex).setBackground(Color.red);
                }
            }
        }
    }
    private int cellIDToIndex(String id){ // Method to convert a cell's id into an index for the game's board's list of cells
        String letter = id.substring(0,1);
        String number = id.substring(1);
        if (letter.equals("A")){
            return (Integer.parseInt(number) - 1);
        } else {
            char c = letter.charAt(0);
            int i = ConvertCharToIntCoordinate.convert(c) * 10;
            return i + (Integer.parseInt(number) - 1);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) { // Makes the button play the game
        if (e.getSource() == submitButton){
            String sendToGame = userInputTextField.getText();
            if (gameLogic.getPlacementCount() < 5){
                if (!gameLogic.isShipAlreadyPlaced(selectedShip)) {
                    isPlacementSuccessful = gameLogic.setupPhase(selectedShip, sendToGame);
                    if (isPlacementSuccessful){
                        updateBoard("placement");
                    }
                }  else{
                    messageGrabber.sendErrorStatement(selectedShip + " already placed please try again");
                }
            } else{
               isTargetSuccessful = gameLogic.mainPhase(sendToGame);
               if (isTargetSuccessful){
                   updateBoard("target");
               }
            }
        }
        if (gameLogic.getPlacementCount() == 5){
            instructionsTextArea.setText("");
            messageGrabber.sendInstructionStatement("Ship placement finished! Next enter a valid coordinate pair like \"C3\" that you have not already targeted and hit the submit button.");
            shipDropDown.setEnabled(false);
        }
        if (e.getSource() == shipDropDown){
            selectedShip = String.valueOf(shipDropDown.getSelectedItem());
        }
        boolean gameStatus = gameLogic.isGameStatus();
        if (!gameStatus){
            submitButton.setEnabled(false);
        }
        userInputTextField.setText("");
    }
}
