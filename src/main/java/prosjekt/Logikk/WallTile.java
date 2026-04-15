package prosjekt.Logikk;

public class WallTile extends TileNode {

    public WallTile(double yPos, double xPos){
        super(yPos, xPos);
        //overrider defaulten til Wall som er false, fordi denne her skal man sjekke kollisjon mot
        wall = true;
    }    
}
