# Roteiro de apresentação

## Fala e demonstração em cerca de 3 minutos

1. **Apresente o projeto.** “Eu fiz uma loja de livros em Java pelo console. O usuário pode consultar o catálogo, colocar produtos no carrinho, ver o total e simular a finalização. O carrinho fica em memória.”
2. **Mostre o tratamento de exceções.** Abra com `java Loja.java` e digite `4` enquanto o carrinho está vazio. “O método `finalizar()` lança `CompraException`. O `catch` do menu mostra a mensagem e deixa o usuário continuar.”
3. **Mostre uma compra.** Digite `2`, depois `1`, para adicionar o livro impresso. Digite `2`, depois `2`, para adicionar o e-book. Use a opção `3` para mostrar o carrinho. “O livro sai por R$ 50,00 com o frete. O e-book sai por R$ 25,00 com o desconto. O total é R$ 75,00.”
4. **Mostre o código.** Abra `Produto` e aponte os campos privados e o método abstrato. Mostre `extends Produto` nas duas subclasses e `implements Descontavel` em `ProdutoDigital`. Abra `Carrinho.calcularTotal()` e diga “O carrinho chama o mesmo método para todos os produtos. O Java escolhe a implementação certa conforme o tipo do objeto.”
5. **Conclua.** Volte ao terminal e digite `4` para finalizar. Digite `3` para mostrar que o carrinho ficou vazio e `0` para encerrar.

## Perguntas para praticar

Tente responder em voz alta antes de abrir as respostas.

1. Por que `Produto` é abstrata?
2. Onde exatamente acontece o polimorfismo?
3. Qual a diferença entre `extends Produto` e `implements Descontavel`?
4. Por que `Carrinho.finalizar()` usa `throws CompraException`?
5. O que aconteceria se você adicionasse outro tipo de produto?
6. Por que os preços são armazenados em centavos?

<details>
<summary>Respostas para conferir depois do ensaio</summary>

1. `Produto` define a estrutura comum. Cada subclasse precisa fornecer sua regra de preço final.
2. No laço de `Carrinho.calcularTotal()`. A variável tem tipo `Produto`, mas a chamada é resolvida para a classe real do item.
3. `extends` herda dados e comportamentos da classe base. `implements` obriga a classe a fornecer o método declarado no contrato.
4. `CompraException` é uma exceção verificada. O método declara que pode lançá-la, e o menu a captura para informar o usuário.
5. Uma nova subclasse implementaria `calcularPrecoFinal()` e seria incluída no catálogo. O carrinho já aceita o tipo base `Produto`.
6. Centavos inteiros deixam as somas e subtrações exatas para os valores usados aqui. Por exemplo, 4000 representa R$ 40,00.

</details>
