public class Main {
    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();

        System.out.println("Lista vacía: " + list.isEmpty());

        list.insertAtEnd(10);
        list.insertAtEnd(15);
        list.insertAtEnd(20);
        list.insertAtEnd(25);
        list.insertAtEnd(30);
        list.insertAtEnd(35);
        list.insertAtEnd(40);
        list.insertAtEnd(45);
        list.insertAtEnd(50);
        list.insertAtEnd(55);

        System.out.print("Lista creada con 10 datos: ");
        list.display();

        System.out.println("Parte 2");
        System.out.println("Lista original: ");
        list.display();

        System.out.println("Lista reverse: ");
        list.reverse();
        list.display();

        DoublyLinkedList singleList = new DoublyLinkedList();
        System.out.println("un solo elemento (caso borde)");
        singleList.insertAtEnd(60);
        singleList.display();
        System.out.println("Reversa");
        singleList.reverse();
        singleList.display();

        System.out.println("Parte 3 ");
        System.out.println("Parte 3.1 ");
        System.out.println("Lista original ");
        list.display();
        System.out.println("Nodo eliminado");
        list.deleteByValue(25);
        list.display();

    }
}