/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ds.project;

import java.util.*;

public class ExpressionCore {

    // ============================================================
    // INFIX TO POSTFIX
    // ============================================================

    public static String infixToPostfix(String expression) {

        StringBuilder result = new StringBuilder();

        Stack<Character> stack = new Stack<>();

        expression = expression.replaceAll("\\s+", "");

        for (int i = 0; i < expression.length(); i++) {

            char ch = expression.charAt(i);

            if (Character.isLetterOrDigit(ch)) {

                result.append(ch).append(" ");
            }

            else if (ch == '(') {

                stack.push(ch);
            }

            else if (ch == ')') {

                while (!stack.isEmpty() && stack.peek() != '(') {

                    result.append(stack.pop()).append(" ");
                }

                stack.pop();
            }

            else {

                while (!stack.isEmpty()
                        && precedence(ch) <= precedence(stack.peek())) {

                    result.append(stack.pop()).append(" ");
                }

                stack.push(ch);
            }
        }

        while (!stack.isEmpty()) {

            result.append(stack.pop()).append(" ");
        }

        return result.toString().trim();
    }

    // ============================================================
    // POSTFIX EVALUATION
    // ============================================================

    public static double evaluatePostfixValue(String postfix) {

        Stack<Double> stack = new Stack<>();

        String[] tokens = postfix.split("\\s+");

        for (String token : tokens) {

            if (token.matches("-?\\d+(\\.\\d+)?")) {

                stack.push(Double.parseDouble(token));
            }

            else {

                double b = stack.pop();
                double a = stack.pop();

                switch (token) {

                    case "+" -> stack.push(a + b);

                    case "-" -> stack.push(a - b);

                    case "*" -> stack.push(a * b);

                    case "/" -> stack.push(a / b);

                    case "^" -> stack.push(Math.pow(a, b));
                }
            }
        }

        return stack.pop();
    }

    // ============================================================
    // POSTFIX TO INFIX
    // ============================================================

    public static String postfixToInfix(String postfix) {

        Stack<String> stack = new Stack<>();

        String[] tokens = postfix.split("\\s+");

        for (String token : tokens) {

            if (token.matches("[a-zA-Z0-9]+")) {

                stack.push(token);
            }

            else {

                String b = stack.pop();
                String a = stack.pop();

                stack.push("(" + a + " " + token + " " + b + ")");
            }
        }

        return stack.pop();
    }

    // ============================================================
    // PRECEDENCE
    // ============================================================

    private static int precedence(char op) {

        return switch (op) {

            case '+', '-' -> 1;

            case '*', '/' -> 2;

            case '^' -> 3;

            default -> -1;
        };
    }

    // ============================================================
    // FORMAT NUMBER
    // ============================================================

    public static String formatNumber(double value) {

        if (value == (long) value) {

            return String.valueOf((long) value);
        }

        return String.valueOf(value);
    }

    // ============================================================
    // EXPRESSION TREE
    // ============================================================

    public static class ExpressionNode {

        String value;
        ExpressionNode left;
        ExpressionNode right;

        ExpressionNode(String value) {

            this.value = value;
        }
    }

    public static ExpressionNode buildTreeFromPostfix(String postfix) {

        Stack<ExpressionNode> stack = new Stack<>();

        String[] tokens = postfix.split("\\s+");

        for (String token : tokens) {

            if (token.matches("[a-zA-Z0-9]+")) {

                stack.push(new ExpressionNode(token));
            }

            else {

                ExpressionNode node =
                        new ExpressionNode(token);

                node.right = stack.pop();
                node.left = stack.pop();

                stack.push(node);
            }
        }

        return stack.pop();
    }

    // ============================================================
    // TREE DISPLAY
    // ============================================================

    public static String treeToString(ExpressionNode root) {

        StringBuilder sb = new StringBuilder();

        buildTreeString(root, "", true, sb);

        return sb.toString();
    }

    private static void buildTreeString(
            ExpressionNode node,
            String prefix,
            boolean isTail,
            StringBuilder sb) {

        if (node == null) return;

        sb.append(prefix)
          .append(isTail ? "└── " : "├── ")
          .append(node.value)
          .append("\n");

        if (node.left != null || node.right != null) {

            if (node.left != null) {

                buildTreeString(
                        node.left,
                        prefix + (isTail ? "    " : "│   "),
                        false,
                        sb
                );
            }

            if (node.right != null) {

                buildTreeString(
                        node.right,
                        prefix + (isTail ? "    " : "│   "),
                        true,
                        sb
                );
            }
        }
    }

    // ============================================================
    // GRAPH
    // ============================================================

    public static class ExpressionGraph {

        private final Map<String, List<String>> adj =
                new HashMap<>();

        public static ExpressionGraph fromTree(ExpressionNode root) {

            ExpressionGraph graph =
                    new ExpressionGraph();

            graph.build(root);

            return graph;
        }

        private void build(ExpressionNode node) {

            if (node == null) return;

            adj.putIfAbsent(node.value,
                    new ArrayList<>());

            if (node.left != null) {

                adj.get(node.value)
                        .add(node.left.value);

                build(node.left);
            }

            if (node.right != null) {

                adj.get(node.value)
                        .add(node.right.value);

                build(node.right);
            }
        }

        public String edgesToString() {

            StringBuilder sb = new StringBuilder();

            for (String key : adj.keySet()) {

                sb.append(key)
                  .append(" -> ")
                  .append(adj.get(key))
                  .append("\n");
            }

            return sb.toString();
        }

        public String bfsTraversal() {

            if (adj.isEmpty()) return "";

            String start =
                    adj.keySet().iterator().next();

            Queue<String> queue =
                    new LinkedList<>();

            Set<String> visited =
                    new HashSet<>();

            StringBuilder sb =
                    new StringBuilder();

            queue.add(start);
            visited.add(start);

            while (!queue.isEmpty()) {

                String current = queue.poll();

                sb.append(current).append(" ");

                for (String neighbor :
                        adj.getOrDefault(current,
                                new ArrayList<>())) {

                    if (!visited.contains(neighbor)) {

                        visited.add(neighbor);
                        queue.add(neighbor);
                    }
                }
            }

            return sb.toString();
        }

        public String dfsTraversal() {

            if (adj.isEmpty()) return "";

            String start =
                    adj.keySet().iterator().next();

            Stack<String> stack =
                    new Stack<>();

            Set<String> visited =
                    new HashSet<>();

            StringBuilder sb =
                    new StringBuilder();

            stack.push(start);

            while (!stack.isEmpty()) {

                String current = stack.pop();

                if (!visited.contains(current)) {

                    visited.add(current);

                    sb.append(current).append(" ");

                    List<String> neighbors =
                            adj.getOrDefault(current,
                                    new ArrayList<>());

                    for (int i = neighbors.size() - 1;
                         i >= 0;
                         i--) {

                        stack.push(neighbors.get(i));
                    }
                }
            }

            return sb.toString();
        }
    }
}
