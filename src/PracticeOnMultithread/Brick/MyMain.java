package PracticeOnMultithread.Brick;

public class MyMain {
    public static void main(String[] args) {
        Bricks[] brickA=new Bricks[50];
        Bricks[] brickB=new Bricks[50];


        for(int i=0;i<50;i++){
            Bricks b=new Bricks("Brick"+i);
            brickA[i]=b;

            System.out.println("Storing bricks "+brickA[i]+"name is "+brickA[i].getName());
        }
        for(int i=0;i<50;i++){
            Bricks temp= brickA[i];
            brickB[i]=temp;
            brickA[i]=null;

        }for(Bricks brick11:brickB){
            System.out.println("Printing brickB :"+brick11);
        }

    }
}
