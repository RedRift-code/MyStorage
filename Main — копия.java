public class Main
{

    public static void main(String[] args)
    {
        NodeList list = new NodeList();

        list.addFirst(42);

        list.addFirst(52);

        list.addLast(67);

        System.out.println(list.length());

        System.out.println(list.getFirst());
        System.out.println(list.getLast());
        System.out.println(list.get(1));

    }

}