import java.io.IOException;
import java.util.Scanner;

public class principal {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite Um Numero CEP :");
        var cep = sc.nextLine();

        ConsultaCep consultaCep = new ConsultaCep();
        try {
            Endereco novoEndereco = consultaCep.buscaeEndereco(cep);
            System.out.println(novoEndereco);
            GeradorDeArquirvo geradorDeArquirvo = new GeradorDeArquirvo();
            geradorDeArquirvo.salvarJson(novoEndereco);
        }catch (RuntimeException | IOException e){
            System.out.println(e.getMessage());
            System.out.println("Finalizando  a aplicação");
        }
    }
}

