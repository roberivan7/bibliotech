package bibliotech.armazenamento;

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

}
