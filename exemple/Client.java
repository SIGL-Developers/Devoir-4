public class Client {
    public static void main(String[] args) {
        MonteurPizza monteurReine = new MonteurPizzaReine();
        new Directeur(monteurReine).construire();
        System.out.println("....... Pizza Reine fabriquee .......");
        monteurReine.getPizza().print();

        MonteurPizza monteurPiquante = new MonteurPizzaPiquante();
        new Directeur(monteurPiquante).construire();
        System.out.println("....... Pizza Piquante fabriquee .......");
        monteurPiquante.getPizza().print();
    }
}
