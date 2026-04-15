package prosjekt.Logikk;

//her har jeg et interface for å tilfredstille oppgaven selv om det ikke trengs
//originalt sett var denne abstrakte klassen et interface men å bruke den som en superklasse funket bedre
public abstract class MoveableObject implements MoveableObjectGrensesnitt{

    protected Position position = new Position(0, 0);

    protected int width = TileNode.size;
    protected int height = TileNode.size;

    
    public MoveableObject(double yPos, double xPos){

        position.setY(yPos);
        position.setX(xPos);
    }


    public Position getPosition(){
        return position;
    }

    public int getWidth(){
        return width;
    }

    public int getHeight(){
        return height;
    }

    public abstract void move();
}
