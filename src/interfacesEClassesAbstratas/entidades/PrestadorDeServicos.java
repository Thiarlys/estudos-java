package interfacesEClassesAbstratas.entidades;

public class PrestadorDeServicos extends Funcionario implements ContraCheque{
    private Integer horasTrabalhadas;
    private Double valorPorHora;
    private Double valorAReceber;

    public PrestadorDeServicos(Integer id, String nome, Integer idade,Integer horasTrabalhadas, Double valorPorHora) {
        super(id, nome, idade);
        this.horasTrabalhadas = horasTrabalhadas;
        this.valorPorHora = valorPorHora;
    }

    public Integer getHorasTrabalhadas() {
        return horasTrabalhadas;
    }

    public void setHorasTrabalhadas(Integer horasTrabalhadas) {
        this.horasTrabalhadas = horasTrabalhadas;
    }

    public Double getValorPorHora() {
        return valorPorHora;
    }

    public void setValorPorHora(Double valorPorHora) {
        this.valorPorHora = valorPorHora;
    }

    public Double getValorAReceber() {
        return valorAReceber;
    }

    @Override
    public void calculoSalarioBruto() {
        if (horasTrabalhadas != null && valorPorHora != null) {
            this.valorAReceber = horasTrabalhadas * valorPorHora;
        }
        else {
            System.out.println("Valores inválidos.");
        }
    }

    @Override
    public void contraCheque() {
        System.out.println("ID: " + id + ", nome: " + nome + " , idade: " + idade);
        System.out.println("Valores: ");
        System.out.printf("A receber: %.2f",valorAReceber);
        System.out.println();
    }
}
