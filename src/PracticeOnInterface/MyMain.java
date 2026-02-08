package PracticeOnInterface;
import PracticeOnInterface.allinterfaces.Player;
import PracticeOnInterface.allinterfaces.impl.Basketballplayer;
import PracticeOnInterface.allinterfaces.impl.CricketPlayer;
import PracticeOnInterface.allinterfaces.impl.PuchiPlayer;

public class MyMain {



    public static void main(String[] args) {
        Player pl1=new CricketPlayer();
        //Player pl2=new Basketballplayer();
        Player pl3=new PuchiPlayer();
        //System.out.println(pl1.nationality());
        pl1.play();
        pl1.walk();
        System.out.println(Basketballplayer.playerNo);
    }
}
