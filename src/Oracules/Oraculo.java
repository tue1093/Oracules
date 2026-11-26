package Oracules;

import java.util.Objects;

public class Oraculo {
    protected String tema;
    protected String info;
    protected int codigo;
    protected int imp;
    protected int popularidade;
    protected int[] usoIa;

    public Oraculo(String info, String tema, int codigo, int importancia, int[] usoIa){
        this.tema = tema;
        this.info = info;
        this.codigo = codigo;
        this.imp = 0;
        this.popularidade = 0;
        this.usoIa = new int[4];
    }
    public String getTema(){
        return this.tema;
    }
    public String getInfo(){
        return this.info;
    }
    public int getCodigo(){
        return this.codigo;
    }
    public int getImp(){
        return this.imp;
    }
    public int getPopularidade(){
        return this.popularidade;
    }
    public int[] getUsoIa(){
        return this.usoIa;
    }
    public void incrementaPopularidade(){
        this.popularidade += 1;
    }

    public int iv(){
        return 0;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Oraculo oraculo = (Oraculo) o;
        return codigo == oraculo.codigo;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(codigo);
    }
}
