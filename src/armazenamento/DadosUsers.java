package armazenamento;

import java.util.ArrayList;
import java.util.HashMap;

public class DadosUsers {

    public static nivelAcesso tipoUser;

    public DadosUsers(String nome, String email, String senha, String cpf, nivelAcesso user){
        getDataPessoa().put(email, new ArrayList<Object>());
        getDataPessoa().get(email).add(nome);
        getDataPessoa().get(email).add(senha);
        getDataPessoa().get(email).add(cpf);
        getDataPessoa().get(email).add(user);
    }

    public DadosUsers(){}

    public enum nivelAcesso {
        ROOT,
        USER
    }

    private static HashMap<String, ArrayList<Object>> dataPessoa = new HashMap<>();
    // key - Email | 0 - Nome | 1 - Senha | 2 - cpf | 3 - Nivel de Acesso (User ou Root)

    public static HashMap<String,ArrayList<Object>> getDataPessoa(){
        return dataPessoa;
    }

    public static void fichaUser(String email){
    // key - Email | 0 - Nome | 1 - Senha | 2 - cpf | 3 - Nivel de Acesso (User ou Root)

        // %-38.38s = ocupa sempre 38 caracteres (corta se passar), assim a borda da direita fica alinhada
        System.out.printf("""
            ╔══════════════════════════════════════════════════════════════════╗
            ║                 BIBLIOTECH  ·  DADOS DO USUÁRIO                  ║
            ╟──────────────────────────────────────────────────────────────────╢
            ║ ▸ DADOS PESSOAIS                                                 ║
            ║   Nome .................. %-38.38s                               ║
            ║   E-mail ................ %-38.38s                               ║
            ║   CPF ................... %-38.38s                               ║
            ║                                                                  ║
            ║ ▸ ACESSO                                                         ║
            ║   Senha ................. %-38.38s                               ║
            ║   Nível de acesso ....... %-38.38s                               ║
            ╟──────────────────────────────────────────────────────────────────╢
            ║ Confira seus dados. Se algo estiver errado, escolha alterar.     ║
            ╚══════════════════════════════════════════════════════════════════╝
            """,
            getDataPessoa().get(email).get(0),
            email,
            getDataPessoa().get(email).get(2),
            getDataPessoa().get(email).get(1),
            getDataPessoa().get(email).get(3));

                /* @@@@@@@@@@@@@@@@@@@@ Layout Original (caso precise) @@@@@@@@@@@@@@@@@@@@
                    ╔══════════════════════════════════════════════════════════════════╗
                    ║                 BIBLIOTECH  ·  FICHA DO USUÁRIO                  ║
                    ╟──────────────────────────────────────────────────────────────────╢
                    ║ ▸ DADOS PESSOAIS                                                 ║
                    ║   Nome .................. Ivan Rodrigues Ribeiro                 ║
                    ║   E-mail ................ ivan@email.com                         ║
                    ║   CPF ................... 123.456.789-10                         ║
                    ║                                                                  ║
                    ║ ▸ ACESSO                                                         ║
                    ║   Senha ................. *******                                ║
                    ║   Nível de acesso ....... USER                                   ║
                    ╟──────────────────────────────────────────────────────────────────╢
                    ║ Confira seus dados. Se algo estiver errado, escolha alterar.     ║
                    ╚══════════════════════════════════════════════════════════════════╝
                */
    }
}
