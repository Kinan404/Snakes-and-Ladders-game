/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package alemamalmasriproject.Classes.DoubleLinkedList;

import alemamalmasriproject.Classes.LinkedList.AlemamAlmasriLinkedList;

public class AlemamAlmasriDoubleLinkedList {

    public AlemamAlmasriNode head;
    public AlemamAlmasriNode tail;
    public AlemamAlmasriNode pointer;
    int size;
    public int numberOfSpots;

    public AlemamAlmasriDoubleLinkedList(int numberOfSpots) {
        this.numberOfSpots = numberOfSpots;
        head = null;
        tail = null;
        pointer = null;
        size = 0;
    }

//    public String chooseRandompropmt() {
//        int rand = (int) (Math.random() * 5) + 1;
//        switch (rand) {
//            case 1: // -5 
//                return "-5";
//            case 2: // +10
//                return 10;
//            case 3: { // move forward
//                int stepsForward = (int) (Math.random() * 6) + 1;
//                return stepsForward;
//            }
//            case 4: {
//                int stepsBackward = (int) (Math.random() * 6) + 1;
//                return -1 * stepsBackward;
//            }
//            case 5:
//                return 0;
//            default:
//                return 0; // Always good to have a default case
//        }
//    }
    public String chooseRandompropmt() {
        int rand = (int) (Math.random() * 5) + 1;
        switch (rand) {
            case 1: // -5 
                return "-5";
            case 2: // +10
                return "+10";
            case 3: { // move forward
                return "Mf";
            }
            case 4: {
                return "Mb";
            }
            case 5:
                return "0";
            default:
                return "0"; // Always good to have a default case
        }
    }

    public void generateSpots() {
        for (int i = 1; i <= numberOfSpots; i++) {
            this.add(i);
        }

    }

    public void fillSpotsRandomly() {
        AlemamAlmasriNode temp = head;

        while (temp != null) {

            if (chooseRandompropmt().equals("-5")) {
                temp.type = "-points";
                temp.prompt = -5;
            } else if (chooseRandompropmt().equals("+10")) {
                temp.type = "+points";
                temp.prompt = 10;
            } else if (chooseRandompropmt().equals("Mf")) {
                temp.type = "Mf";
                temp.prompt = random1to6();
            } else if (chooseRandompropmt().equals("Mb")) {
                temp.type = "Mb";
                temp.prompt = random1to6();
            } else {
                temp.type = "Em";
                temp.prompt = 0;
            }

            temp = temp.next;
        }
        // Choosing one spot that will have great treasure
        chooseGreatTreasure();
        editfirstsixspots();
        }

    // Choosing one spot randomly that will have great treasure
    public void chooseGreatTreasure() {
        int rand = (int) (Math.random() * 36) + 1;
        AlemamAlmasriNode uniqe = search(rand);
        uniqe.type = "+100";
        uniqe.prompt = 100;
    }
    public void editfirstsixspots(){
        AlemamAlmasriNode temp = head;
        for(int i = 0; i < 7; i++) {
            if(temp != null) {
                if(temp.type.equals("Mb")) {
                    temp.type = "Em";
                    temp.prompt = 0;
                }
            }
            temp = temp.next;
        }
    }
    public int random1to6() {
        int rand = (int) (Math.random() * 6) + 1;
        return rand;
    }

    public void append(AlemamAlmasriNode node) {

        if (head == null) {
            head = node;
            tail = node;
            size++;
        } else {
            tail.next = node;
            size++;
        }
    }

    public void add(int data) {
        AlemamAlmasriNode temp = head;
        AlemamAlmasriNode element = new AlemamAlmasriNode(data);
        if (head == null) {
            head = element;
            tail = element;
            size++;
        } else {
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = element;
            element.prev = temp;
            tail = temp;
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

    public void moveforward(int steps) {
        // Check just for the FIRSR Movement
        if(pointer == null){
            pointer = head;
            steps--;
           
        }
        for (int i = 0; i < steps; i++) {
            
            if (pointer.next != null) 
                pointer = pointer.next;
        }
    }
    public void movebackward(int steps) {
        for (int i = 0; i < steps; i++) {
            if (pointer.prev != null) 
                pointer = pointer.prev;
        }
    }
    public void traverse() {
        AlemamAlmasriNode current = head;
        while (current.next != null) {
            System.out.println("place -> " + current.place + " Type : " + current.type + " value -> " + current.prompt);
            current = current.next;
        }
        System.out.println("place -> " + current.place + " Type : " + current.type + " value -> " + current.prompt);

    }

    public static void main(String[] args) {
        AlemamAlmasriDoubleLinkedList s = new AlemamAlmasriDoubleLinkedList(36);
        s.generateSpots();
        s.fillSpotsRandomly();
        s.traverse();

    }
}
