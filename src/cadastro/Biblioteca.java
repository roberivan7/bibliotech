package cadastro;

import armazenamento.DadosLivros;
import armazenamento.DadosUsers;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import validator.Autenticator;

public class Biblioteca extends Cadastrar {

    public enum statusLivro {
        INDISPONIVEL,
        DISPONIVEL,
    }

    public enum Genero {
        TECNOLOGIA,
        POESIA,
        ROMANCE,
        FILOSOFIA,
        HISTORIA,
        BIOGRAFIA,
        DRAMA,
        SUSPENSE,
        MANGA,
        LITERATURA,
        FICCAO,
        FANTASIA
    }

    public static void acervo(){
        Scanner sc = new Scanner(System.in);
        Biblioteca bio = new Biblioteca();
        if(DadosLivros.getDataLivro().isEmpty()){
            System.out.println("@@@ Nenhum Livro adicionado @@@");
            if (DadosUsers.getDataPessoa().get(CadUsuario.getEmailUsuario()).get(3).equals(DadosUsers.nivelAcesso.ROOT)){ // Essa verificação o sistena verificará se o usuario é admin para mostrar a opção para o usuario.
                System.out.println("""
                        Voce deseja adicionar um livro ?
                        [1] - Sim
                        [2] - Não
                        """);
                int choice = sc.nextInt();
                if (choice==1) bio.add();
                else if (choice == 2) System.out.println("Até a proxima !!!");
                else {
                    System.out.println("Valor invalidado, tente Novamente !!!");
                    acervo();
                }
            }else {
                System.out.println("!!!! Volte Mais Tarde !!!!");
            }
        }else {
            String formato = "%-4s | %-22s | %-28s | %-12s | %-8s | %-5s | %-10s | %-12s%n";

            System.out.printf(formato, "ID", "Título", "Autor", "Gênero", "Código", "Ano", "Quantidade", "Status");
            System.out.println("-".repeat(120));
            ArrayList<String> nameBook = new ArrayList<>();
            Spliterator<String> nomesDados = DadosLivros.getDataLivro().keySet().spliterator();
            nomesDados.forEachRemaining(nomes -> {nameBook.add(nomes);});
            for (int i = 0; i < DadosLivros.getDataLivro().size(); i++) {
                System.out.printf(formato,i,nameBook.get(i),DadosLivros.getDataLivro().get(nameBook.get(i)).getFirst(),DadosLivros.getDataLivro().get(nameBook.get(i)).get(1),DadosLivros.getDataLivro().get(nameBook.get(i)).get(2),DadosLivros.getDataLivro().get(nameBook.get(i)).get(3),DadosLivros.getDataLivro().get(nameBook.get(i)).get(4),Integer.parseInt(DadosLivros.getDataLivro().get(nameBook.get(i)).get(4)) == 0 ? "Indisponível":"Disponível");
            }

            if(Autenticator.nivelAcesso(CadUsuario.getEmailUsuario()).equals("USER")){
                System.out.println("""
                                      
                        --------- Solicitar Empretismo ---------
                        [y] - Sim
                        [n] - Não
                        ----------------------------------------
                        
                        """);
            }
            String choice = sc.next().toLowerCase();

            if (choice.equals("y")) emprestimo();
            else if (choice.equals("n")) System.out.println("Acervo Finalizado !!!");
            else System.out.println("Opção não reconhecida !!!");
        }
    }

    @Override
    public void add(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Informe o Título do Livro: ");
        String nomeLivro = sc.nextLine();
        System.out.print("Informe o nome do Autor: ");
        String autor = sc.nextLine();
        Genero genero = null;
        while(true){
            System.out.println("""
                    Informe o digito do genero abaixo:
                    [1] - TECNOLOGIA,
                    [2] - POESIA
                    [3] - ROMANCE
                    [4] - FILOSOFIA
                    [5] - HISTORIA
                    [6] - BIOGRAFIA
                    [7] - DRAMA
                    [8] - SUSPENSE
                    [9] - MANGA
                    [10] - LITERATURA
                    [11] - FICCAO
                    [12] - FANTASIA
            """);
            int escolha = sc.nextInt();
            switch (escolha){
                case 1 -> genero = Genero.TECNOLOGIA;
                case 2 -> genero = Genero.POESIA;
                case 3 -> genero = Genero.ROMANCE;
                case 4 -> genero = Genero.FILOSOFIA;
                case 5 -> genero = Genero.HISTORIA;
                case 6 -> genero = Genero.BIOGRAFIA;
                case 7 -> genero = Genero.DRAMA;
                case 8 -> genero = Genero.SUSPENSE;
                case 9 -> genero = Genero.MANGA;
                case 10 -> genero = Genero.LITERATURA;
                case 11 -> genero = Genero.FICCAO;
                case 12 -> genero = Genero.FANTASIA;
                default -> System.out.println("Informe um valor valido");
            }
            if(genero != null) break; // verificação de quebra do while
        }
        System.out.print("Informe o Codigo: ");
        String codigo = sc.next();
        System.out.print("Informe o Ano: "); // A devolutiva desse print deve ser um data mesmo, depois foco nisso
        String ano = sc.next();
        System.out.print("Informe a quantidade: "); // A devolutiva desse print deve ser um data mesmo, depois foco nisso
        String quantidade = sc.next(); // ira receber String por conta do arraylist ira receber String no Dados Livros

        DadosLivros.getDataLivro().put(nomeLivro, new ArrayList<>());
        DadosLivros.getDataLivro().get(nomeLivro).add(autor);
        DadosLivros.getDataLivro().get(nomeLivro).add(genero.toString());
        DadosLivros.getDataLivro().get(nomeLivro).add(codigo.toUpperCase());
        DadosLivros.getDataLivro().get(nomeLivro).add(ano);
        DadosLivros.getDataLivro().get(nomeLivro).add(quantidade);
        
        System.out.println("\n\nLivro Adicionado com Sucesso !!!\n\n");
    }

    @Override
    public void remover() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe o codigo do livro para a exclusão:");
        acervo();
        String codigo = sc.next().toUpperCase();
        for (String buscar : DadosLivros.getDataLivro().keySet()) {
            if (DadosLivros.getDataLivro().get(buscar).get(2).equals(codigo)){
                System.out.printf("""
                Você realmente deseja excluir o livro: %s ?
                Você tem certeza que deseja excluir o seu usuário do sistema !!!
                [y] - Sim
                [n] - Não
                :
                """,buscar);
                String opcao = sc.next();
                if (opcao.equals("y")){
                    DadosLivros.getDataLivro().remove(buscar);
                    System.out.println("Livro removido com sucesso !!!");
                }else if (opcao.equals("n")){
                    System.out.println("Opção cancelada");
                }else{
                    System.out.println("Informação Invalida, Tente Novamente !!!!");
                    remover();
                }
                break;
            }
        }
    }

    @Override
    public void editar() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Qual livro deseja editar:\n");
        Biblioteca.acervo();
        System.out.println("\nInforme o código do livro que deseja editar:");
        String codigo = sc.next().toUpperCase();
        System.out.println("  Dados do livro atual: \n\nTitulo  |    Autor    |   Gênero     |   Codigo   |  ano  | Quantidade");
        for (String buscar : DadosLivros.getDataLivro().keySet()) {
            if (DadosLivros.getDataLivro().get(buscar).get(2).equals(codigo)) {
                for (int i = 0; i < DadosLivros.getDataLivro().get(buscar).size(); i++) {
                    System.out.printf(" %s  |    %s |     %s    |   %s     |   %s   |  %s%n",buscar,DadosLivros.getDataLivro().get(buscar).getFirst(), DadosLivros.getDataLivro().get(buscar).get(1),DadosLivros.getDataLivro().get(buscar).get(2),DadosLivros.getDataLivro().get(buscar).get(3),DadosLivros.getDataLivro().get(buscar).get(4));
                }
                System.out.println("""
                        O que voce deseja alterar nos dados do livro:
                        [t] - Titulo
                        [a] - Autor
                        [g] - Genero
                        [y] - Ano
                        [q] - Quantidade
                        """);
                String escolha = sc.next();

                switch (escolha) {
                    case "t" -> {
                        System.out.println("Informe um novo Titulo:");
                        String novoTitulo = sc.next();
                        DadosLivros.getDataLivro().put(novoTitulo, DadosLivros.getDataLivro().remove(buscar));
                        System.out.println("Titulo alterado com sucesso !!!");
                    }
                    case "a" -> {
                        System.out.println("Informe um novo(a) Autor(a):");
                        DadosLivros.getDataLivro().get(buscar).set(0, sc.next());
                        System.out.println("Nome do Autor alterado com sucesso !!!");
                    }
                    case "g" -> {
                        System.out.println("Informe um novo Genêro:");
                        DadosLivros.getDataLivro().get(buscar).set(1, sc.next());
                        System.out.println("Gênero alterado com sucesso !!!");
                    }
                    case "y" -> {
                        System.out.println("Informe um novo Ano:");
                        DadosLivros.getDataLivro().get(buscar).set(3, sc.next());
                        System.out.println("Ano alterado com sucesso !!!");
                    }
                    case "q" -> {
                        System.out.println("Informe uma nova Quantidade:");
                        DadosLivros.getDataLivro().get(buscar).set(4, sc.next());
                        System.out.println("Quantidade alterada com sucesso !!!");
                    }
                    default -> {
                        System.out.println("Digito desconhecido, tente novamente");
                        editar();
                    }
                }

                System.out.println("""
                        Voce desejar alterar mais algum dado ?
                        [s] - Sim
                        [n] - Não
                        """);
                String resp = sc.next();
                if(resp.equalsIgnoreCase("s")) editar();
                else if(resp.equalsIgnoreCase("n")) return;
                else System.out.println("Digito não reconhecido, tente novamente mais tarde.");
            }
        }
    }

    public static void emprestimo(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe o codigo do livro para emprestimo:");
        String codigo = sc.next();

        int tentativa = 1;
        for(String buscar : DadosLivros.getDataLivro().keySet()){
            if(Integer.parseInt(DadosLivros.getDataLivro().get(buscar).get(4)) >= 1){
                if(DadosLivros.getDataLivro().get(buscar).get(2).equals(codigo)) {
                    int qtd = Integer.parseInt(DadosLivros.getDataLivro().get(buscar).get(4))-1;
                    DadosLivros.getDataLivro().get(buscar).set(4,String.valueOf(qtd)); // novo valor sendo alterado no indice da quantidade
                    System.out.printf("""
                            ==================================================
                                             RECIBO DE EMPRÉSTIMO
                                                BIBLIOTECH
                            ==================================================
                            
                            Aluno: %s
                            Data do empréstimo: %s
                            
                            --------------------------------------------------
                            DADOS DO LIVRO
                            --------------------------------------------------
                            
                            Livro  : %s
                            Autor  : %s
                            Gênero : %s
                            
                            --------------------------------------------------
                            STATUS DO EMPRÉSTIMO
                            --------------------------------------------------
                            
                            Livro emprestado com sucesso!
                            
                            Data prevista para devolução: %s
                            
                            ==================================================
                                    Obrigado por utilizar a Bibliotech!
                            ==================================================
                            """,
                            DadosUsers.getDataPessoa().get(CadUsuario.getEmailUsuario()).getFirst(),
                            LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy - HH:mm")),
                            buscar,
                            DadosLivros.getDataLivro().get(buscar).get(0),
                            DadosLivros.getDataLivro().get(buscar).get(1),
                            LocalDate.now().plusDays(7).format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
                    break;
                } else if (tentativa == DadosLivros.getDataLivro().size()) {
                    System.out.println("""
                            Livro inexistente no acervo  !!!
                            
                            Deseja inserir outro codigo ?
                            [y] - Sim
                            [n] - Não
                            """);
                    if (sc.next().equals("y")) {
                        emprestimo();
                        break;
                    }else break;
                }else {tentativa++;}
            }else if (Integer.parseInt(DadosLivros.getDataLivro().get(buscar).get(4)) == 0 && DadosLivros.getDataLivro().get(buscar).get(2).equals(codigo)) {
                System.out.printf("""
                        O livro: %s - não está disponivel para emprestimo.
                        
                        Deseja inserir outro codigo ?
                        [y] - Sim
                        [n] - Não
                        
                        """,buscar);
                if (sc.next().equals("y")) emprestimo();
                else break;
            }else {
                System.out.println("Livro");
            }
        }
    }

    public static void fichaTecnica(String titulo){
    // key - Titulo | 0 - Autor | 1 - Genero | 2 - codigo | 3 - Ano | 4 - Quantidade

        System.out.printf("""
            ╔══════════════════════════════════════════════════════════════════╗
            ║                 BIBLIOTECH  ·  DETALHES DO LIVRO                 ║
            ╟──────────────────────────────────────────────────────────────────╢
            ║   %-40.40s                                                          ║
            ║   %-38.38s                                                          ║
            ║   [ %-10s ]                                                      ║
            ║                                                                  ║                                                                  ║
            ║ ▸ INFORMAÇÕES                                                    ║
            ║   ISBN .................. %-6s                                   ║
            ║   Ano ................... %-4s                                   ║
            ║   Quantidade ............ %-4s                                   ║
            ║                                                                  ║
            ║ ▸ DISPONIBILIDADE                                                ║
            ║   ● %-40s NO MOMENTO                                             ║
            ║                                                                  ║
            ╟──────────────────────────────────────────────────────────────────╢
            ║ Reservas e empréstimos: somente com o statu disponivel.          ║
            ╚══════════════════════════════════════════════════════════════════╝
                """,
                titulo,
                DadosLivros.getDataLivro().get(titulo).get(0),
                DadosLivros.getDataLivro().get(titulo).get(1),
                DadosLivros.getDataLivro().get(titulo).get(2),
                DadosLivros.getDataLivro().get(titulo).get(3),
                DadosLivros.getDataLivro().get(titulo).get(4),
                Integer.parseInt(DadosLivros.getDataLivro().get(titulo).get(4)) == 0 ? "Indisponível":"Disponível");

                /* @@@@@@@@@@@@@@@@@@@@ Layout Original (caso precise) @@@@@@@@@@@@@@@@@@@@
                    ╔══════════════════════════════════════════════════════════════════╗
                    ║                 BIBLIOTECH  ·  DETALHES DO LIVRO                 ║
                    ╟──────────────────────────────────────────────────────────────────╢
                    ║ JAVA: COMO PROGRAMAR                                             ║
                    ║ Paul Deitel e Harvey Deitel                                      ║
                    ║ [ Tecnologia ]                                                   ║
                    ║                                                                  ║
                    ║ ▸ INTRODUÇÃO                                                     ║
                    ║   Livro completo para aprender Java do básico à orientação a     ║
                    ║   objetos, com exemplos práticos e exercícios.                   ║
                    ║                                                                  ║
                    ║ ▸ INFORMAÇÕES                                                    ║
                    ║   ISBN .................. 978-8543004792                         ║
                    ║   Editora ............... Pearson                                ║
                    ║   Ano ................... 2016                                   ║
                    ║   Exemplares ............ 3 no acervo                            ║
                    ║                                                                  ║
                    ║ ▸ DISPONIBILIDADE                                                ║
                    ║   ● INDISPONÍVEL NO MOMENTO                                      ║
                    ║   Exemplares livres ..... 0 de 3                                 ║
                    ║   Previsão de retorno ... 01/12/2026                             ║
                    ╟──────────────────────────────────────────────────────────────────╢
                    ║ Reservas e empréstimos: somente com o bibliotecário.             ║
                    ╚══════════════════════════════════════════════════════════════════╝
                */
    }
}