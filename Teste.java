package br.com.fiap.banco.teste; /** Pacote no local banco.Teste porém precisa importar
 Atributos da classe Conta que está Private. Entao ele importa na mesma pasta banco.
mas com um diretório diferente */
import br.com.fiap.banco.Conta;
public class Teste {
    public static void main(String[] args) {
        Conta cc = new Conta();
        cc.depositar(50);
        cc.setAgencia(123);
        cc.setNumero(321);

        cc.depositar(100);
        System.out.println(cc.getSaldo());
        Conta poupanca = new Conta(111,222,1000);
        poupanca.retirar(50);
        System.out.println(poupanca.getSaldo());
    }
}
