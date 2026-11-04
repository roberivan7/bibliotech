package bibliotech.armazenamento;

import bibliotech.cadastro.Biblioteca;

import java.util.*;

public class DadosLivros {
    private static HashMap<String, ArrayList<String>> dataLivro = new HashMap<>();
    // key - Titulo | 0 - Autor | 1 - Genero | 2 - codigo | 3 - Ano | 4 - Quantidade

    public static HashMap<String, ArrayList<String>> getDataLivro(){return dataLivro;}

    public static void buscarLivro(String livro){
        for (String buscar: dataLivro.keySet()){
            if (livro.equals(buscar)){
            // Buscar por autor
                System.out.println("Autor: "+buscar);
                System.out.println("Título: "+dataLivro.get(buscar).get(0));
                System.out.println("Genero: "+dataLivro.get(buscar).get(1));
                System.out.println("Codigo: "+dataLivro.get(buscar).get(2));
                System.out.println("Ano: "+dataLivro.get(buscar).get(3));
                System.out.println("Quantidade: "+dataLivro.get(buscar).get(4));
                System.out.println("Status: "+(Integer.parseInt(dataLivro.get(buscar).get(4)) == 0 ? "Indisponível":"Disponível")+"\n"); // Aqui o valor do hashmap foi convertido de string para int, para conseguir fazer a operação lógica
                System.out.println(" ----------------- \n\n");
            }else if(dataLivro.get(buscar).contains(livro)){
            // Buscar por Genero, Codigo, Titulo e Ano
                System.out.println("Autor: "+buscar);
                System.out.println("Título: "+dataLivro.get(buscar).get(0));
                System.out.println("Genero: "+dataLivro.get(buscar).get(1));
                System.out.println("Codigo: "+dataLivro.get(buscar).get(2));
                System.out.println("Ano: "+dataLivro.get(buscar).get(3));
                System.out.println("Quantidade: "+dataLivro.get(buscar).get(4));
                System.out.println("Status: "+(Integer.parseInt(dataLivro.get(buscar).get(4)) == 0 ? "Indisponível":"Disponíve")+"\n"); // Aqui o valor do hashmap foi convertido de string para int, para conseguir fazer a operação lógica
                System.out.println(" ----------------- \n\n");
            }else{
                System.out.println("Livro não cadastrado !!!");
            }
        }
    }

    public static void livrosAcervo(){
        // Livro 1 - Dom Casmurro
        DadosLivros.getDataLivro().put("Dom Casmurro", new ArrayList<>());
        DadosLivros.getDataLivro().get("Dom Casmurro").add("Machado de Assis");
        DadosLivros.getDataLivro().get("Dom Casmurro").add(Biblioteca.Genero.ROMANCE.toString());
        DadosLivros.getDataLivro().get("Dom Casmurro").add("LIV001");
        DadosLivros.getDataLivro().get("Dom Casmurro").add("1899");
        DadosLivros.getDataLivro().get("Dom Casmurro").add("5");

        // Livro 2 - O Pequeno Príncipe
        DadosLivros.getDataLivro().put("O Pequeno Príncipe", new ArrayList<>());
        DadosLivros.getDataLivro().get("O Pequeno Príncipe").add("Antoine de Saint-Exupéry");
        DadosLivros.getDataLivro().get("O Pequeno Príncipe").add(Biblioteca.Genero.LITERATURA.toString());
        DadosLivros.getDataLivro().get("O Pequeno Príncipe").add("LIV002");
        DadosLivros.getDataLivro().get("O Pequeno Príncipe").add("1943");
        DadosLivros.getDataLivro().get("O Pequeno Príncipe").add("8");

        // Livro 3 - 1984
        DadosLivros.getDataLivro().put("1984", new ArrayList<>());
        DadosLivros.getDataLivro().get("1984").add("George Orwell");
        DadosLivros.getDataLivro().get("1984").add(Biblioteca.Genero.FICCAO.toString());
        DadosLivros.getDataLivro().get("1984").add("LIV003");
        DadosLivros.getDataLivro().get("1984").add("1949");
        DadosLivros.getDataLivro().get("1984").add("4");

        // Livro 4 - O Hobbit
        DadosLivros.getDataLivro().put("O Hobbit", new ArrayList<>());
        DadosLivros.getDataLivro().get("O Hobbit").add("J. R. R. Tolkien");
        DadosLivros.getDataLivro().get("O Hobbit").add(Biblioteca.Genero.FANTASIA.toString());
        DadosLivros.getDataLivro().get("O Hobbit").add("LIV004");
        DadosLivros.getDataLivro().get("O Hobbit").add("1937");
        DadosLivros.getDataLivro().get("O Hobbit").add("6");

        // Livro 5 - Código Limpo
        DadosLivros.getDataLivro().put("Código Limpo", new ArrayList<>());
        DadosLivros.getDataLivro().get("Código Limpo").add("Robert C. Martin");
        DadosLivros.getDataLivro().get("Código Limpo").add(Biblioteca.Genero.TECNOLOGIA.toString());
        DadosLivros.getDataLivro().get("Código Limpo").add("LIV005");
        DadosLivros.getDataLivro().get("Código Limpo").add("2008");
        DadosLivros.getDataLivro().get("Código Limpo").add("3");
    }
}