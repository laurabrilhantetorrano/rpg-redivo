// Nome: Laura Brilhante, Anajulia Biscassi e Vinicius Brazão 
import classes.Guerreiro;

public class Main {

    public static void main(String[] args) {

        Guerreiro g1 = new Guerreiro(
                "Arthur",
                10,
                100,
                "Espada"
        );

        Guerreiro g2 = new Guerreiro(
                "Ragnar",
                8,
                80,
                "Machado"
        );

        // ataques
        g1.atacar();

        g1.atacar(25);
        
        g1.atacar(40, "Dragao");

        System.out.println();

        // comparar pontos de vida
        if (g1.getPontosDeVida() > g2.getPontosDeVida()) {

            System.out.println(g1.getNome() + " esta em melhor estado.");

        } else if (g2.getPontosDeVida() > g1.getPontosDeVida()) {

            System.out.println(g2.getNome() + " esta em melhor estado.");

        } else {

            System.out.println("Os dois estao com a mesma vida.");
        }
    }
}