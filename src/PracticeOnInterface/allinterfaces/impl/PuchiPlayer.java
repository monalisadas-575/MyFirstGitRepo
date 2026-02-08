package PracticeOnInterface.allinterfaces.impl;

import PracticeOnInterface.allinterfaces.Audience;
import PracticeOnInterface.allinterfaces.Player;

public class PuchiPlayer implements Player, Audience {
    @Override
    public void play() {
        System.out.println("I am playing puchi");
    }

    @Override
    public String walk() {
        return "stick";
    }
}
