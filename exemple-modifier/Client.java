package exemple.model;

public class Client {
    public static void main(String[] args) {

        Directeur d1 = new Directeur(new MonteurPizzaReine());
        d1.construire();
        System.out.println("...........Pizza Reine fabriquee...........");
        d1.getPizza().print();

        Directeur d2 = new Directeur(new MonteurPizzaPiquante());
        d2.construire();
        System.out.println("...........Pizza Piquante fabriquee...........");
        d2.getPizza().print();

        Directeur d3 = new Directeur(new MonteurPizzaPoulet());
        d3.construire();
        System.out.println("...........Pizza Poulet fabriquee...........");
        d3.getPizza().print();
    }
}
