package OOP.Sketch;

import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTextField; // Import FlowLayout to arrange components side-by-side

public class Main {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Test first !");
        frame.setSize(400, 200); // Adjusted size to be a bit more reasonable for a test window
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Set the layout so the button and text field don't overlap
        frame.setLayout(new FlowLayout());

        JButton button = new JButton("Click me");
        button.addActionListener(e ->
            JOptionPane.showMessageDialog(frame, "Hello Java")
        );

        // 1. Fixed the syntax error here (added "JTextField" and a column width of 20)
        JTextField field = new JTextField(35); 

        frame.add(button);
        
        // 2. Don't forget to add the text field to the frame!
        frame.add(field); 
        
        frame.setVisible(true);
    }
}