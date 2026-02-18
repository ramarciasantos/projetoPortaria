import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //NOME DA CLASSE +VARIAVEL(EU CRIO O NOME)= NEW E O CONSTRUTOR EOS PARAMETROS
        //DO CONTRUTOR(NOME,IDADE...
            Scanner teclado = new Scanner(System.in);
            IO.println("Quem esta na portaria? ");
            String resposta = teclado.nextLine();
            IO.println("QUAL SUA IDADE? ");
            int idade = teclado.nextInt();
            Portaria minhaAutorizacao = new Portaria("", idade);

            //PARA COMPLETAR E A VARIAVEL(QUE EU CRIEI O NOME (.) O METODO QUE E AUTORIZAR COM PARAMETRO
        //VAZIO

             minhaAutorizacao.autorizar();
                minhaAutorizacao.getnome();
                minhaAutorizacao.getidade();
                minhaAutorizacao.setnome(resposta);
                minhaAutorizacao.setidade(idade);
                IO.println(minhaAutorizacao);
    }

}