public class Shopping {

    private String nome;
    private Endereco endereco;
    private Loja[] lojas;

    public Shopping(String nome, Endereco endereco, int quantidadeMaximaLojas) {

        this.nome = nome;
        this.endereco = endereco;

        lojas = new Loja[quantidadeMaximaLojas];
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public Loja[] getLojas() {
        return lojas;
    }

    public void setLojas(Loja[] lojas) {
        this.lojas = lojas;
    }

    public boolean insereLoja(Loja loja) {

        for (int i = 0; i < lojas.length; i++) {

            if (lojas[i] == null) {
                lojas[i] = loja;
                return true;
            }
        }

        return false;
    }

    public boolean removeLoja(String nomeLoja) {

        for (int i = 0; i < lojas.length; i++) {

            if (lojas[i] != null &&
                lojas[i].getNome().equalsIgnoreCase(nomeLoja)) {

                lojas[i] = null;
                return true;
            }
        }

        return false;
    }

    public int quantidadeLojasPorTipo(String tipoLoja) {

    int contador = 0;

    if (!tipoLoja.equalsIgnoreCase("Cosmetico") &&
        !tipoLoja.equalsIgnoreCase("Vestuario") &&
        !tipoLoja.equalsIgnoreCase("Bijuteria") &&
        !tipoLoja.equalsIgnoreCase("Alimentacao") &&
        !tipoLoja.equalsIgnoreCase("Informatica") &&
        !tipoLoja.equalsIgnoreCase("Informática")) {

        return -1;
    }

    for (int i = 0; i < lojas.length; i++) {

        if (lojas[i] != null) {

            if (tipoLoja.equalsIgnoreCase("Cosmetico")
                    && lojas[i] instanceof Cosmetico) {

                contador++;

            } else if (tipoLoja.equalsIgnoreCase("Vestuario")
                    && lojas[i] instanceof Vestuario) {

                contador++;

            } else if (tipoLoja.equalsIgnoreCase("Bijuteria")
                    && lojas[i] instanceof Bijuteria) {

                contador++;

            } else if (tipoLoja.equalsIgnoreCase("Alimentacao")
                    && lojas[i] instanceof Alimentacao) {

                contador++;

            } else if ((tipoLoja.equalsIgnoreCase("Informatica")
                    || tipoLoja.equalsIgnoreCase("Informática"))
                    && lojas[i] instanceof Informatica) {

                contador++;
            }
        }
    }

    return contador;
}

    public Informatica lojaSeguroMaisCaro() {

        Informatica maiorSeguro = null;

        for (int i = 0; i < lojas.length; i++) {

            if (lojas[i] instanceof Informatica) {

                Informatica lojaAtual = (Informatica) lojas[i];

                if (maiorSeguro == null ||
                    lojaAtual.getSeguroEletronicos() >
                    maiorSeguro.getSeguroEletronicos()) {

                    maiorSeguro = lojaAtual;
                }
            }
        }

        return maiorSeguro;
    }

    @Override
    public String toString() {

        return "\nShopping: " + nome +
               "\nEndereço: " + endereco;
    }
}