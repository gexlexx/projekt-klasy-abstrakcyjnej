public abstract class Figura {
private String kolor;

public Figura(String Kolor) {
this.kolor = kolor;
}
public abstract double obliczPole();
public abstract double obliczObwod();
@Override
public String toString() {
return "Figura [kolor=" + kolor +"]";
}
}
