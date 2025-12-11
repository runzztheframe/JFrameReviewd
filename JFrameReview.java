
import javax.swing.*;

class SimpleJFrame extends JFrame {
    public SimpleJFrame(){
        setSize(500,300);
        setLocationRelativeTo(null); // set window to center
        setVisible(true);

    }

    public static void main(String[] args) {
        new SimpleJFrame();
    }
}
