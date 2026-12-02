package exemple.model;

public class Directeur {
    private MonteurPizza monteur;

    public Directeur(MonteurPizza monteur) {
        this.monteur = monteur;
    }

    public void construire() {
        monteur.creerNouvellePizza();
        monteur.monterPate();
        monteur.monterSauce();
        monteur.monterGarniture();
    }

    public Pizza getPizza() {
        return monteur.getPizza();
    }
}
