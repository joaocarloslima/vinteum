package com.example;

public class Carta{
    private int numero;
    private Naipe naipe;

    public Carta(int numero, com.example.Naipe naipe) {
        this.numero = numero;
        Naipe = naipe;
    }

    public Strnig imagePath(){
        return "classic-cards/" + numero + naipe + ".png";
    }

    public int getNumero() {
        return numero;
    }



    public com.example.Naipe getNaipe() {
        return Naipe;
    }

}