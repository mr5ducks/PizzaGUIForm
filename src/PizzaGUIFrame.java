import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class PizzaGUIFrame extends JFrame
{
    private JRadioButton thinCrust;
    private JRadioButton regularCrust;
    private JRadioButton deepDishCrust;
    private JComboBox<String> sizeCombo;
    private JCheckBox pepperoni;
    private JCheckBox sausage;
    private JCheckBox mushrooms;
    private JCheckBox onions;
    private JCheckBox monsterClaws;
    private JCheckBox alienCheese;
    private JTextArea receiptArea;
    private JButton orderButton;
    private JButton clearButton;
    private JButton quitButton;
    public PizzaGUIFrame()
    {
    setTitle("Pizza Order Form");
    setSize(600, 500);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLayout(new BorderLayout());
    buildTopPanel();
    buildReceiptPanel();
    buildButtonPanel();
    }
    private void buildTopPanel()
    {
    JPanel topPanel = new JPanel();
    topPanel.setLayout(new GridLayout(1, 3));
    topPanel.add(buildCrustPanel());
    topPanel.add(buildSizePanel());
    topPanel.add(buildToppingsPanel());
    add(topPanel, BorderLayout.CENTER);
    }
    private JPanel buildCrustPanel()
    {
    JPanel panel = new JPanel();
    panel.setBorder(new TitledBorder("Crust Type"));
    panel.setLayout(new GridLayout(3,1));
    thinCrust = new JRadioButton("Thin");
    regularCrust = new JRadioButton("Regular");
    deepDishCrust = new JRadioButton("Deep Dish");
    ButtonGroup group = new ButtonGroup();
    group.add(thinCrust);
    group.add(regularCrust);
    group.add(deepDishCrust);
    panel.add(thinCrust);
    panel.add(regularCrust);
    panel.add(deepDishCrust);
    return panel;
    }
    private JPanel buildSizePanel()
    {
    JPanel panel = new JPanel();
    panel.setBorder(new TitledBorder("Size"));
    String[] sizes = {"Small ($8)", "Medium ($12)", "Large ($16)", "Super ($20)"};
    sizeCombo = new JComboBox<>(sizes);
    panel.add(sizeCombo);
    return panel;
    }
    private JPanel buildToppingsPanel()
    {
    JPanel panel = new JPanel();
    panel.setBorder(new TitledBorder("Toppings ($1 each)"));
    panel.setLayout(new GridLayout(6,1));
    pepperoni = new JCheckBox("Pepperoni");
    sausage = new JCheckBox("Sausage");
    mushrooms = new JCheckBox("Mushrooms");
    onions = new JCheckBox("Onions");
    monsterClaws = new JCheckBox("Monster Claws");
    alienCheese = new JCheckBox("Alien Cheese");
    panel.add(pepperoni);
    panel.add(sausage);
    panel.add(mushrooms);
    panel.add(onions);
    panel.add(monsterClaws);
    panel.add(alienCheese);
    return panel;
    }
    private void buildReceiptPanel()
    {
    JPanel panel = new JPanel();
    panel.setBorder(new TitledBorder("Receipt"));
    panel.setLayout(new BorderLayout());
    receiptArea = new JTextArea(10, 40);
    receiptArea.setEditable(false);
    JScrollPane scrollPane = new JScrollPane(receiptArea);
    panel.add(scrollPane, BorderLayout.CENTER);
    add(panel, BorderLayout.NORTH);
    }
    private void buildButtonPanel()
    {
    JPanel panel = new JPanel();
    orderButton = new JButton("Order");
    clearButton = new JButton("Clear");
    quitButton = new JButton("Quit");
    panel.add(orderButton);
    panel.add(clearButton);
    panel.add(quitButton);
    add(panel, BorderLayout.SOUTH);
    orderButton.addActionListener(new OrderListener());
    clearButton.addActionListener(new ClearListener());
    quitButton.addActionListener(new QuitListener());
    }

    private class OrderListener implements ActionListener
    {
    public void actionPerformed(ActionEvent e)
    {
        String crust = "";

        if(thinCrust.isSelected()) crust = "Thin";
        else if(regularCrust.isSelected()) crust = "Regular";
        else if(deepDishCrust.isSelected()) crust = "Deep Dish";

        if(crust.equals(""))
        {
        JOptionPane.showMessageDialog(null, "Please select crust.");
        return;
        }
        int sizeIndex = sizeCombo.getSelectedIndex();
        double basePrice = 0;
        switch(sizeIndex)
        {
        case 0: basePrice = 8; break;
        case 1: basePrice = 12; break;
        case 2: basePrice = 16; break;
        case 3: basePrice = 20; break;
        }
        String size = (String) sizeCombo.getSelectedItem();
        String toppings = "";
        int toppingCount = 0;
        if(pepperoni.isSelected()){ toppings += "Pepperoni\n"; toppingCount++; }
        if(sausage.isSelected()){ toppings += "Sausage\n"; toppingCount++; }
        if(mushrooms.isSelected()){ toppings += "Mushrooms\n"; toppingCount++; }
        if(onions.isSelected()){ toppings += "Onions\n"; toppingCount++; }
        if(monsterClaws.isSelected()){ toppings += "Monster Claws\n"; toppingCount++; }
        if(alienCheese.isSelected()){ toppings += "Alien Cheese\n"; toppingCount++; }
        if(toppingCount == 0)
        {
        JOptionPane.showMessageDialog(null, "Please select at least one topping.");
        return;
        }
        double toppingCost = toppingCount * 1;
        double subtotal = basePrice + toppingCost;
        double tax = subtotal * .07;
        double total = subtotal + tax;
        receiptArea.setText(
        "=====================================\n" +
        crust + " Crust & " + size + "     $" + basePrice + "\n\n" +
        toppings +
         "\nSub-total: $" + String.format("%.2f", subtotal) +
         "\nTax: $" + String.format("%.2f", tax) +
         "\n-------------------------------------\n" +
         "Total: $" + String.format("%.2f", total) +
         "\n====================================="
        );
        }
    }

    private class ClearListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
        thinCrust.setSelected(false);
        regularCrust.setSelected(false);
        deepDishCrust.setSelected(false);
        sizeCombo.setSelectedIndex(0);
        pepperoni.setSelected(false);
        sausage.setSelected(false);
        mushrooms.setSelected(false);
        onions.setSelected(false);
        monsterClaws.setSelected(false);
        alienCheese.setSelected(false);
        receiptArea.setText("");
        }
    }
    private class QuitListener implements ActionListener
    {
    public void actionPerformed(ActionEvent e)
    {
        int choice = JOptionPane.showConfirmDialog(
                    null,
                    "Are you sure you want to quit?",
                    "Quit",
                    JOptionPane.YES_NO_OPTION
            );

            if(choice == JOptionPane.YES_OPTION)
            {
                System.exit(0);
            }
        }
    }
}