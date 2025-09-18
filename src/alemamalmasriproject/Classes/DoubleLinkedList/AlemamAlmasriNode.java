/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package alemamalmasriproject.Classes.DoubleLinkedList;

/**
 *
 * @author Administrator
 */
public class AlemamAlmasriNode {


    public int place;
    public int prompt;
    public String type; // move to foreward or backward
    AlemamAlmasriNode next;
    AlemamAlmasriNode prev;

    public AlemamAlmasriNode(int place) {
        this.place = place;
        next = null;
        prev = null;
    }
 
}
