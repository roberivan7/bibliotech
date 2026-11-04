package bibliotech;
import bibliotech.armazenamento.DadosLivros;
import bibliotech.armazenamento.DadosUsers;
import bibliotech.menu.*;
import bibliotech.cadastro.*;
import bibliotech.validator.*;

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
