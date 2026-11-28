package bibliotech.cadastro;

import java.util.*;
import bibliotech.armazenamento.*;
import bibliotech.validator.*;

public class CadUsuario extends Cadastrar{

    DadosUsers root = new DadosUsers(
            "Roberivan",
            "admin@bibliotech.com",
            "@Admin321",
            "12345678910",
            DadosUsers.nivelAcesso.ROOT

    );

    DadosUsers user = new DadosUsers(
            "Ivan Rodrigues Ribeiro",
            "ivan@email.com",
            "ivan123",
            "12345678910",
            DadosUsers.nivelAcesso.USER
    );

    private static String emailUsuario;
    // Esse atributo permitirá conhecer qual usuario está ativo.

    @Override
    public void add() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Para darmos seguimento precisamos do seus dados pessoais\n\nInforme seu nome:");
        String nome = sc.nextLine();

        System.out.println("Qual é a seu email:");
        String email = sc.next();
        if (DadosUsers.getDataPessoa().containsKey(email)){
            System.out.println("Esse email já está cadastro no nosso sitema, tente fazer o login.");
            Autenticator.autenticacao();
            return;
        }
        emailUsuario = email; //Essa variavel representará o usuario ativo no sistema

        System.out.println("Informe seu CPF: \n\nObs: não insira traço (-) nem ponto (.)");
        String cpf = sc.next();

        System.out.println("""
                    \n\nAgora para terminar o seu cadastro preciso que crie um
                    senha para o seu login, pois o sistema irá armazenar
                    seu dados, e caso precise editar alguma informação pelo
                    seu login e senha, você consegue fazer essas 
                    modificações no sistema.
                    \n""");
        String senha;

        // Verificação de senha.
        while (true){

            senha = sc.next();
            System.out.println("informe sua nova senha:\nObs: Senha deve esta exatamento igual da etapa anterior.");
            String confirmSenha = sc.next();
            if (senha.equals(confirmSenha)){
                System.out.println("Senha criada com Sucesso !!!");
                break;
            }else{
                System.out.println("As senhas não se coincidem, tente novamente !!!");
            }
        }
        DadosUsers.getDataPessoa().put(email, new ArrayList<Object>());
        DadosUsers.getDataPessoa().get(email).add(nome);
        DadosUsers.getDataPessoa().get(email).add(senha); // tipo primitivo é char.
        DadosUsers.getDataPessoa().get(email).add(cpf);
        DadosUsers.getDataPessoa().get(email).add(DadosUsers.nivelAcesso.USER);

        System.out.println("Usuário "+nome+", foi criado com sucesso !!!");
    }

    @Override
    public void remover(){
        Scanner sc = new Scanner(System.in);
        System.out.print("""
                Você tem certeza que deseja excluir o seu usuário do sistema !!!
                [y] - Sim
                [n] - Não
                :
                """);
        String escolha = sc.next().toLowerCase();

        if (escolha.equals("y")){
            DadosUsers.getDataPessoa().remove(emailUsuario);
            emailUsuario = ""; // apagando usuario ativo
            System.out.println("Seu perfil foi excluído com sucesso !!!");
        } else if (escolha.equals("n")) {
            System.out.println("Opção cancelado");
        }else {
            System.out.println("Opção Invalida !!!");
            System.out.println("Tente novamente !!!");
            remover();
        }
    }

    public static void setEmailUsuario(String novoEmailUsuario) {
        emailUsuario = novoEmailUsuario;
    }

    public static String getEmailUsuario() {
        return emailUsuario;
    }
}