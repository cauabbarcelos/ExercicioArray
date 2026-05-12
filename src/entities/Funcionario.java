package entities;

public class Funcionario {

    private  Integer idFuncionario;
    private  String nome;
    private  Double salario;

    public Funcionario() {

    }
    public Funcionario(Integer idFuncionario, String nome, Double salario) {
        this.idFuncionario = idFuncionario;
        this.nome = nome;
        this.salario = salario;
    }

    public Integer getIdFuncionario() {
        return idFuncionario;
    }

    public void setIdFuncionario(Integer idFuncionario) {
        this.idFuncionario = idFuncionario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }
    public void aumentoSalario(double porcentagem) {
        salario += salario * porcentagem / 100.0;
    }
    public String toString() {
        return idFuncionario+ ", " + nome + ", " + salario;
    }
}
