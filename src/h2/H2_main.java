package h2;

public class H2_main {
    public static void main(String[] args) {

        SimpleList myList = new SimpleList();

        myList.append(12);
        myList.append(45);
        myList.append(66);
        myList.append(12);
        myList.append(45);
        myList.append(60);

        System.out.println("Liste nach den Appends:");
        myList.printList();

        System.out.println("\ninsertAfter(45, 4): " + myList.insertAfter(45, 4));
        myList.printList();

        System.out.println("\nfindFirst(45) → Node:");
        Node n = myList.findFirst(45);
        System.out.println(n == null ? "Nicht gefunden" : n.value);

        System.out.println("\ndelete(45): " + myList.delete(45));
        myList.printList();
    }
}
