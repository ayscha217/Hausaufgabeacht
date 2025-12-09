package h2;

public class Node { //Nodes = Knoten

    public int value; //speichert Zahl im Knoten
    public Node next; //Zeiger auf nächsten Knoten

    public Node(int value) { //Konstruktor erstellt neuen Knoten
        this.value = value; //wert speichern
        this.next = null; //next soll am Anfang auf nix (null) zeigen
    }
}
