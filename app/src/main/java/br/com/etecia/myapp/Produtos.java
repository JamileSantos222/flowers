package br.com.etecia.myapp;

public class Produtos {
    private String titulo;
    private int imagem;

    //construtor
public Produtos(String titulo, int imagem){
    this.titulo = titulo;
    this.imagem = imagem;
}
//getter and setter
    public String getTitulo(){
    return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setImagem(int imagem) {
        this.imagem = imagem;
    }
}
