import java.util.Scanner;

public class Main {
    public final static Scanner scan = new Scanner(System.in);
    public static Conta conta = new Conta();

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        do {
            menu();
            int opcao = scan.nextInt();
            switch (opcao) {
                case 1 -> criarConta();
                case 2 -> consultarSaldoDinheiro();
                case 3 -> consultarSaldoChequeEspecial();
                case 4 -> depositarDinheiro();
                case 5 -> efetuarSaque();
                case 6 -> pagarBoleto();
                case 7 -> verificarUsoChequeEspcial();

            }
        } while(true);
    }

    private static void verificarUsoChequeEspcial() {
        boolean usandoCheque = conta.getValorUsadoChequeEspecial();
        if(usandoCheque == true) {
            System.out.println("usando cheque especial");
        } else {
            System.out.println("O cheque especial não está sendo usado");
        }
    }

    private static void pagarBoleto() {
        System.out.println("digite o valor do boleto");
        double valorBoleto = scan.nextDouble();
        conta.pagarBoleto(valorBoleto);

    }

    private static void depositarDinheiro() {
        System.out.println("Digite a quantia a ser depositada");
        double valorDeposito = scan.nextDouble();
        conta.depositar(valorDeposito);
    }

    private static void efetuarSaque() {
        System.out.println("Qual o valor do saque?");
        double valorSaque = scan.nextDouble();
        conta.sacar(valorSaque);
    }

    public static void criarConta() {
        System.out.println("***Criando conta***");
        System.out.println("Qual o valor do primeiro deposito?");
        double depositoInicial = scan.nextDouble();
        conta = new Conta(depositoInicial);

    }

    public static void depositarValor(){
       double deposito = scan.nextDouble();
       conta.depositar(deposito);
    }

    public static void consultarSaldoDinheiro(){
        double saldoDinheiro = conta.getSaldoContaDinheiro();
        double saldoTotal = conta.getSaldoTotal();
        System.out.println("O valor em dinheiro é R$" + saldoDinheiro + " valor disponível R$" + saldoTotal);
    }
    public static void consultarSaldoChequeEspecial(){

        double saldoCheque = conta.getSaldoChequeEspecial();
        double saldoTotal = conta.getSaldoTotal();
        double limiteCheque = conta.getLimiteChequeEspecial();
        System.out.println("O valor do cheque especial é R$" + saldoCheque + " valor disponível R$" + saldoTotal);
        System.out.println("Seu limite do cheque especial é R$" + limiteCheque);
    }
    public static void menu(){
        String menu = """
                ============Escolha uma das opções============
                1 - Criar Conta
                2 - Consultar Saldo
                3 - Consultar Cheque Especial
                4 - Depositar Dinheiro
                5 - Sacar Dinheiro
                6 - Pagar Boleto
                7 - Verificar uso do Cheque Especial
                0 - Sair
                ==============================================
                """;
        System.out.println(menu);
    }
}
