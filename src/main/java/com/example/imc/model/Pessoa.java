package com.example.imc.model;

import javafx.beans.property.*;

public class Pessoa {
    private final StringProperty nome;
    private final DoubleProperty altura;
    private final DoubleProperty peso;
    private final DoubleProperty imc;
    private final StringProperty classificacao;

    public Pessoa(String nome, double altura, double peso) {
        this.nome = new SimpleStringProperty(nome);
        this.altura = new SimpleDoubleProperty(altura);
        this.peso = new SimpleDoubleProperty(peso);
        double valorImc = calcularIMC(peso, altura);
        this.imc = new SimpleDoubleProperty(valorImc);
        this.classificacao = new SimpleStringProperty(classificar(valorImc));
    }

    private double calcularIMC(double p, double a) {
        return p / (a * a);
    }

    private String classificar(double imc) {
        if (imc < 18.5) return "Abaixo do Peso";
        if (imc < 25.0) return "Peso Normal";
        if (imc < 30.0) return "Sobrepeso";
        if (imc < 35.0) return "Obesidade Grau 1";
        if (imc < 40.0) return "Obesidade Grau 2";
        return "Obesidade Grau 3";
    }

    // Getters para as propriedades (necessários para a TableView)
    public String getNome() { return nome.get(); }
    public double getAltura() { return altura.get(); }
    public double getPeso() { return peso.get(); }
    public double getImc() { return imc.get(); }
    public String getClassificacao() { return classificacao.get(); }
}