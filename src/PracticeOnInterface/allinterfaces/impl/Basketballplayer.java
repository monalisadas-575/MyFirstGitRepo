package PracticeOnInterface.allinterfaces.impl;

import PracticeOnInterface.allinterfaces.Audience;
import PracticeOnInterface.allinterfaces.Player;

public  class Basketballplayer implements Player,Audience{
public static int playerNo=100;
    @Override
    public void play() {
        System.out.println("I am playing Basketball");


    }

    @Override
    public  String walk() {
        return "basket";
    }




}
