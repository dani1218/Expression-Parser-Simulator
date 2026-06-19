package ds.project;

/*
 * ============================================================
 * PROJECT : Expression Parser Simulator
 * FILE    : Main.java
 * PURPOSE :
 * Professional GUI for DS Project
 * Features:
 *  ✔ Infix → Postfix
 *  ✔ Postfix → Infix
 *  ✔ Expression Evaluation
 *  ✔ Expression Tree
 *  ✔ Graph Traversal
 *  ✔ History
 * ============================================================
 */

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class Main extends JFrame {

    // ============================================================
    // PROFESSIONAL COLOR THEME
    // ============================================================

    private final Color BACKGROUND      = new Color(15, 23, 42);
    private final Color PANEL           = new Color(30, 41, 59);
    private final Color CARD            = new Color(51, 65, 85);

    private final Color PRIMARY         = new Color(59, 130, 246);
    private final Color SUCCESS         = new Color(16, 185, 129);
    private final Color DANGER          = new Color(239, 68, 68);
    private final Color WARNING         = new Color(245, 158, 11);

    private final Color TEXT_PRIMARY    = Color.WHITE;
    private final Color TEXT_SECONDARY  = new Color(203, 213, 225);

    // ============================================================
    // UI COMPONENTS
    // ============================================================

    private JTextField inputField;
    private JComboBox<String> operationBox;
    private JTextArea outputArea;

    // ============================================================
    // HISTORY
    // ============================================================

    private final DataStructures.HistoryLinkedList history =
            new DataStructures.HistoryLinkedList();

    // ============================================================
    // MENU ITEMS
    // ============================================================

    private static final String[] MENU_ITEMS = {

            "1. Infix → Postfix",

            "2. Infix → Postfix + Evaluate",

            "3. Postfix → Infix",

            "4. Evaluate Postfix",

            "5. Build Expression Tree",

            "6. Graph Traversal (BFS / DFS)",

            "7. Show History"
    };

    // ============================================================
    // CONSTRUCTOR
    // ============================================================

    public Main() {

        setTitle("Expression Parser Simulator");

        setSize(1150, 760);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        getContentPane().setBackground(BACKGROUND);

        // ========================================================
        // SYSTEM LOOK
        // ========================================================

        try {

            UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName()
            );

        } catch (Exception ignored) {}

        // ========================================================
        // HEADER PANEL
        // ========================================================

        JPanel headerPanel = new JPanel();

        headerPanel.setBackground(BACKGROUND);

        headerPanel.setPreferredSize(new Dimension(100, 90));

        headerPanel.setLayout(new BorderLayout());

        JLabel title = new JLabel(
                "Expression Parser Simulator"
        );

        title.setForeground(TEXT_PRIMARY);

        title.setFont(new Font(
                "Segoe UI",
                Font.BOLD,
                30
        ));

        title.setBorder(BorderFactory.createEmptyBorder(
                18,
                30,
                0,
                10
        ));

        JLabel subtitle = new JLabel(
                "Data Structures Project  |  Stack • Queue • Tree • Graph"
        );

        subtitle.setForeground(TEXT_SECONDARY);

        subtitle.setFont(new Font(
                "Segoe UI",
                Font.PLAIN,
                14
        ));

        subtitle.setBorder(BorderFactory.createEmptyBorder(
                0,
                32,
                14,
                10
        ));

        headerPanel.add(title, BorderLayout.CENTER);

        headerPanel.add(subtitle, BorderLayout.SOUTH);

        // ========================================================
        // INPUT PANEL
        // ========================================================

        JPanel inputPanel =
                new JPanel(new GridLayout(2, 2, 15, 15));

        inputPanel.setBackground(PANEL);

        inputPanel.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createEmptyBorder(
                                20,
                                20,
                                15,
                                20
                        ),

                        BorderFactory.createTitledBorder(

                                BorderFactory.createLineBorder(
                                        CARD,
                                        2
                                ),

                                " Expression Input ",

                                TitledBorder.LEFT,

                                TitledBorder.TOP,

                                new Font(
                                        "Segoe UI",
                                        Font.BOLD,
                                        14
                                ),

                                TEXT_PRIMARY
                        )
                )
        );

        JLabel operationLabel =
                new JLabel("Select Operation:");

        operationLabel.setForeground(TEXT_PRIMARY);

        operationLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        14
                )
        );

        operationBox = new JComboBox<>(MENU_ITEMS);

        operationBox.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        operationBox.setBackground(CARD);

        operationBox.setForeground(Color.BLACK);

        JLabel expressionLabel =
                new JLabel("Enter Expression:");

        expressionLabel.setForeground(TEXT_PRIMARY);

        expressionLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        14
                )
        );

        inputField = new JTextField();

        inputField.setFont(
                new Font(
                        "Consolas",
                        Font.PLAIN,
                        15
                )
        );

        inputField.setBackground(
                new Color(241, 245, 249)
        );

        inputField.setForeground(Color.BLACK);

        inputField.setCaretColor(Color.BLACK);

        inputField.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                PRIMARY,
                                2
                        ),

                        BorderFactory.createEmptyBorder(
                                8,
                                10,
                                8,
                                10
                        )
                )
        );

        inputField.addActionListener(e -> processInput());

        inputPanel.add(operationLabel);

        inputPanel.add(operationBox);

        inputPanel.add(expressionLabel);

        inputPanel.add(inputField);

        // ========================================================
        // OUTPUT AREA
        // ========================================================

        outputArea = new JTextArea();

        outputArea.setEditable(false);

        outputArea.setFont(
                new Font(
                        "Consolas",
                        Font.PLAIN,
                        15
                )
        );

        outputArea.setBackground(
                new Color(2, 6, 23)
        );

        outputArea.setForeground(
                new Color(226, 232, 240)
        );

        outputArea.setCaretColor(Color.WHITE);

        outputArea.setMargin(
                new Insets(18, 18, 18, 18)
        );

        JScrollPane scrollPane =
                new JScrollPane(outputArea);

        scrollPane.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createEmptyBorder(
                                15,
                                20,
                                15,
                                20
                        ),

                        BorderFactory.createTitledBorder(

                                BorderFactory.createLineBorder(
                                        CARD,
                                        2
                                ),

                                " Output Console ",

                                TitledBorder.LEFT,

                                TitledBorder.TOP,

                                new Font(
                                        "Segoe UI",
                                        Font.BOLD,
                                        14
                                ),

                                TEXT_PRIMARY
                        )
                )
        );

        // ========================================================
        // BUTTON PANEL
        // ========================================================

        JPanel buttonPanel = new JPanel(
                new FlowLayout(
                        FlowLayout.CENTER,
                        18,
                        15
                )
        );

        buttonPanel.setBackground(BACKGROUND);

        JButton processBtn =
                createButton("PROCESS", PRIMARY);

        JButton clearInputBtn =
                createButton("CLEAR INPUT", WARNING);

        JButton clearOutputBtn =
                createButton("CLEAR OUTPUT", DANGER);

        JButton helpBtn =
                createButton("HELP", SUCCESS);

        JButton exitBtn =
                createButton("EXIT", CARD);

        buttonPanel.add(processBtn);

        buttonPanel.add(clearInputBtn);

        buttonPanel.add(clearOutputBtn);

        buttonPanel.add(helpBtn);

        buttonPanel.add(exitBtn);

        // ========================================================
        // CENTER PANEL
        // ========================================================

        JPanel centerPanel = new JPanel(
                new BorderLayout()
        );

        centerPanel.setBackground(BACKGROUND);

        centerPanel.add(inputPanel, BorderLayout.NORTH);

        centerPanel.add(scrollPane, BorderLayout.CENTER);

        // ========================================================
        // ADD COMPONENTS
        // ========================================================

        add(headerPanel, BorderLayout.NORTH);

        add(centerPanel, BorderLayout.CENTER);

        add(buttonPanel, BorderLayout.SOUTH);

        // ========================================================
        // BUTTON ACTIONS
        // ========================================================

        processBtn.addActionListener(e -> processInput());

        clearInputBtn.addActionListener(e -> {

            inputField.setText("");

            inputField.requestFocus();
        });

        clearOutputBtn.addActionListener(e -> showMenu());

        helpBtn.addActionListener(e -> showHelp());

        exitBtn.addActionListener(e -> System.exit(0));

        // ========================================================
        // SHOW MENU
        // ========================================================

        showMenu();
    }

    // ============================================================
    // BUTTON CREATOR
    // ============================================================

    private JButton createButton(
            String text,
            Color color
    ) {

        JButton button = new JButton(text);

        button.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        13
                )
        );

        button.setForeground(Color.WHITE);

        button.setBackground(color);

        button.setFocusPainted(false);

        button.setBorderPainted(false);

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        button.setPreferredSize(
                new Dimension(170, 45)
        );

        return button;
    }

    // ============================================================
    // HOME SCREEN
    // ============================================================

    private void showMenu() {

        outputArea.setText("""
============================================================

            EXPRESSION PARSER SIMULATOR

============================================================

AVAILABLE OPERATIONS

1. Infix → Postfix

2. Infix → Postfix + Evaluate

3. Postfix → Infix

4. Evaluate Postfix

5. Build Expression Tree

6. Graph Traversal (BFS / DFS)

7. Show History

------------------------------------------------------------

SUPPORTED OPERATORS

+    -    *    /    ^

------------------------------------------------------------

EXAMPLES

INFIX:
A + B * C

POSTFIX:
A B C * +

============================================================
""");
    }

    // ============================================================
    // HELP DIALOG
    // ============================================================

    private void showHelp() {

        JOptionPane.showMessageDialog(
                this,

                """
EXAMPLES

INFIX TO POSTFIX
------------------------
A + B * C

INFIX EVALUATION
------------------------
10 + 2 * 3

POSTFIX TO INFIX
------------------------
A B C * +

POSTFIX EVALUATION
------------------------
10 2 3 * +

UNARY NEGATIVE
------------------------
-5 + 3
5 * -2
""",

                "Help",

                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // ============================================================
    // PROCESS INPUT
    // ============================================================

    private void processInput() {

        int selected =
                operationBox.getSelectedIndex();

        String input =
                inputField.getText().trim();

        if (selected != 6 && input.isEmpty()) {

            JOptionPane.showMessageDialog(

                    this,

                    "Please enter an expression.",

                    "Input Required",

                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        try {

            String result = switch (selected) {

                case 0 -> handleInfixToPostfix(input);

                case 1 -> handleInfixEvaluate(input);

                case 2 -> handlePostfixToInfix(input);

                case 3 -> handlePostfixEvaluate(input);

                case 4 -> handleBuildTree(input);

                case 5 -> handleGraphTraversal(input);

                case 6 -> handleHistory();

                default -> "Invalid Selection";
            };

            outputArea.setText(result);

        } catch (Exception ex) {

            outputArea.setText("""
============================================================
ERROR
============================================================

%s

Please check your expression.
""".formatted(ex.getMessage()));
        }
    }

    // ============================================================
    // HANDLERS
    // ============================================================

    private String handleInfixToPostfix(String input) {

        String postfix =
                ExpressionCore.infixToPostfix(input);

        history.add("Infix → Postfix : " + input);

        return """
============================================================
INFIX → POSTFIX
============================================================

INPUT:
%s

POSTFIX:
%s
""".formatted(input, postfix);
    }

    private String handleInfixEvaluate(String input) {

        String postfix =
                ExpressionCore.infixToPostfix(input);

        double value =
                ExpressionCore.evaluatePostfixValue(postfix);

        history.add("Evaluate Infix : " + input);

        return """
============================================================
INFIX EVALUATION
============================================================

INPUT:
%s

POSTFIX:
%s

RESULT:
%s
""".formatted(
                input,
                postfix,
                ExpressionCore.formatNumber(value)
        );
    }

    private String handlePostfixToInfix(String input) {

        String infix =
                ExpressionCore.postfixToInfix(input);

        history.add("Postfix → Infix : " + input);

        return """
============================================================
POSTFIX → INFIX
============================================================

INPUT:
%s

INFIX:
%s
""".formatted(input, infix);
    }

    private String handlePostfixEvaluate(String input) {

        double value =
                ExpressionCore.evaluatePostfixValue(input);

        history.add("Evaluate Postfix : " + input);

        return """
============================================================
POSTFIX EVALUATION
============================================================

INPUT:
%s

RESULT:
%s
""".formatted(
                input,
                ExpressionCore.formatNumber(value)
        );
    }

    private String handleBuildTree(String input) {

        String postfix =
                ExpressionCore.infixToPostfix(input);

        ExpressionCore.ExpressionNode root =
                ExpressionCore.buildTreeFromPostfix(postfix);

        history.add("Expression Tree : " + input);

        return """
============================================================
EXPRESSION TREE
============================================================

INPUT:
%s

POSTFIX:
%s

TREE:
%s
""".formatted(
                input,
                postfix,
                ExpressionCore.treeToString(root)
        );
    }

    private String handleGraphTraversal(String input) {

        String postfix =
                ExpressionCore.infixToPostfix(input);

        ExpressionCore.ExpressionNode root =
                ExpressionCore.buildTreeFromPostfix(postfix);

        ExpressionCore.ExpressionGraph graph =
                ExpressionCore.ExpressionGraph.fromTree(root);

        history.add("Graph Traversal : " + input);

        return """
============================================================
GRAPH TRAVERSAL
============================================================

INPUT:
%s

POSTFIX:
%s

GRAPH EDGES:
%s

BFS:
%s

DFS:
%s
""".formatted(
                input,
                postfix,
                graph.edgesToString(),
                graph.bfsTraversal(),
                graph.dfsTraversal()
        );
    }

    private String handleHistory() {

        return """
============================================================
HISTORY
============================================================

%s
""".formatted(history.toDisplayString());
    }

    // ============================================================
    // MAIN METHOD
    // ============================================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            Main gui = new Main();

            gui.setVisible(true);
        });
    }
}