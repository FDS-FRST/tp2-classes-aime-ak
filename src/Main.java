import org.example.Rectangle;

public class Main {
    public static void main(String[] args) {

        // Instance 1 : constructeur par défaut
        Rectangle r1 = new Rectangle();

        // Instance 2 : constructeur avec paramètres
        Rectangle r2 = new Rectangle(5, 8);

        System.out.println("Rectangle 1 : ");
        System.out.println("Surface = " + r1.surface());
        System.out.println("Périmètre = " + r1.perimetre());

        System.out.println("\nRectangle 2 : ");
        System.out.println("Surface = " + r2.surface());
        System.out.println("Périmètre = " + r2.perimetre());
    }
}
