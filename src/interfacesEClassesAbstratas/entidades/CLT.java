package interfacesEClassesAbstratas.entidades;

public class CLT extends Funcionario implements ContraCheque{
    private Integer horasSemanais;
    private Double salarioPorHora;
    private Double salarioBruto;

    public CLT(Integer id, String nome, Integer idade, Double salarioPorHora, Integer horasSemanais) {
        super(id, nome, idade);
        this.horasSemanais = horasSemanais;
        this.salarioPorHora = salarioPorHora;
    }

    public Double getSalarioPorHora() {
        return salarioPorHora;
    }

    public void setSalarioPorHora(Double salarioPorHora) {
        this.salarioPorHora = salarioPorHora;
    }

    public Integer getHorasSemanais() {
        return horasSemanais;
    }

    public void setHorasSemanais(Integer horasSemanais) {
        this.horasSemanais = horasSemanais;
    }

    public Double getSalarioBruto() {
        return salarioBruto;
    }

    @Override
    public void calculoSalarioBruto() {
        if (salarioPorHora != null && this.horasSemanais != null) {
            this.salarioBruto = salarioPorHora * (horasSemanais * 4);
        }
        else {
            System.out.println("Valores inválidos.");
        }
    }

    @Override
    public void contraCheque() {
        double INSS;
        double IRRF;
        double salarioLiquido;
        if(salarioBruto < 1601.00) {
            INSS = salarioBruto * 0.075;
            IRRF = 0;
            salarioLiquido = salarioBruto - (INSS + IRRF);
        } else {
            INSS = salarioBruto * 0.15;
            IRRF = salarioBruto * 0.15;
            salarioLiquido = salarioBruto - (INSS + IRRF);
        }
        System.out.println("ID: " + id + ", nome: " + nome + " , idade: " + idade);
        System.out.println("Valores: ");
        System.out.printf("Salario bruto: R$ %.2f", salarioBruto);
        System.out.println();
        System.out.printf("INSS: R$ %.2f", INSS);
        System.out.println();
        System.out.printf("IRRF: R$ %.2f", IRRF);
        System.out.println();
        System.out.printf("Salario liquido: R$ %.2f", salarioLiquido);
        System.out.println();

    }
}
