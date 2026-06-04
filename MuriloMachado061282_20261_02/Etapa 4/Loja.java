public class Loja {

    private String nome;
    private int quantidadeFuncionarios;
    private double salarioBaseFuncionario;
    private Endereco endereco;
    private Data dataFundacao;
    private Produto[] estoqueProdutos;

    public Loja(String nome, int quantidadeFuncionarios,
                 double salarioBaseFuncionario,
                 Endereco endereco,
                 Data dataFundacao,
                 int quantidadeMaximaProdutos) {

        this.nome = nome;
        this.quantidadeFuncionarios = quantidadeFuncionarios;
        this.salarioBaseFuncionario = salarioBaseFuncionario;
        this.endereco = endereco;
        this.dataFundacao = dataFundacao;

        estoqueProdutos = new Produto[quantidadeMaximaProdutos];
    }

    public Loja(String nome, int quantidadeFuncionarios,
                 Endereco endereco,
                 Data dataFundacao,
                 int quantidadeMaximaProdutos) {

        this.nome = nome;
        this.quantidadeFuncionarios = quantidadeFuncionarios;
        this.salarioBaseFuncionario = -1;
        this.endereco = endereco;
        this.dataFundacao = dataFundacao;

        estoqueProdutos = new Produto[quantidadeMaximaProdutos];
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getQuantidadeFuncionarios() {
        return quantidadeFuncionarios;
    }

    public void setQuantidadeFuncionarios(int quantidadeFuncionarios) {
        this.quantidadeFuncionarios = quantidadeFuncionarios;
    }

    public double getSalarioBaseFuncionario() {
        return salarioBaseFuncionario;
    }

    public void setSalarioBaseFuncionario(double salarioBaseFuncionario) {
        this.salarioBaseFuncionario = salarioBaseFuncionario;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public Data getDataFundacao() {
        return dataFundacao;
    }

    public void setDataFundacao(Data dataFundacao) {
        this.dataFundacao = dataFundacao;
    }

    public Produto[] getEstoqueProdutos() {
        return estoqueProdutos;
    }

    public void setEstoqueProdutos(Produto[] estoqueProdutos) {
        this.estoqueProdutos = estoqueProdutos;
    }

    public double gastosComSalario() {

        if (salarioBaseFuncionario == -1.0) {
            return -1;
        }

        return salarioBaseFuncionario * quantidadeFuncionarios;
    }

    public char tamanhoDaLoja() {

        if (quantidadeFuncionarios < 10) {
            return 'P';
        } else if (quantidadeFuncionarios <= 30) {
            return 'M';
        } else {
            return 'G';
        }
    }

    public void imprimeProdutos() {

        for (int i = 0; i < estoqueProdutos.length; i++) {

            if (estoqueProdutos[i] != null) {
                System.out.println(estoqueProdutos[i]);
            }
        }
    }

    public boolean insereProduto(Produto produto) {

        for (int i = 0; i < estoqueProdutos.length; i++) {

            if (estoqueProdutos[i] == null) {
                estoqueProdutos[i] = produto;
                return true;
            }
        }

        return false;
    }

    public boolean removeProduto(String nomeProduto) {

        for (int i = 0; i < estoqueProdutos.length; i++) {

            if (estoqueProdutos[i] != null &&
                estoqueProdutos[i].getNome().equalsIgnoreCase(nomeProduto)) {

                estoqueProdutos[i] = null;
                return true;
            }
        }

        return false;
    }

    @Override
    public String toString() {

    String produtos = "";

    for (int i = 0; i < estoqueProdutos.length; i++) {

        if (estoqueProdutos[i] != null) {
            produtos += estoqueProdutos[i] + "\n";
        }
    }

    return "\nLoja: " + nome +
           "\nFuncionários: " + quantidadeFuncionarios +
           "\nSalário Base: " + salarioBaseFuncionario +
           "\nEndereço: " + endereco +
           "\nData Fundação: " + dataFundacao +
           "\nProdutos:\n" + produtos;
    }
}    