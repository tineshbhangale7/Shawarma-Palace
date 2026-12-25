import javax.swing.*;
import java.awt.*;

class Shawarma extends JFrame{
    Shawarma()
    {
        Font f1 = new Font("Calibri",Font.BOLD,40);
        Font f2 = new Font("Calibri",Font.BOLD,22);
        Font f3 = new Font("Calibri",Font.PLAIN,22);

        JLabel title = new JLabel("Shawarma King",JLabel.CENTER);
        title.setFont(f1);
        title.setBounds(250,10,300,60);

        JLabel l1 = new JLabel("Select type: ");
        l1.setFont(f2);
        l1.setBounds(150,70,200,30);

        JRadioButton r1 = new JRadioButton("Veg");
        r1.setFont(f3);
        r1.setBounds(150,100,200,40);

        JRadioButton r2 = new JRadioButton("Non Veg");
        r2.setFont(f3);
        r2.setBounds(450,100,200,40);

        ButtonGroup g1 = new ButtonGroup();
        g1.add(r1);
        g1.add(r2);

        String[] menu = {"Chicken Shawarma","Paneer Shawarma","Veg Shawarma","Cheese Shawarma","Special Shawarma"};
        JComboBox<String> box = new JComboBox<>(menu);
        box.setFont(f3);
        box.setBounds(150,160,500,40);

        JLabel l2 = new JLabel("Select Spicyness: ");
        l2.setFont(f2);
        l2.setBounds(150,210,200,30);

        JSlider s1 = new JSlider(1,10,5);
        s1.setFont(f3);
        s1.setBounds(150,240,500,70);
        s1.setMajorTickSpacing(1);
        s1.setPaintLabels(true);
        s1.setPaintTicks(true);

        JLabel l3 = new JLabel("Select fillings: ");
        l3.setFont(f2);
        l3.setBounds(150,320,200,30);

        JCheckBox b1 = new JCheckBox("Cheese");
        JCheckBox b2 = new JCheckBox("Tandoori Mayo");
        JCheckBox b3 = new JCheckBox("Mexican Sauce");

        b1.setFont(f3);
        b2.setFont(f3);
        b3.setFont(f3);

        b1.setBounds(150,350,200,30);
        b2.setBounds(150,380,200,30);
        b3.setBounds(150,410,200,30);

        JButton order = new JButton("Order");
        order.setFont(f3);
        order.setBounds(350,440,100,40);

        order.addActionListener(
                a->{
                    String finalOrder = "";

                    if(r1.isSelected())
                    {
                        finalOrder = finalOrder + "Veg" + "\n";
                    }
                    else if(r2.isSelected())
                    {
                        finalOrder = finalOrder + "Non Veg" + "\n";
                    }

                    finalOrder = finalOrder + box.getSelectedItem() + "\n";

                    int level = s1.getValue();

                    finalOrder = finalOrder + "Spicyness level : "+ level + "\n";

                    if(b1.isSelected())
                    {
                        finalOrder = finalOrder + "Cheese" + "\n";
                    }
                    if(b2.isSelected())
                    {
                        finalOrder = finalOrder + "Tandoori Mayo" + "\n";
                    }
                    if(b3.isSelected())
                    {
                        finalOrder = finalOrder + "Mexican Sauce" + "\n";
                    }
                    JOptionPane.showMessageDialog(null,finalOrder);
                }
        );

        Container c = getContentPane();
        c.setLayout(null);
        c.add(title);
        c.add(l1);
        c.add(r1);
        c.add(r2);
        c.add(box);
        c.add(l2);
        c.add(s1);
        c.add(l3);
        c.add(b1);
        c.add(b2);
        c.add(b3);
        c.add(order);
        c.setBackground(new Color(255,255,80));

        setVisible(true);
        setSize(800,550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setTitle("Shawarma Palace");
    }
}

class ShawarmaPalace
{
    static void main() {
        Shawarma obj1 = new Shawarma();
    }
}