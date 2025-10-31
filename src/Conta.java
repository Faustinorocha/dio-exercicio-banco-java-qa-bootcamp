public class Conta {

    private double limiteChequeEspecial;
    private double valorUsadoChequeEspecial = 0;
    private double saldoChequeEspecial = 0;
    private double saldoContaDinheiro = 0;


    public double getSaldoTotal() {
        return saldoContaDinheiro + saldoChequeEspecial;
    }


    public double getSaldoChequeEspecial() {
        return saldoChequeEspecial;
    }

    public double getSaldoContaDinheiro() {
        return this.saldoContaDinheiro;
    }

    public double getLimiteChequeEspecial() {
        return limiteChequeEspecial;
    }

    public boolean getValorUsadoChequeEspecial() {
        return valorUsadoChequeEspecial != 0 ;
    }

    public Conta() {

    }

    public void pagarBoleto(double valorBoleto) {
            if (valorBoleto <= 0) {
                System.out.println("O valor deve ser positivo");
                return;
            }
            double valorDisponivel = this.saldoContaDinheiro + this.saldoChequeEspecial;

            if (valorBoleto > valorDisponivel) {
                System.out.println("Saldo insuficiente");
                return;
            }

            System.out.println("O boleto no valor de R$" + valorBoleto + " autorizado pagamento.");

            if (valorBoleto <= saldoContaDinheiro) {

                saldoContaDinheiro -= valorBoleto;
            } else {
                double valorRestante = valorBoleto - this.saldoContaDinheiro;
                this.saldoContaDinheiro = 0;
                this.saldoChequeEspecial -= valorRestante;

                this.valorUsadoChequeEspecial += valorRestante;
            }
            System.out.println("Pagamento do boleto no valor de R$" + valorBoleto + " realizado com sucesso!");
            System.out.println("Saldo atual: R$" + saldoContaDinheiro);
            System.out.println("Cheque especial disponível: R$" + saldoChequeEspecial);
        }


    public Conta(double depositoInicial) {
        // verificando o valor do deposito, para definir o valor do cheque especial
        this.saldoContaDinheiro = depositoInicial;

        if (depositoInicial >= 100 && depositoInicial <= 500) {
            this.saldoChequeEspecial = 50;
        } else {
            this.saldoChequeEspecial = depositoInicial * 0.5;
        }

        this.limiteChequeEspecial = this.saldoChequeEspecial;

        System.out.println("Conta criada com sucesso!");
        System.out.println("Depósito inicial de R$" + depositoInicial);
        System.out.println("Cheque especial de R$" + this.saldoChequeEspecial);

    }

    public void sacar(double valorSaque) {
        if (valorSaque <= 0) {
            System.out.println("O valor deve ser positivo");
            return;
        }
        double valorDisponivel = this.saldoContaDinheiro + this.saldoChequeEspecial;

        if (valorSaque > valorDisponivel) {
            System.out.println("Saldo insuficiente");
            return;
        }

        System.out.println("O saque no valor de R$" + valorSaque + " autorizado.");

        if (valorSaque <= saldoContaDinheiro) {

            saldoContaDinheiro -= valorSaque;
        } else {
            double valorRestante = valorSaque - this.saldoContaDinheiro;
            this.saldoContaDinheiro = 0;
            this.saldoChequeEspecial -= valorRestante;

            valorUsadoChequeEspecial += valorRestante;
        }
        System.out.println("Saque de R$" + valorSaque + " realizado com sucesso!");
        System.out.println("Saldo atual: R$" + saldoContaDinheiro);
        System.out.println("Cheque especial disponível: R$" + saldoChequeEspecial);
    }

    public void depositar(double valorDeposito) {
        if (valorDeposito <= 0) {
            System.out.println("Valor não permitido");
            return;

        }



            if (valorUsadoChequeEspecial > 0) {
                double taxa = valorUsadoChequeEspecial * 0.2;
                System.out.println("Taxa de 20% sobre o uso do cheque especial: R$" + taxa);

                double limiteRestaurar = limiteChequeEspecial - saldoChequeEspecial;
                if (valorDeposito >= limiteRestaurar + taxa) {
                    saldoChequeEspecial = limiteChequeEspecial;
                    valorDeposito -= (limiteRestaurar + taxa);
                    valorUsadoChequeEspecial = 0;
                    System.out.println("Cheque especial totalmente restaurado e taxa cobrada.");
                } else {
                    double aplicadoNoCheque = Math.min(valorDeposito, limiteRestaurar);
                    saldoChequeEspecial += aplicadoNoCheque;
                    valorDeposito -= aplicadoNoCheque;

                    System.out.println("Depósito insuficiente para cobrir toda a taxa.");
                    return;
                }
            }

            saldoContaDinheiro += valorDeposito;

            System.out.println("Depósito realizado com sucesso!");
            System.out.println("Saldo em conta: R$" + saldoContaDinheiro);
            System.out.println("Cheque especial disponível: R$" + saldoChequeEspecial);
        }
    }

