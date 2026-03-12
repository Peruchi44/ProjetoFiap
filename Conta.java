package br.com.fiap.banco;// atribuindo comentários para identificar melhor toda a classe

/**
 * Classe que abstrai uma Conta Bancária
 * @author fernando
 * @version 1.0
 */
public class Conta {
    // atributos da classe
    /**
     * Número da Conta
     */
    private int numero;
    /**
     * Número da agência
     */
    private int agencia;
    /**
     * Saldo da Conta
     */
    private double saldo;

    /*construtores
    * da classe Conta*/
    public Conta(){
    }
    public Conta(int numero, int agencia, double saldo){
       this.setNumero(numero);
       this.setAgencia(agencia);
       this.setSaldo(saldo);
    }

    /**
     * Deposita um valor ao saldo da conta
     * @param valor Valor a ser depositado
     */

    public void depositar(double valor){
        saldo = saldo + valor;
    }

    /**
     * Retira um valor do saldo da conta
     * @param valor Valor a ser retirado
     */

    public void retirar(double valor){
        saldo = saldo - valor;
    }

    public int getNumero(){
        return numero;
    }

    public void setNumero(int numero){
        this.numero = numero;
    }

    public int getAgencia(){
        return agencia;
    }

    public void setAgencia(int agencia){
        this.agencia = agencia;
    }

    public double getSaldo(){
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
}

