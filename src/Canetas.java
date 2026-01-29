// criar classe Canetas
public class Canetas {
    // cria atributo modelo (privado) - encapsulamento
    private String modelo;
    // crie atributo cor (privado) - encapsulamento
    private String cor;
    // crie atributo ponta (privado) - encapsulamento
    private float ponta;
    // crie atributo carga (privado) - encapsulamento
    private int carga;
    // crie atributo tampada (privado) - encapsulamento
    private boolean tampada = true; // a caneta ja vem tampada

    // get - > serve para mostrar o atributo 
    // set - > serve para alocar um valor ao atributo

    // setters (set)
    // public -> pode ser acessado fora da Classe
    // void -> não retorna nada , apenas aloca valor
    // setModelo -> estar setando no atributo (modelo) o valor do parametro da Função
    public void setModelo(String valor){this.modelo = valor;}
    public void setCor(String valor){this.cor = valor;}
    public void setPonta(float valor){this.ponta = valor;}
    public void setCarga(int valor){this.carga = valor;}

    // getters (get)
    // public -> pode ser acessado fora da Classe
    // String porque modelo é uma String e é retornada
    public String getModelo(){return this.modelo;}
    // String porque cor é uma String e é retornada
    public String getCor(){return this.cor;}
    // float porque ponta é um float e é retornada
    public float getPonta(){return this.ponta;}
    // int porque carga é um int e é retornada
    public int getCarga(){return this.carga;}
    // boolean porque tampada é um boolean e é retornada
    public boolean getTampada(){return this.tampada;}

    // métodos
    public void tampar(){this.tampada = true;}
    public void destampar(){this.tampada = false;}
    public void rabiscar(){if(this.tampada){System.out.println("Não se pode Rabiscar com a Caneta Tampada !!!");}else{System.out.println("Rasbicando...");}}
    public void status(){System.out.println("O Modelo: "+ this.modelo +"");System.out.println("A Cor: "+ this.cor +"");System.out.println("A Ponta:"+ this.ponta +"");System.out.println("A Carga:"+ this.carga +""); if(this.tampada){System.out.println("A Caneta está Tampada.");}else{System.out.println("A Caneta está Destampada.");}}
}
