public class Loja {
    
    private String Nome;
    private int QuantidadeFuncionarios;
    private double SalarioBaseFuncionario;

    public Loja(String Nome, int QuantidadeFuncionarios, double SalarioBaseFuncionario) {
        this.Nome = Nome;
        this.QuantidadeFuncionarios = QuantidadeFuncionarios;
        this.SalarioBaseFuncionario = SalarioBaseFuncionario;
    }

    public Loja(String Nome, int QuantidadeFuncionarios) {
        this.Nome = Nome;
        this.QuantidadeFuncionarios = QuantidadeFuncionarios;
        this.SalarioBaseFuncionario = -1;
    }

    public String getNome() {
        return Nome;
    }

    public void setNome(String nome) {
        Nome = nome;
    }

    public int getQuantidadeFuncionarios() {
        return QuantidadeFuncionarios;
    }

    public void setQuantidadeFuncionarios(int quantidadeFuncionarios) {
        QuantidadeFuncionarios = quantidadeFuncionarios;
    }

    public double getSalarioBaseFuncionario() {
        return SalarioBaseFuncionario;
    }

    public void setSalarioBaseFuncionario(double salarioBaseFuncionario) {
        SalarioBaseFuncionario = salarioBaseFuncionario;
    }
    
    @Override
    public String toString(){
        return "Nome: " + Nome + "\nQuantidade de Funcionarios: " + QuantidadeFuncionarios + "\nSalario Base dos Funcionario: " + SalarioBaseFuncionario;
    }

    public double gastosComSalario(){
        if(SalarioBaseFuncionario < 0){
            System.out.println("Não foi possível calcular os gastos com salário.");
        }
        return QuantidadeFuncionarios * SalarioBaseFuncionario;
    }

    public char tamanhoDaLoja(){
        if(QuantidadeFuncionarios < 10){
            return 'P';
        } else if(QuantidadeFuncionarios >= 10 && QuantidadeFuncionarios <= 30){
            return 'M';
        } else {
            return 'G';
        }
    }
}
