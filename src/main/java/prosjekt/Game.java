package prosjekt;
import prosjekt.Logikk.*;



public class Game {

    private PacMan pacman = new PacMan(TileNode.size, TileNode.size);
    private TileMap kart = new TileMap(28, 31);


    public void update(){

        //henter posisjonen pacman har tenkt å gå til
        Position position = pacman.nextPosition(pacman.getDirection());
        //henter posisjonen PacMan går til hvis han endrer retning, brukes for en input buffer
        Position wantedPosition = pacman.nextPosition(pacman.getNextDirection());

        //pacman endrer retning hvis han kan gå i neste retning
        //en uendelig inputbuffer før, som jeg senere vil endre til å bare fungere et par piklser før og et par piksler etter
        if (directionOpen(wantedPosition)){
            pacman.setDirection(pacman.getNextDirection());
        }
        //Pacman beveger seg i den retningen han går i så lenge han kan
        if(positionOpen(position)){
            pacman.move();
        }

        
    }


    private boolean positionInWall(Position position, int width, int height){
        //en metode jeg lagde istedenfor å ha 16 if setninger, som nå blir brukt i de to store switch casene
        //metoden sjekker om en posisjon den får inn er i en vegg eller ikke
        return kart.getElement((int) Math.floor((position.getY() + height) / TileNode.size), (int) Math.floor((position.getX() + width) / TileNode.size)).isWall();
    }

    private boolean directionOpen(Position wantedPosition){

        //en svær switch case som sjekker retningen PacMan har lyst til å gå i
        //så sjekker de to hjørnene til PacMan som er i den retningen
        //hvis de ikke er blokkert vil PacMan endre retning til den retningen han hadde lyst til å gå i

         switch (pacman.getNextDirection()) {

            case Direction.UP:
                if(!positionInWall(wantedPosition, 0, 0)){
                    if(!positionInWall(wantedPosition, pacman.getWidth() - 1, 0)){
                        return true;
                    }
                }
                break;

            case Direction.DOWN:
                //sjekker nede venstre hjørne
                if(!positionInWall(wantedPosition, 0, pacman.getHeight() - 1)){
                    //sjekker nedre høyre hjørne
                    //trekker fra 1 for å ikke sjekke neste celle
                    if(!positionInWall(wantedPosition, pacman.getWidth() - 1, pacman.getHeight() - 1)){
                        return true;
                    }
                }
                break;

            case Direction.LEFT:
                if(!positionInWall(wantedPosition, 0, 0)){
                    if(!positionInWall(wantedPosition, 0, pacman.getHeight() - 1)){
                        return true;
                    }
                }
                break;

            case Direction.RIGHT:
                if(!positionInWall(wantedPosition, pacman.getWidth() - 1, 0)){
                    if(!positionInWall(wantedPosition, pacman.getWidth() - 1, pacman.getHeight() - 1)){
                        return true;
                    }
                }
                break;
        
            default:
                return false;
        }
        return false;
    }


    private boolean positionOpen(Position position){

        //en svær switch case som sjekker hvilken retning PacMan går i
        //posisjonen som settes inn er den PacMan vil gå til
        //lar han gå fram hvis de to hjørnene i hans retning ikke havner inni en vegg
        //jeg tar -1 når jeg regner med pacmans høyde og bredde for å runde riktig inni metoden 


        switch (pacman.getDirection()) {

            case Direction.UP:
                if(!positionInWall(position, 0, 0)){
                    if(!positionInWall(position, pacman.getWidth() - 1, 0)){
                        return true;
                    }
                }
                break;

            case Direction.DOWN:
                if(!positionInWall(position, 0, pacman.getHeight() - 1)){
                    if(!positionInWall(position, pacman.getWidth() - 1, pacman.getHeight() - 1)){
                        return true;
                    }
                }
                break;

            case Direction.LEFT:
                if(!positionInWall(position, 0, 0)){
                    if(!positionInWall(position, 0, pacman.getHeight() - 1)){
                        return true;
                    }
                }
                break;

            case Direction.RIGHT:
                if(!positionInWall(position, pacman.getWidth() - 1, 0)){
                    if(!positionInWall(position, pacman.getWidth() - 1, pacman.getHeight() - 1)){
                        return true;
                    }
                }
                break;
        
            default:
                return false;
        }
        return false;
    }


    public TileMap getKart(){
        //dårlig innkapsling??? hvordan får jeg fiksa dette
        //bruker den i controller
        return kart;
    }

 



    public PacMan getPacMan(){
        return pacman;
    }
    
}
