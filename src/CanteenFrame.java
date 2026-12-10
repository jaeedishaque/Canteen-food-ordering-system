import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class CanteenFrame extends JFrame {
  ArrayList<Food> foods = new ArrayList<>();
    ArrayList<Food> cart = new ArrayList<>();
    ArrayList<Integer> quantities = new ArrayList<>();

    DefaultListModel<String> cartModel = new DefaultListModel<>();
    JList<String> cartList = new JList<>(cartModel);

    JLabel totalLabel;
    int total = 0;

    CanteenFrame() {

        setTitle("Canteen Food Ordering System");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        foods.add(new Food("Burger", 150));
        foods.add(new Food("Pizza", 250));
        foods.add(new Food("Sandwich", 100));
        foods.add(new Food("Chicken Fry", 120));
        foods.add(new Food("Coffee", 60));
        foods.add(new Food("Cold Drinks", 40));

        // Sidebar

        JPanel sidebar = new JPanel(new GridLayout(6, 1));
        sidebar.setBackground(Theme.NAVY);
        sidebar.setPreferredSize(new Dimension(190, 650));

        JLabel logo = new JLabel("MU CANTEEN", JLabel.CENTER);
        logo.setForeground(Theme.WHITE);
        logo.setFont(Theme.title);
        sidebar.add(logo);

        JLabel menu = new JLabel("FOOD MENU");
        menu.setForeground(Theme.WHITE);
        menu.setFont(Theme.heading);
        sidebar.add(menu);

        add(sidebar, BorderLayout.WEST);

        // Main panel

        JPanel main = new JPanel(new BorderLayout(15, 15));
        main.setBackground(Theme.BACKGROUND);
        main.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel heading = new JLabel("Welcome to Our Canteen");
        heading.setFont(Theme.title);
        heading.setForeground(Theme.NAVY);
        main.add(heading, BorderLayout.NORTH);

        // Food menu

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
            price.setForeground(Theme.RED);

            JButton button = Theme.createButton("Add to Cart");
            button.addActionListener(e -> addToCart(food));

            card.add(name);
            card.add(price);
            card.add(button);
            foodPanel.add(card);
        }

        main.add(foodPanel, BorderLayout.CENTER);

        // Cart panel

        JPanel cartPanel = new JPanel(new BorderLayout(10, 10));
        cartPanel.setPreferredSize(new Dimension(250, 0));
        cartPanel.setBackground(Theme.WHITE);
        cartPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel cartHeading = new JLabel("Your Cart");
        cartHeading.setFont(Theme.heading);
        cartPanel.add(cartHeading, BorderLayout.NORTH);

        cartPanel.add(new JScrollPane(cartList), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new GridLayout(4, 1, 5, 10));
        bottom.setBackground(Theme.WHITE);

        totalLabel = new JLabel("Total: ৳0");
        totalLabel.setFont(Theme.heading);

        JButton minus = Theme.createButton("Minus Quantity");
        JButton remove = Theme.createButton("Remove Order");
        JButton order = Theme.createButton("Place Order");

        minus.addActionListener(e -> changeQuantity(-1));
        remove.addActionListener(e -> removeItem());
        order.addActionListener(e -> placeOrder());

        bottom.add(totalLabel);
        bottom.add(minus);
        bottom.add(remove);
        bottom.add(order);

        cartPanel.add(bottom, BorderLayout.SOUTH);
        main.add(cartPanel, BorderLayout.EAST);

        add(main, BorderLayout.CENTER);
        setVisible(true);
    }

    // Add food

    void addToCart(Food food) {

        int i = -1;

        for (int j = 0; j < cart.size(); j++) {
            if (cart.get(j).getName().equals(food.getName())) {
                i = j;
                break;
            }
        }

        if (i == -1) {
            cart.add(food);
            quantities.add(1);
        } else {
            quantities.set(i, quantities.get(i) + 1);
        }

        updateCart();
    }

    // Change quantity

    void changeQuantity(int amount) {

        int i = cartList.getSelectedIndex();

        if (i == -1) {
            JOptionPane.showMessageDialog(this, "Select an item first!");
            return;
        }

        quantities.set(i, quantities.get(i) + amount);

        if (quantities.get(i) <= 0) {
            cart.remove(i);
            quantities.remove(i);
        }

        updateCart();
    }

    // Remove item

    void removeItem() {

        int i = cartList.getSelectedIndex();

        if (i == -1) {
            JOptionPane.showMessageDialog(this, "Select an item first!");
            return;
        }

        cart.remove(i);
        quantities.remove(i);
        updateCart();
    }

    // Update cart

    void updateCart() {

        cartModel.clear();
        total = 0;

        for (int i = 0; i < cart.size(); i++) {

            Food f = cart.get(i);
            int q = quantities.get(i);
            int subtotal = f.getPrice() * q;

            total += subtotal;
            cartModel.addElement(f.getName() + " x " + q + " = ৳" + subtotal);
        }

        totalLabel.setText("Total: ৳" + total);
    }

    // Place order

    void placeOrder() {

        if (cart.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Your cart is empty!");
            return;
        }

        JOptionPane.showMessageDialog(this,
                "Order Placed Successfully!\n\nTotal Bill: ৳" + total);

        cart.clear();
        quantities.clear();
        updateCart();
    }

}
