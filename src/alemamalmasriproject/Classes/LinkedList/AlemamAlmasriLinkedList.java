package alemamalmasriproject.Classes.LinkedList;

/**
 *
 * @author Administrator
 */
public class AlemamAlmasriLinkedList {

    public static class sLinkedlist {

        AlemamAlmasriNode head;
        public AlemamAlmasriNode pointer;
        int size;
        public int numberOfSpots;

        public sLinkedlist(int num) {
            size = 0;
            numberOfSpots = num;
            pointer = null;
        }

        public int chooseRandomPoint() {
            int rand = (int) (Math.random() * 3) + 1;
            int amount = 0;
            if (rand == 1) {
                amount = -5;
            } else if (rand == 2) {
                amount = 10;
            } else {
                amount = 0;
            }
            return amount;
        }

        public void generateSpots() {
            for (int i = 1; i <= numberOfSpots; i++) {
                this.Append(i);
            }
        }

        public void fillSpotsRandomly() {
            AlemamAlmasriNode temp = head;
            while (temp != null) {
                temp.point = chooseRandomPoint();
                temp = temp.next;
            }
            // Choosing one spot that will have Grand Treasure 
            int rand = (int) (Math.random() * 36) + 1;
            search(rand).point = 100;
            System.out.println("The search one is :" + search(rand).place);
            // Making balance for spot values 
            for (int i = 1; i <= 21; i = i + 3) {
                if (search(i).point != 100) {
                    search(i).point = 10;
                }
            }
        }

        public void Append(int item) {
            AlemamAlmasriNode n = new AlemamAlmasriNode(item);
            if (head == null) {
                head = n;
                size++;
            } else {
                AlemamAlmasriNode current = head;
                while (current.next != null) {
                    current = current.next;
                }
                current.next = n;
                size++;

            }
        }

        public AlemamAlmasriNode search(int searchedplace) {
            AlemamAlmasriNode temp = head;
            while (temp != null) {
                if (temp.place == searchedplace) {
                    break;
                }
                temp = temp.next;
            }
            return temp;
        }

        public void Appendatbeganing(int item) {
            AlemamAlmasriNode n = new AlemamAlmasriNode(item);
            n.next = head;
            head = n;
            size++;

        }

        public void print() {
            AlemamAlmasriNode temp = head;
            while (temp.next != null) {
                System.out.println("place -> " + temp.place + " Value is : " + temp.point);
                temp = temp.next;
            }
                System.out.println("place -> " + temp.place + " Value is : " + temp.point);
        }
    

    public void moveforward(int steps) {
        // Check just for the FIRSR Movement
        if (pointer == null) {
            pointer = head;
            steps--;
        }
        for (int i = 0; i < steps; i++) {

            if (pointer.next != null) {
                pointer = pointer.next;
            }
        }
    }

    public void moveuntilend() {
        AlemamAlmasriNode temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        if (temp != null) {
            pointer = temp;
        }
    }

    public void delete(int item) {
        if (head == null) {
            System.out.println("No element in linkedlist !");
            return;
        }
        if (head.place == item) {
            head = head.next;
            System.out.println("Element has been deleted succesfully");
            size--;

            return;
        }
        AlemamAlmasriNode temp = head;
        while (temp != null) {
            if (temp.next.place == item) {
                temp.next = temp.next.next;
                size--;

                return;
            }
        }
    }

    public void deleteend() {
        if (head == null) {
            System.out.println("No element in linkedlist !");
            return;
        }

        AlemamAlmasriNode temp = head;
        while (temp != null) {
            if (temp.next.next == null) {
                temp.next = null;
                return;
            }
            temp = temp.next;
        }
        size--;

    }

    public void traverse() {
        AlemamAlmasriNode current = head;
        while (current.next != null) {
            System.out.println("place -> " + current.place + "value -> " + current.point);
            current = current.next;
        }
        System.out.println("place -> " + current.place + "value -> " + current.point);

    }

    public void move(int steps) {
//        for(int i = 0; i )
    }

    public static void main(String[] args) {

        sLinkedlist s = new sLinkedlist(36);
        s.generateSpots();
        s.fillSpotsRandomly();
        s.traverse();

    }

}
}
