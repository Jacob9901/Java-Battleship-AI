package BattleshipGame;

import javax.swing.*;

public class MessageGrabber { // Class for sending messages from the game to the GUI

    JTextArea history;
    JTextArea instructions;

    public MessageGrabber(JTextArea history, JTextArea instructions){
        this.history = history;
        this.instructions = instructions;
    }
    public void sendInstructionStatement(String message){
        instructions.setText("");
        instructions.append(message + "\n");
    }
    public void sendHistoryStatement(String message){
        history.append(message + "\n");
    }
    public void sendErrorStatement(String message){
        history.append(message + "\n");
    }
}
