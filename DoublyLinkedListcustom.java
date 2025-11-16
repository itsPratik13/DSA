import java.util.*;

public class DoublyLinkedListcustom {
    class Node {
        int val;
        Node next, prev;

        public Node(int val) {
            this.val = val;
        }

        public Node(int val, Node next, Node prev) {
            this.val = val;
            this.next = next;
            this.prev = prev;
        }
    }

    public Node finddl(int value) {
        Node node = head;
        while (node != null) {
            if (node.val == value) {
                return node;
            }
            node = node.next;
        }
        return null;
    }

    private Node head;

    public void insertfirstdl(int val) {
        Node node = new Node(val);
        node.next = head;
        node.prev = null;
        if (head != null) {
            head.prev = node;
        }
        head = node;

    }

    public void displaydl() {
        Node node = head;
        Node last = null;
        while (node != null) {
            System.out.print(node.val + "->");
            last = node;
            node = node.next;
            // System.out.println();

        }
        System.out.println("END");
        System.out.println();

        System.out.println("printed in reverse");

        while (last != null) {
            System.out.print(last.val + "->");
            last = last.prev;
        }
        System.out.println("END");
    }

    public void insertlastdl(int val) {
        Node node = new Node(val);
        node.next = null;
        Node last = head;
        if (head == null) {
            node.prev = null;
            head = node;
            return;
        }
        while (last.next != null) {
            last = last.next;
        }
        last.next = node;
        node.prev = last;
    }

    public void insertdl(int after, int val) {
        Node p = finddl(after);
        if (p == null) {
            System.out.println("doesn't exist");
            return;
        }
        Node node = new Node(val);
        node.next = p.next;
        p.next = node;
        node.prev = p;
        if (node.next != null) {
            node.next.prev = node;
        }

    }

    public void deletekeydl(int target) {
        // Handle edge case: empty list
        if (head == null) {
            return; // If the list is empty, just return
        }

        // Remove any nodes at the head with the target value
        while (head != null && head.val == target) {
            head = head.next;
            if (head != null) {
                head.prev = null; // Reconnect the new head's previous pointer
            }
        }

        // Traverse the list and delete nodes with the target value
        Node current = head;
        while (current != null) {
            if (current.val == target) {
                // If the current node is not the last node
                if (current.next != null) {
                    current.next.prev = current.prev;
                }
                if (current.prev != null) {
                    current.prev.next = current.next;
                }
            }
            current = current.next;
        }
    }

    public List<List<Integer>> findPairsWithGivenSum(int target) {
        Node curr = head;
        while (curr != null && curr.next != null) {
            if (curr.val >= target) {
                break;
            }
            curr = curr.next;
        }

        Node last = curr;
        Node first = head;
        List<List<Integer>> arr = new ArrayList<>();

        while (last != null && first != null && first != last && first.val < last.val) {
            int sum = first.val + last.val;

            if (sum == target) {
                List<Integer> pair = new ArrayList<>();
                pair.add(first.val);
                pair.add(last.val);
                arr.add(pair);
                first = first.next;
                last = last.prev; // Corrected: move last backward
            } else if (sum > target) {
                last = last.prev;
            } else {
                first = first.next;
            }
        }

        return arr;
    }

    public void deleteduplicates() {
        Node temp = head;

        while (temp != null) {
            Node runner = temp.next;

            while (runner != null) {
                if (runner.val == temp.val) {
                    // Save the next node before unlinking runner
                    Node next = runner.next;

                    // Unlink runner from the list
                    if (runner.prev != null) {
                        runner.prev.next = runner.next;
                    }
                    if (runner.next != null) {
                        runner.next.prev = runner.prev;
                    }

                    // Move runner to the next node
                    runner = next;
                } else {
                    runner = runner.next;
                }
            }

            temp = temp.next;
        }
    }

}
