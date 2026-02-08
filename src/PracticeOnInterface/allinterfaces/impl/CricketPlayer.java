package PracticeOnInterface.allinterfaces.impl;

import PracticeOnInterface.allinterfaces.Audience;
import PracticeOnInterface.allinterfaces.Player;

public class CricketPlayer implements Player, Audience {

    @Override
    public void play() {
        System.out.println(playerNo);
        System.out.println("I am playing Cricket and kicking Dundun");
    }

    @Override
    public String walk() {
        return "bat";
    }


}
