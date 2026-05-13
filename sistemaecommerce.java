import java.util.Scanner;

public class sistemaecommerce {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("======= BEM-VINDO À BURTAN STORE =======");

        System.out.print("Digite seu nome: ");
        String nomeCliente = scanner.nextLine();

        System.out.print("Digite seu e-mail: ");
        String emailCliente = scanner.nextLine();

        Cliente cliente = new Cliente(nomeCliente, emailCliente);

        Produto[] produtos = {
                new Produto("AirMax Tn1", 49.90),
                new ProdutoPromocional("AirMax Tn3", 99.00, 10),
                new Produto("AirForce One", 189.90),
                new ProdutoPromocional("Nike Dunk", 219.90, 15)
        };

        Carrinho carrinho = new Carrinho();

        int opcao = 0;

        do {
            System.out.println("\n================ BURTAN STORE ================");
            System.out.println("Cliente: " + cliente.getNome());
            System.out.println("1 - Ver produtos");
            System.out.println("2 - Comprar produto");
            System.out.println("3 - Ver carrinho");
            System.out.println("4 - Mais informações");
            System.out.println("5 - Finalizar compra");
            System.out.println("==============================================");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            switch (opcao) {

                case 1:
                    exibirProdutos(produtos);
                    break;

                case 2:
                    exibirProdutos(produtos);

                    System.out.print("\nDigite o número do produto que deseja comprar: ");
                    int escolha = scanner.nextInt();

                    if (escolha >= 1 && escolha <= produtos.length) {

                        System.out.print("Digite a quantidade: ");
                        int quantidade = scanner.nextInt();

                        if (quantidade > 0) {
                            Produto produtoEscolhido = produtos[escolha - 1];

                            carrinho.adicionarProduto(produtoEscolhido, quantidade);

                            System.out.println("\nProduto adicionado ao carrinho!");
                            System.out.println("Produto: " + produtoEscolhido.getNome());
                            System.out.println("Quantidade: " + quantidade);
                            System.out.printf("Total atual: R$ %.2f\n", carrinho.getTotalCompra());

                        } else {
                            System.out.println("Quantidade inválida!");
                        }

                    } else {
                        System.out.println("Produto inválido!");
                    }

                    break;

                case 3:
                    carrinho.exibirCarrinho();
                    break;

                case 4:
                    System.out.println("\n======= MAIS INFORMAÇÕES =======");
                    System.out.println("Créditos: ByLucca");
                    System.out.println("Somos uma empresa criada desde 2020.");
                    System.out.println("Trabalhamos com os melhores tênis do Brasil.");
                    System.out.println("Nosso objetivo é trazer qualidade, conforto e confiança para nossos clientes.");
                    break;

                case 5:
                    System.out.println("\nFinalizando sua compra...");

                    if (carrinho.getTotalCompra() > 0) {
                        carrinho.exibirCarrinho();

                        Pagamento pagamento = escolherPagamento(scanner);

                        if (pagamento != null) {
                            pagamento.pagar(carrinho.getTotalCompra());
                        } else {
                            System.out.println("Forma de pagamento inválida. Compra finalizada sem pagamento.");
                        }

                    } else {
                        System.out.println("Você não adicionou nenhum produto ao carrinho.");
                    }

                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
                    break;
            }

        } while (opcao != 5);

        System.out.println("\nObrigado por comprar conosco!");
        System.out.println("Burtan Store agradece!");

        scanner.close();
    }

    public static void exibirProdutos(Produto[] produtos) {
        System.out.println("\n==== LISTA DE PRODUTOS ====");

        for (int i = 0; i < produtos.length; i++) {
            System.out.print((i + 1) + " - ");
            produtos[i].exibirInformacoes();
        }
    }

    public static Pagamento escolherPagamento(Scanner scanner) {
        System.out.println("\n==== FORMAS DE PAGAMENTO ====");
        System.out.println("1 - Pix");
        System.out.println("2 - Cartão");
        System.out.println("3 - Dinheiro");
        System.out.print("Escolha a forma de pagamento: ");

        int opcaoPagamento = scanner.nextInt();

        if (opcaoPagamento == 1) {
            return new PagamentoPix();
        } else if (opcaoPagamento == 2) {
            return new PagamentoCartao();
        } else if (opcaoPagamento == 3) {
            return new PagamentoDinheiro();
        } else {
            return null;
        }
    }
}

class Cliente {

    private String nome;
    private String email;

    public Cliente(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }
}

class Produto {

    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public double calcularPrecoFinal() {
        return preco;
    }

    public void exibirInformacoes() {
        System.out.printf(nome + " - R$ %.2f\n", calcularPrecoFinal());
    }
}

class ProdutoPromocional extends Produto {

    private double desconto;

    public ProdutoPromocional(String nome, double preco, double desconto) {
        super(nome, preco);
        this.desconto = desconto;
    }

    @Override
    public double calcularPrecoFinal() {
        return getPreco() - (getPreco() * desconto / 100);
    }

    @Override
    public void exibirInformacoes() {
        System.out.printf(getNome() + " - R$ %.2f com %.0f%% de desconto\n", calcularPrecoFinal(), desconto);
    }
}

class Carrinho {

    private Produto[] produtos;
    private int[] quantidades;
    private int totalItens;

    public Carrinho() {
        produtos = new Produto[50];
        quantidades = new int[50];
        totalItens = 0;
    }

    public void adicionarProduto(Produto produto, int quantidade) {
        if (totalItens < produtos.length) {
            produtos[totalItens] = produto;
            quantidades[totalItens] = quantidade;
            totalItens++;
        } else {
            System.out.println("Carrinho cheio!");
        }
    }

    public double getTotalCompra() {
        double total = 0;

        for (int i = 0; i < totalItens; i++) {
            total += produtos[i].calcularPrecoFinal() * quantidades[i];
        }

        return total;
    }

    public void exibirCarrinho() {
        System.out.println("\n==== CARRINHO DE COMPRAS ====");

        if (totalItens == 0) {
            System.out.println("Seu carrinho está vazio.");
        } else {
            for (int i = 0; i < totalItens; i++) {
                double subtotal = produtos[i].calcularPrecoFinal() * quantidades[i];

                System.out.println("Produto: " + produtos[i].getNome());
                System.out.println("Quantidade: " + quantidades[i]);
                System.out.printf("Subtotal: R$ %.2f\n", subtotal);
                System.out.println("-----------------------------");
            }

            System.out.printf("TOTAL DA COMPRA: R$ %.2f\n", getTotalCompra());
        }
    }
}

class Pagamento {

    public void pagar(double valor) {
        System.out.printf("Pagamento realizado no valor de R$ %.2f\n", valor);
    }
}

class PagamentoPix extends Pagamento {

    @Override
    public void pagar(double valor) {
        double valorComDesconto = valor - (valor * 0.05);

        System.out.println("\nPagamento via Pix selecionado.");
        System.out.println("Você recebeu 5% de desconto.");
        System.out.printf("Valor final: R$ %.2f\n", valorComDesconto);
        System.out.println("Pagamento aprovado!");
    }
}

class PagamentoCartao extends Pagamento {

    @Override
    public void pagar(double valor) {
        System.out.println("\nPagamento via Cartão selecionado.");
        System.out.printf("Valor final: R$ %.2f\n", valor);
        System.out.println("Pagamento aprovado!");
    }
}

class PagamentoDinheiro extends Pagamento {

    @Override
    public void pagar(double valor) {
        System.out.println("\nPagamento em Dinheiro selecionado.");
        System.out.printf("Valor a pagar: R$ %.2f\n", valor);
        System.out.println("Compra finalizada!");
    }
}