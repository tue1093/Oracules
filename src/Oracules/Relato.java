package Oracules;

public class Relato extends Oraculo {
    private String nomeAutora;
    private String naturalidadeAutora;
    private int idadeAutora;


    public Relato(String depoimento,String nomeAutora, int idadeAutora, String naturalidadeAutora, String tema,int codigo, int importancia,int[] usoIa){
        super(depoimento,tema,codigo,importancia,usoIa);
        this.nomeAutora = nomeAutora;
        this.naturalidadeAutora = naturalidadeAutora;
        this.idadeAutora = idadeAutora;
    }

    @Override
    public String toString(){
        return "Relato: (" + super.tema + "): " + super.info  + "(" + this.nomeAutora + this.idadeAutora + ")"  ;
    }
}
