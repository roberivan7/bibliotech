import armazenamento.DadosLivros;
import armazenamento.DadosUsers;
import menu.*;
import cadastro.*;
import validator.*;

public class App {
    public static void main(String[] args) {
        DadosLivros.livrosAcervo();
        System.out.println("""
                ██████  ██ ██████  ██      ██  ██████  ████████ ███████  ██████ ██   ██\s
                ██   ██ ██ ██   ██ ██      ██ ██    ██    ██    ██      ██      ██   ██\s
                ██████  ██ ██████  ██      ██ ██    ██    ██    █████   ██      ███████\s
                ██   ██ ██ ██   ██ ██      ██ ██    ██    ██    ██      ██      ██   ██\s
                ██████  ██ ██████  ███████ ██  ██████     ██    ███████  ██████ ██   ██\s
                """);

        try{
            Autenticator.autenticacao();
            Autenticator.nivelAcesso(CadUsuario.getEmailUsuario());
            Menu.menuPrincipal();
        }catch(NullPointerException e){
            System.out.println("Tchau até a próxima !!!");
        }
    }
}
