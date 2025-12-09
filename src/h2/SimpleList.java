package h2;

public class SimpleList { //verkette liste besteht aus einem kopfknoten der keinen echten wert speichert

    private Node head;

    // Konstruktor: Kopfknoten erstellen
    public SimpleList() {
        head = new Node(Integer.MIN_VALUE); // Beispiel-Wert
    }

    // Ersten echten Knoten zurückgeben
    public Node getFirst() {
        return head.next; // wenn liste leer dann null
    }

    // Letzten Knoten finden
    public Node getLast() {
        if (head.next == null) {
            return null; // Liste leer
        }

        Node current = head.next;
        while (current.next != null) {
            current = current.next;
        }
        return current;
    }

    // Wert ans Listenende dranhängen
    public void append(int newValue) {

        Node newNode = new Node(newValue);

        // Fall 1: Liste ist leer
        if (head.next == null) {
            head.next = newNode;
            return;
        }

        // Fall 2: Liste hat Elemente also letztes suchen
        Node last = getLast();
        last.next = newNode;
    }

    // 1. Auftreten eines Wertes finden
    public Node findFirst(int value) {
        Node current = head.next;

        while (current != null) {
            if (current.value == value) {
                return current;
            }
            current = current.next;
        }

        return null; // nicht gefunden
    }

    // Neuen Wert hinter einem best. Wert einfügen
    public boolean insertAfter(int preValue, int newValue) {

        Node found = findFirst(preValue);

        if (found == null) {
            return false; // preValue existiert nicht
        }

        Node newNode = new Node(newValue);

        newNode.next = found.next;
        found.next = newNode;

        return true;
    }

    // Ersten Knoten mit bestimmtem Wert löschen
    public boolean delete(int value) {

        // Liste leer???
        if (head.next == null) return false;

        Node prev = head;
        Node current = head.next;

        while (current != null) {
            if (current.value == value) {
                prev.next = current.next; // überspringen
                return true;
            }

            prev = current;
            current = current.next;
        }

        return false; // nicht gefunden
    }

    // Für Testausgabe
    public void printList() {
        Node current = head.next;

        while (current != null) {
            System.out.print(current.value);
            if (current.next != null) System.out.print(", ");
            current = current.next;
        }
        System.out.println();
    }
}
