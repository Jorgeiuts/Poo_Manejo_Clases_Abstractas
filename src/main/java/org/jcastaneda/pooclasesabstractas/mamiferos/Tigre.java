package org.jcastaneda.pooclasesabstractas.mamiferos;

public class Tigre extends Felino {

    private final String especieTigre;

    public Tigre(String habitat, float altura, float largo, float peso, String especieTigre, float tamanioGarras, int velocidad){
        super(habitat, altura, largo, peso, tamanioGarras, velocidad);
        this.especieTigre = especieTigre;
    }

    public String getEspecieTigre(){
        return especieTigre;
    }

    @Override
    public String comer() {
        return "El tigre " + especieTigre + " esta comiendo";
    }

    @Override
    public String dormir() {
        return "El tigre se encuentra durmiendo";
    }

    @Override
    public String correr() {
        return "El tigre corre a una velocidad de " + velocidad + " km/h";
    }

    @Override
    public String comunicarse() {
        return "El tigre " + especieTigre + " está rugiendo";
    }
    
}
