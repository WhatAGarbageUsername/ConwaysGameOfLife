package Model;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.*;
import javax.swing.*;

public class GridOfButtons extends JPanel {

    private static final int ROWS = 25, COLS = 25, SIZE = 35, BORDER = 1;
    private static final Color BOARD_COLOR = Color.BLACK;

    public GridOfButtons() {

        setLayout(new GridLayout(ROWS, COLS, BORDER, BORDER));
        setBackground(BOARD_COLOR);

        CellFactory factory = new CellFactory(SIZE);
        boolean isSet = false;

        for (int col = 0; col < COLS; col++) {
            for (int row = 0; row < ROWS; row++) {
                add(factory.makeButton(isSet));
            }
        }
        this.initBoard();
    }

    public void initBoard() {
        JFrame f = new JFrame("Board Of Buttons");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new GridBagLayout());
        f.add(this);
        f.pack();
        f.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(()->new GridOfButtons());
    }
}

class CellFactory{

    private static final Color UNSET = Color.WHITE, SET = Color.BLACK;
    private final int size;
    private final ImageIcon unsetCell, setCell;

    public CellFactory(int size) {
        this.size = size;
        unsetCell = new ImageIcon(createImage(false));
        setCell = new ImageIcon(createImage(true));
    }

    JButton makeButton(boolean isSet){
        JButton cell = new JButton();
        cell.setPreferredSize(new Dimension(size, size));
        cell.setBackground(Color.WHITE);
        cell.setMargin(new Insets(0,0,0,0));
        cell.setBorderPainted(false);
        cell.setContentAreaFilled(false);
        //cell.setIcon(isSet ? setCell : unsetCell);

        final boolean[] state =  {isSet};
        cell.setIcon(state[0] ? setCell : unsetCell);

        cell.addActionListener(e-> {
            state[0] = !state[0];
            cell.setIcon(state[0] ? setCell : unsetCell);
        });


        return cell;
    }

    //construct image for button's icon
    private BufferedImage createImage(boolean isSet) {
        BufferedImage img = new BufferedImage(size , size,  BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = img.createGraphics();
        g2.setColor(isSet ? SET : UNSET);
        g2.fillRect(0,0,size,size);
        g2.dispose();
        return img;
    }
}


