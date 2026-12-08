package br.com.lojalivros;

class ProdutoFisico extends Produto {
    private static final int FRETE = 1000;

    ProdutoFisico(String nome, int precoBase) {
        super(nome, precoBase);
    }

    @Override
    public int calcularPrecoFinal() {
        return getPrecoBase() + FRETE;
    }
}
