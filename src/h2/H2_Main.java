package h2;

public class H2_Main {

    public static void main(String[] args) {
        SimpleList myList = new SimpleList();
        
      
        Runnable printCurrentList = () -> {
            Node current = myList.getFirst();
            System.out.print("Aktuelle Liste: [");
            while (current != null) {
                System.out.print(current.getValue());
                current = current.getNext(); 
                if (current != null) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
        };
        
        System.out.println("=========================================");
        System.out.println("=== PRÜFUNG DES LISTEN-BEISPIELS ===");
        System.out.println("=========================================");
        
       
        
        System.out.println("\n--- SCHRITT 1: APPEND-Aufbau ---");
        myList.append(12);
        myList.append(45);
        myList.append(66);
        myList.append(12);
        myList.append(45);
        myList.append(60);
        
        System.out.print("Zustand nach Appends (Erwartet: 12, 45, 66, 12, 45, 60): ");
        printCurrentList.run(); 

      
        
        System.out.println("\n--- SCHRITT 2: getFirst(), getLast() ---");
        
        Node first = myList.getFirst();
        Node last = myList.getLast();
        
        System.out.println("-> getFirst() Wert: " + (first != null ? first.getValue() : "null") + " (Erwartet: 12)");
        System.out.println("-> getLast() Wert: " + (last != null ? last.getValue() : "null") + " (Erwartet: 60)");
        
      
        
        System.out.println("\n--- SCHRITT 3: insertAfter(45, 4) ---");
        boolean inserted = myList.insertAfter(45, 4); 
        System.out.println("-> Einfügen erfolgreich: " + inserted + " (Erwartet: true)");

        System.out.print("Zustand (Erwartet: 12, 45, 4, 66, 12, 45, 60): ");
        printCurrentList.run(); 

      
        
        System.out.println("\n--- SCHRITT 4: delete(45) ---");
        boolean deleted = myList.delete(45); 
        
        System.out.println("-> Löschen erfolgreich: " + deleted + " (Erwartet: true)");
        System.out.print("Endzustand (Erwartet: 12, 4, 66, 12, 45, 60): ");
        printCurrentList.run(); 
    }
}