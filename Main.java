public class Main {
public static void main(String[] args) {
Figura kolo = new Kolo(5.0, "czerwony");
Figura prostokat = new Prostokat(4.0, 6.0, "niebieski");
System.out.println("=== klasa abstrakcyjna --- przyklad ===");
System.out.println();
wyswietlInfo(kolo);
System.out.println();
wyswietlInfo(prostokat);
}
}
