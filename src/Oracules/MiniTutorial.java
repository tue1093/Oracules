package Oracules;

public class MiniTutorial extends Oraculo {
    private int nivelComplexidade;

    public MiniTutorial(String url,String tema,int nivelComplexidade,int codigo,int importancia, int[] usoIa){
        super(url,tema,codigo,importancia,usoIa);
        this.nivelComplexidade = nivelComplexidade;
    }

    @Override
    public String toString(){
        return "Mini-tutorial (" + super.tema + "): " + super.info;
    }

}
