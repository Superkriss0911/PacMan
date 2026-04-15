package prosjekt;
import prosjekt.Logikk.*;
import prosjekt.filLagring.*;

import java.io.IOException;
import java.io.InputStream;

import javafx.animation.AnimationTimer;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;



public class Controller {


    //henter alle pane-s fra fxml filen, java fx kobler dette opp så lenge @FXML står foran
    //spillet er kodet med 224 x 288, samme størrelse som den originale PacMan spillet
    //deretter skalert opp




    @FXML
    private StackPane skjermLag;
    @FXML
    private Pane spillverden;
    @FXML
    private GridPane board;
    @FXML
    private Pane bevegelsesLag;

    //henter knapper for lagring og laste inn
    @FXML
    private Button lagreKnapp;
    @FXML
    private Button lastInnKnapp;

    //trenger denne senere så lager en atributt her så den bare trenger å hentes en gang
    //kan ikke hente den her pga scene ikke er laget enda
    private Scene scene;

    private Game game;

    private FileHandler fileHandler = new FileHandler();

    //skalerer opp skjermen fra disse størrelsene som all logikken er kodet ut ifra
    private int basisWidth = 224;
    private int basisHeight = 288; 




    //images
    //Dette lagde jeg i etterkant får å abstrahere ut javafx fra alt i logikken
    //for å følge MVC prinsippet ordentlig

    private ImageView pacManView;


    
    //denne kjøres automatisk når spillet startes

    public void initialize(){

        game = new Game();

        initializePacMan();
        initializeBoard();

        oprettFilHvisMangler();
        


        AnimationTimer gameLoop = new AnimationTimer() {
            @Override
            public void handle(long now){
                game.update();
                drawMovementLayer();
            }
        };

        gameLoop.start();

        

        //denne her kjører etterpå pga scene har ikke blitt laget enda
        //siden Controller controller = loader.getController(); kjører før scene blir ferdigstilt i GameApp.java
        Platform.runLater(()-> {
            this.scene = skjermLag.getScene();
            //legger til listeners slik at updatescale metoden blir kjørt hver gang vinduets størrelse oppdateres
            if (scene != null){
                scene.widthProperty().addListener((obs, oldVal, newVal) ->{
                    updateScale();
                });

                scene.heightProperty().addListener((obs, oldVal, newVal) ->{
                    updateScale();
                });

                updateScale();
            }
        });
    }

    //regner ut forskjellen på skjermstørrelsen og spillets størrelse, og så endrer skaleringen slik at det passer skjermen
    private void updateScale(){
        
        double scale = Math.min(scene.getWidth() / basisWidth, scene.getHeight() /basisHeight);

        spillverden.setScaleX(scale);
        spillverden.setScaleY(scale);
    }


    public void initializeBoard(){

        TileMap kart = game.getKart();
        
        for (int y = 0; y < kart.getLength(); y++) {
            for (int x = 0; x < kart.getWidth(); x++) {
                TileNode tile = kart.getElement(y, x);


                Rectangle rect = new Rectangle(TileNode.size, TileNode.size);

                rect.setX(tile.getPosition().getX());
                rect.setY(tile.getPosition().getY());

                // Bestem farge basert på om det er vegg eller ikke
                rect.setFill(tile.isWall() ? Color.BLUE : Color.BLACK);

                // GridPane.add(node, kolonne, rad)
                board.add(rect, x, y);
            }
        }
    }

    public void initializePacMan(){
        //lager et bilde og putter det inn i riktig Pane
        //etter jeg gjør dette trenger jeg bare endre på koordinatene til PacMan imens spillet kjører
        //og PacMan vil bli tegnet riktig
        InputStream stream = getClass().getResourceAsStream("midlertidigPacMan.png");

        Image bilde = new Image(stream);
        pacManView = new ImageView(bilde);

        pacManView.setFitWidth(TileNode.size);
        pacManView.setFitHeight(TileNode.size);
        pacManView.setPreserveRatio(true);
        
        bevegelsesLag.getChildren().add(pacManView);
    }

    public void updatePacManImage(){
        
        Position position = game.getPacMan().getPosition(); 

        pacManView.setY(position.getY());
        pacManView.setX(position.getX());
    }

    public void drawMovementLayer(){
        updatePacManImage();
        //update spøkelser images
    }



    // setter PacMans neste retning til retningen som har blitt trykket
    //gjør om fra Keycode til min egen enum for å ikke ha noen elementer av javafx i logikken
    //slik at MVC prinsippet blir holdt 
    public void setInput(KeyCode code){
        Direction returnCode;

        switch (code) {
             case W:
                returnCode = Direction.UP;
                break;
            case S:
                returnCode = Direction.DOWN;
                break;
            case A:
                returnCode = Direction.LEFT;
                break;
            case D:
                returnCode = Direction.RIGHT;
                break;
        
            default:
                returnCode = Direction.UP;
                break;
        }

        game.getPacMan().setNextDirection(returnCode);
    }


    //lager en fil hvis den ikke finnes
    //slik at spillet ikke gir feilmelding dersom du trykker på load for første gang.
    private void oprettFilHvisMangler(){
        Position position = game.getPacMan().getPosition();
         try {
        fileHandler.lagFilHvisMangler(position.getY(), position.getX());
        }
        catch (IOException exception){
           visFeilmelding("Opretting av fil feilet", "kunne ikke oprette en basis fil, du må lagre en ny fil før du kan laste inn noe " + exception.getMessage());
        }
    }

    //lar knappene kjøre en metode hver

    //jeg har lagt inn irreterende popups for informasjon for feilbehandling og feedback for å ha lagret og lastet inn filene
    //Lekte meg rundt med et tekst element på skjermen men fikk ikke plass til den med skjermstørrelsen og det så litt dårlig ut
    //så da ble det dette. Kommer nok til å endre dette i framtiden pga det er egentlig en dårlig løsning

    @FXML
    private void lagre(){
        try{
        Position position = game.getPacMan().getPosition(); 
        fileHandler.save(position.getY(), position.getX());
        visMelding("Fil lagret", "filen har blitt lagret");
        } 
        catch(IOException exception){
            visFeilmelding("Lagring feilet", "klarte ikke lagre filen " + exception.getMessage());
        }
    }
    @FXML
    private void lastInn(){
        try{
        String stringPosition = fileHandler.load();
        String[] stringPositions = stringPosition.split(" ");
        Position position = game.getPacMan().getPosition(); 
        position.setY(Double.parseDouble(stringPositions[0]));
        position.setX(Double.parseDouble(stringPositions[1]));
        visMelding("Fil lastet inn", "filen har blitt lastet inn");
        }
        catch(IOException exception){
            visFeilmelding("Last inn feilet", "kunne ikke laste inn filen " + exception.getMessage());
        }
    }



    //enkle metoder for popups av informasjonsmelding og feilmelding
    
    private void visFeilmelding(String tittel, String innhold) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(tittel);
        alert.setHeaderText(null);
        alert.setContentText(innhold);
        alert.showAndWait();
    }

    private void visMelding(String tittel, String innhold) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(tittel);
        alert.setHeaderText(null);
        alert.setContentText(innhold);
        alert.showAndWait();
    }

    
}

