package exemple.model;

public class MonteurPizzaPoulet extends MonteurPizza {
    public void monterPate()      { pizza.setPate("tomate"); }
    public void monterSauce()     { pizza.setSauce("epice"); }
    public void monterGarniture() { pizza.setGarniture("Poulet"); }
}
