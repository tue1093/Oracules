package Oracules;

import java.util.HashMap;

public class Oracules {

    HashMap<Integer,Oraculo> oraculos = new HashMap<>();

    public void cadastrarDica(String descricao, String tema, int codigo, int importancia, int[] usoIa){
        Oraculo dicaNovo = new Dica(descricao,tema,codigo,importancia,usoIa);

        if (!oraculos.containsKey(codigo)) {
            oraculos.put(codigo, dicaNovo);
        }
    }

    public void cadastrarMiniTutorial(String url, String tema, int nivelComplexidade, int codigo, int importancia, int[] usoIa){
        Oraculo minitutorialNovo = new MiniTutorial(url,tema,nivelComplexidade,codigo,importancia,usoIa);

        if (!oraculos.containsKey(codigo)) {
            oraculos.put(codigo, minitutorialNovo);
        }
    }

    public void cadastrarRelato(String depoimento,String nomeAutora,int idadeAutora,String naturalidadeAutora, String tema, int codigo, int importancia, int[] usoIa){
        Oraculo relatoNovo = new Relato(depoimento,nomeAutora,idadeAutora,naturalidadeAutora,tema,codigo,importancia,usoIa);

        if (!oraculos.containsKey(codigo)) {
            oraculos.put(codigo, relatoNovo);
        }
    }

    public String listarOraculo(int codigo) {
        Oraculo o = oraculos.get(codigo);
        return o.toString();
    }
}
