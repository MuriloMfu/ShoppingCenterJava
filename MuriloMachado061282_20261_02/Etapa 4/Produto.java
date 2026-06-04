public class Produto {

    private String nome;
    private double preco;
    private Data dataValidade;

    public Produto(String nome,
                    double preco,
                    Data dataValidade) {

        this.nome = nome;
        this.preco = preco;
        this.dataValidade = dataValidade;
    }

    public boolean estaVencido(Data dataAtual) {

        if (dataAtual.getAno() >
                dataValidade.getAno()) {

            return true;
        }

        if (dataAtual.getAno() ==
                dataValidade.getAno()) {

            if (dataAtual.getMes() >
                    dataValidade.getMes()) {

                return true;
            }

            if (dataAtual.getMes() ==
                    dataValidade.getMes()) {

                return dataAtual.getDia() >
                        dataValidade.getDia();
            }
        }

        return false;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public Data getDataValidade() {
        return dataValidade;
    }

    public void setDataValidade(Data dataValidade) {
        this.dataValidade = dataValidade;
    }

    @Override
    public String toString() {

        return "\nNome: " + nome +
               "\nPreco: " + preco +
               "\nData Validade: " + dataValidade;
    }
}