package CanteenOrdering;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class CanteenFrame extends JFrame {

    ArrayList<Food> foods = new ArrayList<>();
    ArrayList<String> cart = new ArrayList<>();

    JTextArea cartArea;
    JLabel totalLabel;

    int total = 0;

    CanteenFrame() {

        setTitle("Canteen Food Ordering System");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        getContentPane().setBackground(Theme.BACKGROUND);

        // Food items

        foods.add(new Food("Burger", 150));
        foods.add(new Food("Pizza", 250));
        foods.add(new Food("Sandwich", 100));
        foods.add(new Food("Chicken Fry", 120));
        foods.add(new Food("Coffee", 60));
        foods.add(new Food("Cold Drinks", 40));

        // Sidebar

        JPanel sidebar = new JPanel();
        sidebar.setBackground(Theme.NAVY);
        sidebar.setPreferredSize(new Dimension(190, 650));
        sidebar.setLayout(new GridLayout(6, 1, 5, 5));

        JLabel logo = new JLabel(" MU CANTEEN", JLabel.CENTER);
        logo.setForeground(Theme.WHITE);
        logo.setFont(Theme.title);

        sidebar.add(logo);

        JLabel menuText = new JLabel("  FOOD MENU");
        menuText.setForeground(Theme.WHITE);
        menuText.setFont(Theme.heading);

        sidebar.add(menuText);

        add(sidebar, BorderLayout.WEST);

        // Main panel

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(Theme.BACKGROUND);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel heading = new JLabel("Welcome to Our Canteen");
        heading.setFont(Theme.title);
        heading.setForeground(Theme.NAVY);

        mainPanel.add(heading, BorderLayout.NORTH);

        // Food menu panel

        JPanel foodPanel = new JPanel(new GridLayout(3, 2, 15, 15));
        foodPanel.setBackground(Theme.BACKGROUND);

        for (Food food : foods) {

            JPanel card = new JPanel(new GridLayout(3, 1, 5, 5));

            card.setBackground(Theme.WHITE);
            card.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

            JLabel name = new JLabel(food.getName());
            name.setFont(Theme.heading);
            name.setForeground(Theme.NAVY);

            JLabel price = new JLabel("Price: ৳" + food.getPrice());
            price.setFont(Theme.normal);
            price.setForeground(Theme.RED);

            JButton addButton = Theme.createButton("Add to Cart");

            addButton.addActionListener(e -> addToCart(food));

            card.add(name);
            card.add(price);
            card.add(addButton);

            foodPanel.add(card);
        }

        mainPanel.add(foodPanel, BorderLayout.CENTER);

        // Cart panel

        JPanel cartPanel = new JPanel(new BorderLayout(10, 10));
        cartPanel.setPreferredSize(new Dimension(250, 0));
        cartPanel.setBackground(Theme.WHITE);
        cartPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel cartHeading = new JLabel("Your Cart");
        cartHeading.setFont(Theme.heading);
        cartHeading.setForeground(Theme.NAVY);

        cartPanel.add(cartHeading, BorderLayout.NORTH);

        cartArea = new JTextArea();
        cartArea.setFont(Theme.normal);
        cartArea.setEditable(false);

        cartPanel.add(new JScrollPane(cartArea), BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new GridLayout(2, 1, 5, 10));
        bottomPanel.setBackground(Theme.WHITE);

        totalLabel = new JLabel("Total: ৳0");
        totalLabel.setFont(Theme.heading);
        totalLabel.setForeground(Theme.RED);

        JButton orderButton = Theme.createButton("Place Order");

        orderButton.addActionListener(e -> placeOrder());

        bottomPanel.add(totalLabel);
        bottomPanel.add(orderButton);

        cartPanel.add(bottomPanel, BorderLayout.SOUTH);

        mainPanel.add(cartPanel, BorderLayout.EAST);

        add(mainPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    // Add food to cart

    void addToCart(Food food) {

        cart.add(food.getName());

        total += food.getPrice();

        cartArea.append(food.getName() + " - ৳" + food.getPrice() + "\n");

        totalLabel.setText("Total: ৳" + total);
    }

    // Place order

    void placeOrder() {

        if (cart.isEmpty()) {

            JOptionPane.showMessageDialog(this, "Your cart is empty!");

            return;
        }

        JOptionPane.showMessageDialog(
                this,
                "Order Placed Successfully!\n\nTotal Bill: ৳" + total,
                "Order Confirmation",
                JOptionPane.INFORMATION_MESSAGE
        );

        cart.clear();
        cartArea.setText("");

        total = 0;

        totalLabel.setText("Total: ৳0");
    }
}
