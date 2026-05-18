package interfacesEClassesAbstratas.entidades;

public class Estagiario extends Funcionario implements ContraCheque{
    private Double bolsaEstagio;
    public Estagiario(Integer id, String nome, Integer idade, Double bolsaEstagio) {
        super(id, nome, idade);
        this.bolsaEstagio = bolsaEstagio;
    }

    public Double getBolsaEstagio() {
        return bolsaEstagio;
    }

    public void setBolsaEstagio(Double bolsaEstagio) {
        this.bolsaEstagio = bolsaEstagio;
    }

    @Override
    public void calculoSalarioBruto() {
        System.out.println("Estagiários recebem bolsa estagio. Não é possível calcular o salário bruto.");
    }

    @Override
    public void contraCheque() {
        System.out.println("ID: " + id + ", nome: " + nome + " , idade: " + idade);
        System.out.println("Valores: ");
        System.out.printf("Bolsa estágio: R$ %.2f",bolsaEstagio);
        System.out.println();
    }
}
