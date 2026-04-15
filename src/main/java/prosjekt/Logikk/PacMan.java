package prosjekt.Logikk;

public class PacMan extends MoveableObject {

    private double speed = 1;

    //starter med default å gå oppover for å unngå en error for nå
    Direction direction = Direction.UP;
    Direction nextDirection = Direction.UP;


    public PacMan(double yPos, double xPos){
        super(yPos, xPos);
    }

    public void move(){
        switch (direction) {
            //fordi koordinatsystemet starter på 0,0 i topp venstre hjørne så vil W (oppover retningen) fjerne Y
            // og S (nedover) legge til Y. 
            //A og D (venstre og høyre) funker som i et vanlig koordinatsystem
            case Direction.UP:
                position.addY(-speed);
                break;
            case Direction.DOWN:
                position.addY(speed);
                break;
            case Direction.LEFT:
                position.addX(-speed);
                break;
            case Direction.RIGHT:
                position.addX(speed);
                break;
        
            default:
                break;
        }
    };

    //samme som over men denne returnerer hva den neste posisjonen kommer til å være
    //istedenfor å fakttisk endre posisjonen til objektet
    //brukes for å kunne kalkulere fremtiden for innput buffering

    public Position nextPosition(Direction retning){

        Position returnPosition = new Position(position.getY(), position.getX());


        switch (retning) {
             case Direction.UP:
                returnPosition.addY(-speed);
                break;
            case Direction.DOWN:
                returnPosition.addY(speed);
                break;
            case Direction.LEFT:
                returnPosition.addX(-speed);
                break;
            case Direction.RIGHT:
                returnPosition.addX(speed);
                break;
        
            default:
                break;
        }
        return returnPosition;
    }

    public void setNextDirection(Direction code){
        nextDirection = code;
    }

    public void setDirection(Direction code){
        direction = code;
        System.out.println(direction);
    }

    public Direction getNextDirection(){
        return nextDirection;
    }

    public Direction getDirection(){
        return direction;
    }
}


    

