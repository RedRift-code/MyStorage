import java.util.NoSuchElementException;

class NodeList {
    private static class Node {
        int value;
        Node next;

        public Node(int value) {
            this.value = value;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;

    private int countOfNodes;

    private boolean isEmpty() {
        return head == null;
    }

    private void initList(Node node) {
        head = tail = node;
    }

    private boolean hasOnlyOneElement() {
        return head == tail;
    }

    public void addFirst(int value) {
        Node newNode = new Node(value);

        if (isEmpty()) {
            initList(newNode);
        } else {
            newNode.next = head;
            head = newNode;
        }

        countOfNodes++;
    }

    public void addLast(int value) {
        Node newNode = new Node(value);

        if (isEmpty()) {
            initList(newNode);
        } else {
            tail.next = newNode;
            tail = newNode;
        }

        countOfNodes++;
    }

    public int removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("Cannot remove element from empty list");
        }

        int value = head.value;

        if (hasOnlyOneElement()) {
            head = tail = null;
        } else {
            Node oldHead = head;
            head = head.next;
            oldHead.next = null;
        }

        countOfNodes--;
        return value;
    }

    public int removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("Cannot remove element from empty list");
        }

        int value = tail.value;

        if (hasOnlyOneElement()) {
            head = tail = null;
        } else {
            Node currentNode = head;

            while (currentNode.next != tail) {
                currentNode = currentNode.next;
            }

            currentNode.next = null;
            tail = currentNode;
        }

        countOfNodes--;
        return value;
    }

    public void remove(int value) {
        if (head.value == value) {
            removeFirst();
        } else if (tail.value == value) {
            removeLast();
        } else {
            Node pref = head;

            while (pref.next != null) {
                if (pref.next.value == value) {
                    Node removedNode = pref.next;
                    pref.next = pref.next.next;
                    removedNode.next = null;

                    countOfNodes--;

                    return;
                }
                pref = pref.next;
            }

            throw new NoSuchElementException("Current element not found in the list");
        }
    }

    public int length() {
        return countOfNodes;
    }

    public int getFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("Cannot get value from empty list");
        }

        return head.value;
    }

    public int getLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("Cannot get value from empty list");
        }

        return tail.value;
    }

    public int get(int index) {
        if (index == 0) {
            return getFirst();
        } else if (index == countOfNodes - 1) {
            return getLast();
        } else {
            if (isEmpty()) {
                throw new NoSuchElementException("Cannot get value from empty list");
            }

            Node node = head;

            for (int i = 0; i < index; i++) {
                node = node.next;
            }

            return node.value;
        }
    }
}
