package prosjekt.logikk;

import prosjekt.Logikk.*;
import prosjekt.filLagring.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;




public class tests {
    private PacMan pacMan;

    @BeforeEach
    public void reset() {
        pacMan = new PacMan(0, 0);
    }


    @Test
    public void pacManDirectionTest(){
        assertEquals(Direction.UP, pacMan.getDirection());
        pacMan.setDirection(Direction.DOWN);
        assertEquals(Direction.DOWN, pacMan.getDirection());
        pacMan.setDirection(Direction.LEFT);
        assertEquals(Direction.LEFT, pacMan.getDirection());
        pacMan.setDirection(Direction.RIGHT);
        assertEquals(Direction.RIGHT, pacMan.getDirection());
        pacMan.setDirection(Direction.UP);
        assertEquals(Direction.UP, pacMan.getDirection());
    }

    @Test
    public void pacManMoveTest(){
        pacMan.move();
        assertEquals(-1.0, pacMan.getPosition().getY());
        assertEquals(0.0, pacMan.getPosition().getX());

        pacMan.setDirection(Direction.RIGHT);
        pacMan.move();
        pacMan.move();
        assertEquals(-1.0, pacMan.getPosition().getY());
        assertEquals(2.0, pacMan.getPosition().getX());
    }

    @Test
    public void filLagringsTest() throws IOException{
        FileHandler fileHandler = new FileHandler();
        fileHandler.save(0.0, 0.0);
        assertEquals("0.0 0.0", fileHandler.load());

        fileHandler.save(8.0, 4.0);
        assertEquals("8.0 4.0", fileHandler.load());

        fileHandler.save(8.0, 8.0);
        assertEquals("8.0 8.0", fileHandler.load());
    }

    @Test
    public void positionTest(){
        Position position = new Position(0, 0);

        assertEquals(0, position.getY());
        assertEquals(0, position.getX());

        position.addY(45);
        position.addX(-45);
        assertEquals(45, position.getY());
        assertEquals(-45, position.getX());

        position.setY(-1000000000);
        position.setX(999999999);

        assertEquals(-1000000000, position.getY());
        assertEquals(999999999, position.getX());
    }


    @Test
    public void TileTest(){

        TileNode openTile = new OpenTile(0, 0);
        TileNode wallTile = new WallTile(0, 0);

        assertFalse(openTile.isWall());
        assertTrue(wallTile.isWall());
    }

    @Test
    public void TileMapTest(){

        TileMap kart = new TileMap(28, 31);
        assertTrue(kart.getElement(0, 0).isWall());
        assertFalse(kart.getElement(1, 1).isWall());        
    }




    
}
