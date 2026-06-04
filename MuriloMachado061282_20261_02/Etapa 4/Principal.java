import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Loja loja = null;
        Produto produto = null;

        int opcao;

        do {

            System.out.println("\n1 - Criar Loja");
            System.out.println("2 - Criar Produto");
            System.out.println("3 - Sair");

            opcao = input.nextInt();
            input.nextLine();

            switch (opcao) {

                case 1:

                    System.out.println("Nome da loja:");
                    String nomeLoja = input.nextLine();

                    System.out.println("Quantidade de funcionários:");
                    int qtdFunc = input.nextInt();

                    System.out.println("Salário base:");
                    double salario = input.nextDouble();
                    input.nextLine();

                    System.out.println("Rua:");
                    String rua = input.nextLine();

                    System.out.println("Cidade:");
                    String cidade = input.nextLine();

                    System.out.println("Estado:");
                    String estado = input.nextLine();

                    System.out.println("País:");
                    String pais = input.nextLine();

                    System.out.println("CEP:");
                    String cep = input.nextLine();

                    System.out.println("Número:");
                    String numero = input.nextLine();

                    System.out.println("Complemento:");
                    String complemento = input.nextLine();

                    Endereco endereco = new Endereco(
                            rua,
                            cidade,
                            estado,
                            pais,
                            cep,
                            numero,
                            complemento
                    );

                    System.out.println("Dia fundação:");
                    int dia = input.nextInt();

                    System.out.println("Mês fundação:");
                    int mes = input.nextInt();

                    System.out.println("Ano fundação:");
                    int ano = input.nextInt();

                    System.out.println("Quantidade máxima de produtos:");
                    int quantidadeProdutos = input.nextInt();
                    input.nextLine();

                    Data fundacao = new Data(
                            dia,
                            mes,
                            ano
                    );

                    loja = new Loja(
                            nomeLoja,
                            qtdFunc,
                            salario,
                            endereco,
                            fundacao,
                            quantidadeProdutos
                    );

                    break;

                case 2:

                    System.out.println("Nome do produto:");
                    String nomeProduto = input.nextLine();

                    System.out.println("Preço:");
                    double preco = input.nextDouble();

                    System.out.println("Dia validade:");
                    int diaVal = input.nextInt();

                    System.out.println("Mês validade:");
                    int mesVal = input.nextInt();

                    System.out.println("Ano validade:");
                    int anoVal = input.nextInt();

                    input.nextLine();

                    Data validade = new Data(
                            diaVal,
                            mesVal,
                            anoVal
                    );

                    produto = new Produto(
                            nomeProduto,
                            preco,
                            validade
                    );

                    break;

                case 3:

                    System.out.println("Saindo...");
                    break;

                default:

                    System.out.println("Opção inválida");
            }

        } while (opcao != 3);

        if (produto != null) {

            Data dataTeste = new Data(20, 10, 2023);

            if (produto.estaVencido(dataTeste)) {
                System.out.println("PRODUTO VENCIDO");
            } else {
                System.out.println("PRODUTO NÃO VENCIDO");
            }
        }

        if (loja != null) {
            System.out.println(loja);
        }

        input.close();
    }
}