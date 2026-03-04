package br.com.fiap.bancofiap.model;

public class Conta {
    public String numero;
    public String agencia;
    private String titular;
    private double saldo;
    public String tipo;

    public Conta(String titular){
        this.titular = titular;
    }

    public Conta(String numero, String agencia, String titular, double saldo){
        this.numero = numero;
        this.agencia = agencia;
        this.titular = titular;
        this.saldo = saldo;
    }

    public void setTitular(String titular){
        this.titular = titular;
    }

    public String getTitular(){
        return this.titular;
    }

    public void depositar(double valor){

        if (valor < 0)
        {
            System.out.println("O valor a ser depositado deve ser maior do que zero!");
        }
        else
        {
            saldo = saldo + valor;
        }

    }

    public double getSaldo(){
        return this.saldo;
    }

    public void detalhar(){
        System.out.println("------------------");
        System.out.println("Conta detalhada");
        System.out.println("------------------");
        System.out.println("Numero da conta: " + numero);
        System.out.println("Agencia da conta: " + agencia);
        System.out.println("Titular da conta: " + titular);
        System.out.println("Saldo da conta: " + saldo);
        System.out.println("Tipo da conta: " + tipo);
        System.out.println("===========================================");
        System.out.println();
    }

}
