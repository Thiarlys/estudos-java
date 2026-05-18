package interfacesEClassesAbstratas.entidades;

public abstract class Funcionario {
    protected Integer id;
    protected String nome;
    protected Integer idade;

    public Funcionario(Integer id, String nome, Integer idade) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
    }

    public abstract void calculoSalarioBruto();

}
