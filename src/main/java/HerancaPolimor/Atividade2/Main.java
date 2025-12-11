package HerancaPolimor.Atividade2;

public class Main {
    public static void main(String[] args){
        IngressoMeia ingressoMeia = new IngressoMeia(30.0, "Homem-Aranha", false);

        System.out.println("\nDepois do desconto:");
        ingressoMeia.aplicarDesconto();
        System.out.println(ingressoMeia.toString());

        IngressoFamilia ingressoFamilia = new IngressoFamilia( 30.0, "Vingadores", true, 3);
        ingressoFamilia.IngressoDesconto();
        System.out.println(ingressoFamilia.toString());

    }
}
