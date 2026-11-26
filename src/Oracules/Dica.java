package Oracules;

public class Dica extends Oraculo {

    public Dica(String descricao, String tema, int codigo, int importancia, int[] usoIa){
        super(descricao,tema,codigo,importancia, usoIa);
    }

    @Override
    public String toString(){
        return "Dica: (" + super.tema + "): " + super.info;
    }
}
