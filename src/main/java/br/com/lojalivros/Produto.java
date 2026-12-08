package br.com.lojalivros;

// Reúne os dados comuns e deixa a regra de preço para cada tipo.
abstract class Produto {
    private final String nome;
    private final int precoBase;

    Produto(String nome, int precoBase) {
        this.nome = nome;
        this.precoBase = precoBase;
    }

    public String getNome() {
        return nome;
    }

    public int getPrecoBase() {
        return precoBase;
    }

    public abstract int calcularPrecoFinal();
}
