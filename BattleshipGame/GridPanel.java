package BattleshipGame;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class GridPanel extends JPanel {
    final ArrayList<JLabel> grid;

    public GridPanel(){
        setLayout(new FlowLayout(FlowLayout.LEFT,0,0));
        grid = new ArrayList<>(100);
        for (int i = 0; i < 10; i++){
            for (int j = 0; j < 10; j++){
                JLabel label = new JLabel();
                label.setPreferredSize(new Dimension(66,66));
                label.setOpaque(true);
                label.setBackground(new Color(0,0,150));
                label.setBorder(BorderFactory.createEtchedBorder());
                grid.add(label);
            }
        }
        for (JLabel label: grid){
            this.add(label);
        }
    }
}
