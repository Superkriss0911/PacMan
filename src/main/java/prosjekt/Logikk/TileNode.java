package prosjekt.Logikk;

public abstract class TileNode{
    protected Position position = new Position(0, 0);

    //gjør dette så jeg kan putte variabelen inn i super konstruktøren
    //tanke er uansett at alle noder skal ha samme størrelse så dette funker bra
    //den er public slik at verdien lett kan hentes når den trengs
    //siden den er static final kan den ikke endres uansett så den trenger ikke streng innkapsling
    public static final int size = 8;

    //for kollisjonsdeteksjon mot vegger
    protected boolean wall = false;



    public TileNode(double yPos, double xPos){


        position.setY(yPos);
        position.setX(xPos);
    }

    public boolean isWall(){
        return wall;
    }

    public Position getPosition(){
        return position;
    }
}
