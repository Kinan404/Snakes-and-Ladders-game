
package alemamalmasriproject.Classes.Generalclasses;

public class AlemamAlmasriPlayer {
    
    public String name;
    public int place;
    public int points;
    public String level;
    
    
    public AlemamAlmasriPlayer(String name) {
        this.name = name;
        place = 0;
        points = 0;
    }
    
    public void move(int steps) {
//        if(points + steps >= 0){
            place += steps;
//        }
    }
    
    public void changepoints(int point) {
        if(points + point >= 0){
            points += point;
        }
    }    
    public void changepoints(String t, int point) {
        if(t.equals("-points") || t.equals("+points") || t.equals("Em") || point == 100) {
            changepoints(point);
        } 
    }  


}
