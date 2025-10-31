import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RadioButtonDemo extends JFrame implements ActionListener {
     
    private JRadioButton birdButton, catButton, dogButton, rabbitButton, pigButton;
    private ButtonGroup group;
    private JLabel imageLabel;

    public RadioButtonDemo() {
        setTitle("RadioButtonDemo");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // ----- Left panel for radio buttons -----
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new GridLayout(5, 1, 5, 5));

        birdButton = new JRadioButton("Bird");
        catButton = new JRadioButton("Cat");
        dogButton = new JRadioButton("Dog");
        rabbitButton = new JRadioButton("Rabbit");
        pigButton = new JRadioButton("Pig");

        // Grouping buttons
        group = new ButtonGroup();
        group.add(birdButton);
        group.add(catButton);
        group.add(dogButton);
        group.add(rabbitButton);
        group.add(pigButton);

        //  buttons to lhs
        leftPanel.add(birdButton);
        leftPanel.add(catButton);
        leftPanel.add(dogButton);
        leftPanel.add(rabbitButton);
        leftPanel.add(pigButton);

        //  action listeners
        birdButton.addActionListener(this);
        catButton.addActionListener(this);
        dogButton.addActionListener(this);
        rabbitButton.addActionListener(this);
        pigButton.addActionListener(this);

        // ----- Right panel for message -----
        JPanel rightPanel = new JPanel();
        imageLabel = new JLabel("Select a pet", SwingConstants.CENTER);
        imageLabel.setFont(new Font("Arial", Font.BOLD, 16));
        rightPanel.add(imageLabel);

        // ----- Adding both panels to frame -----
        add(leftPanel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String pet = "";
        if (e.getSource() == birdButton) pet = "Bird";
        else if (e.getSource() == catButton) pet = "Cat";
        else if (e.getSource() == dogButton) pet = "Dog";
        else if (e.getSource() == rabbitButton) pet = "Rabbit";
        else if (e.getSource() == pigButton) pet = "Pig";

        
        JOptionPane.showMessageDialog(this, "You selected: " + pet);
        imageLabel.setText("Selected: " + pet);
    }

    public static void main(String[] args) {
        new RadioButtonDemo();
    }
}
