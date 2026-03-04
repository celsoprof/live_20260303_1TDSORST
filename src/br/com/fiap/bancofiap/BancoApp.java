package br.com.fiap.bancofiap;

import br.com.fiap.bancofiap.model.Conta;

public class BancoApp {
    public static void main(String[] args) {
        System.out.println("Iniciando a aplicação...");

        // Criar uma conta
        Conta conta = new Conta("Maria da Silva");
        //conta.setTitular("Maria da Silva");
        conta.agencia = "14";
        conta.numero = "111-1";
        conta.tipo = "Poupança";
        conta.depositar(-100);
        conta.detalhar();

        // Criar outra conta
        Conta conta2 = new Conta("Pedro da Silva");
        //conta2.setTitular("Pedro da Silva");
        conta2.agencia = "14";
        conta2.numero = "222-2";
        conta2.tipo = "Salário";
        conta2.depositar(200);
        conta2.detalhar();

        System.out.println("Atualizando os dados...");
        conta.depositar(300);
        System.out.println(conta.getTitular());

        // Calcular 5% do saldo
        double juros = conta.getSaldo() * 5 / 100;
        System.out.println("Saldo atual: " + conta.getSaldo());
        System.out.println("Juros do investimento de 5%: " + juros);

        conta.detalhar();

        System.out.println("Finalizando a aplicação...");

        Conta conta3 = new Conta("Ana Maria");
        conta3.detalhar();

        Conta conta4 = new Conta("333-3", "23", "Roberta Miranda", 2000);
        conta4.detalhar();
    }
}
