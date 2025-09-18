/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package alemamalmasriproject.Classes.Tree;

import alemamalmasriproject.Classes.Generalclasses.AlemamAlmasriPlayer;

/**
 *
 * @author Administrator
 */
public class AlemamAlmasriNode {

    AlemamAlmasriNode left;
    AlemamAlmasriNode right;
    public int score;
    public String name;
    public String level;

public AlemamAlmasriNode(String name, String level, int score) {
    this.name = name;
    this.level = level;
    this.score = score;
}
}
