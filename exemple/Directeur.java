public class Directeur {
    private final MonteurPizza monteur;

    public Directeur(MonteurPizza monteur) { this.monteur = monteur; }

    public void construire() {
        monteur.monterPate();
        monteur.monterSauce();
        monteur.monterGarniture();
    }
}
