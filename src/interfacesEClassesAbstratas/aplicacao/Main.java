package interfacesEClassesAbstratas.aplicacao;

import interfacesEClassesAbstratas.entidades.CLT;
import interfacesEClassesAbstratas.entidades.Estagiario;
import interfacesEClassesAbstratas.entidades.PrestadorDeServicos;

public class Main {
    public static void main(String[] args) {
        CLT clt = new CLT(111, "João",22,8.75,44);
        Estagiario estagiario = new Estagiario(222, "Maria",20,1000.00);
        PrestadorDeServicos pJ = new PrestadorDeServicos(333,"Pedro", 35, 20,50.00);

        System.out.println("CLT: ");
        clt.calculoSalarioBruto();
        clt.contraCheque();
        System.out.println();

        System.out.println("Estagiario: ");
        estagiario.calculoSalarioBruto();
        estagiario.contraCheque();
        System.out.println();

        System.out.println("Prestador de serviços: ");
        pJ.calculoSalarioBruto();
        pJ.contraCheque();
    }
}
