import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * SortedListGUI - Swing interface for adding strings to a SortedList
 * and searching for them using binary search.
 *
 * Author: Lukas Estifanos
 * Course: IT 2045C - Computer Programming II
 * Lab 10 - Sorted Array List (Binary Search)
 */
public class SortedListGUI extends JFrame {

    private final SortedList sortedList = new SortedList();

    private final JTextField inputField  = new JTextField(20);
    private final JTextField searchField = new JTextField(20);
    private final JTextArea  displayArea = new JTextArea(18, 40);

    public SortedListGUI() {
        setTitle("Sorted List - Binary Search Lab 10");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // ---------- Top panel: add new strings ----------
        JPanel addPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        addPanel.setBorder(BorderFactory.createTitledBorder("Add to List"));
        addPanel.add(new JLabel("String:"));
        addPanel.add(inputField);

        JButton addButton = new JButton("Add");
        addPanel.add(addButton);

        // ---------- Middle panel: search ----------
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBorder(BorderFactory.createTitledBorder("Search"));
        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);

        JButton searchButton = new JButton("Search");
        searchPanel.add(searchButton);

        JButton clearButton = new JButton("Clear Log");
        searchPanel.add(clearButton);

        // ---------- Top container stacks add + search ----------
        JPanel topContainer = new JPanel();
        topContainer.setLayout(new BoxLayout(topContainer, BoxLayout.Y_AXIS));
        topContainer.add(addPanel);
        topContainer.add(searchPanel);

        // ---------- Center: text area for log + current list ----------
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Operations Log"));

        add(topContainer, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // ---------- Action listeners ----------
        ActionListener addAction = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleAdd();
            }
        };
        addButton.addActionListener(addAction);
        inputField.addActionListener(addAction);   // press Enter to add

        ActionListener searchAction = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleSearch();
            }
        };
        searchButton.addActionListener(searchAction);
        searchField.addActionListener(searchAction); // press Enter to search

        clearButton.addActionListener(e -> displayArea.setText(""));

        pack();
        setLocationRelativeTo(null);
    }

    private void handleAdd() {
        String value = inputField.getText().trim();
        if (value.isEmpty()) return;

        sortedList.add(value);
        displayArea.append("ADDED: \"" + value + "\"\n");
        displayArea.append("  List is now: " + sortedList.toString() + "\n\n");

        inputField.setText("");
        inputField.requestFocus();
    }

    private void handleSearch() {
        String value = searchField.getText().trim();
        if (value.isEmpty()) return;

        displayArea.append("SEARCH: \"" + value + "\"\n");

        int index = sortedList.search(value);
        if (index >= 0) {
            displayArea.append("  FOUND at index " + index
                    + " -> element = \"" + sortedList.get(index) + "\"\n");
        } else {
            int where = sortedList.findInsertionPoint(value);
            displayArea.append("  NOT FOUND. Would be inserted at index " + where + "\n");
        }
        displayArea.append("  Current list: " + sortedList.toString() + "\n\n");

        searchField.setText("");
        searchField.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SortedListGUI().setVisible(true));
    }
}