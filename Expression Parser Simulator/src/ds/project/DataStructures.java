/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ds.project;

public class DataStructures {

    // ============================================================
    // LINKED LIST FOR HISTORY
    // ============================================================

    public static class HistoryLinkedList {

        private Node head;

        private static class Node {

            String data;
            Node next;

            Node(String data) {
                this.data = data;
            }
        }

        public void add(String data) {

            Node newNode = new Node(data);

            if (head == null) {
                head = newNode;
                return;
            }

            Node temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newNode;
        }

        public String toDisplayString() {

            if (head == null) {
                return "No history available.";
            }

            StringBuilder sb = new StringBuilder();

            Node temp = head;
            int count = 1;

            while (temp != null) {

                sb.append(count++)
                  .append(". ")
                  .append(temp.data)
                  .append("\n");

                temp = temp.next;
            }

            return sb.toString();
        }
    }
}