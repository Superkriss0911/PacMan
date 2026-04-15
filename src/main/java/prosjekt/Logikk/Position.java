package prosjekt.Logikk;


//en enkel måte å holde styr på koordinater
//alle klasser som trenger koordinater bruker denne

public class Position {
    
    private double yPos;
    private double xPos;

    public Position(double yPos, double xPos){
        this.yPos = yPos;
        this.xPos = xPos;
    }

    public void setY(double yPos) {
        this.yPos = yPos;
    }

    public void setX(double xPos) {
        this.xPos = xPos;
    }

    public void addY(double yPos){
        this.yPos += yPos;
    }

    public void addX(double xPos){
        this.xPos += xPos;
    }

    public double getY() {
        return yPos;
    }

    public double getX() {
        return xPos;
    }



    @Override
    public String toString(){
        return "y: " + yPos + " x: " + xPos;
    }
}
