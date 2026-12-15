package CircularLinkedList;

public class Main {
    public static void main(String[] args) {
        CircularLinkedList<String> clist=new CircularLinkedList<String>();
        clist.addFirst("Shahd");
        clist.addFirst("Alaa");
        clist.addLast("Shatha");
        clist.addLast("Noor");
        clist.addLast("Ruba");
        clist.addLast("Amal");
        clist.removeFirst();
        clist.removeLast();
        System.out.println(clist.getFirst());
        System.out.println(clist.getLast());
        clist.display();

        clist.rotate();
        clist.display();






    }
}
