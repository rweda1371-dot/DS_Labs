package DoublyLinkedList;

public class DoublyLinkedList<E> {
private Node<E> header;
private Node<E> trailer;
private int size=0;
public DoublyLinkedList() {
    header=new Node<>(prev:null, data:null, next:null)
    trailer=new Node<>(header, data:null);
    header.setNext(trailer);


}
public E getFirst(){
    if (header.getNext()==trailer()) return null;
    return header.getNext().getData();
}
public E getFirst(){
        if(isEmpty()) return null;
        return header.getNext().getData();
    }

private void addBetween(Node<E> left, E data, Node<E> right){
    Node<E> newNode=new Node<>(left,data,right);
    left.setNext(newNode);
    right.setPrev(newNode);
    size++;
}
public void addFirst(E data ){
    addBetween(header,data,header.getNext());
}

public void addlast(E data ){
    addBetween(trailer.getprev(),data,trailer);
}
private static class Node<E>{
    private Node<E> prev;
    private E data;
    private Node<E> Next;

}
}