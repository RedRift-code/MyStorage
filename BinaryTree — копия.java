public class BinaryTree
{
    private static class Node
    {
        int value;
        Node left;
        Node right;

        public Node(int value)
        {
            this.value = value;
            this.left = null;
            this.right = null;
        }
    }

    private Node root;

    private boolean isEmpty()
    {
        return root == null;
    }

    private void init(Node node)
    {
        root = node;
    }

    private Node[] searchNodeAndParent(int value)
    {
        Node parent = root;
        Node node = root;

        while (parent != null)
        {
            if (node.value == value)
            {
                Node[] result = {node, parent};
                return result;
            }
            else if (value < parent.value)
            {
                node = node.left;
            }
            else
            {
                node = node.right;
            }
        }

        return new Node[2];
    }

    public void add(int value)
    {
        Node new_node = new Node(value);

        if (isEmpty())
        {
            init(new_node);
            return;
        }


    }
}
