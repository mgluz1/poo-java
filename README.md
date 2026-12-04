# Loja de Livros

Trabalho final da disciplina de Java/POO.

O sistema é uma loja de livros em Java com menu de console, catálogo fixo e carrinho em memória. O pedido é simulado. O carrinho é esvaziado ao finalizar a compra e os dados da sessão se perdem ao fechar o programa.

## Requisitos e funcionamento

1. Consultar o catálogo e os preços finais. O livro impresso custa R$ 40,00 e soma R$ 10,00 de frete por unidade. O e-book custa R$ 30,00 e recebe R$ 5,00 de desconto por unidade.
2. Adicionar produtos ao carrinho pelo código. Selecionar o mesmo produto outra vez adiciona outra unidade.
3. Consultar os itens e o total do carrinho.
4. Finalizar um pedido com itens, exibir seu total e limpar o carrinho.
5. Informar quando a entrada não for um número inteiro, quando o código do produto não existir ou quando alguém tentar finalizar um carrinho vazio. O menu continua disponível.
6. Encerrar o programa pela opção 0.

## Conceitos de POO no código

| Conceito | Onde aparece |
| --- | --- |
| Abstração | `Produto` é uma classe abstrata com os dados comuns de um produto e o método abstrato `calcularPrecoFinal()`. |
| Encapsulamento | `Produto` mantém o nome e o preço-base privados. `Carrinho` mantém a lista de itens privada e oferece operações para manipulá-la. |
| Herança | `ProdutoFisico` e `ProdutoDigital` estendem `Produto` e aproveitam seus dados e métodos de consulta. |
| Polimorfismo | `Carrinho.calcularTotal()` percorre uma `List<Produto>` e chama `calcularPrecoFinal()`. O Java executa o método do tipo real do objeto. |
| Interface | `Descontavel` define `calcularDesconto()`. `ProdutoDigital` implementa o contrato e usa o desconto no preço final. |
| Tratamento de exceções | `CompraException` sinaliza código de produto inexistente ou tentativa de finalizar com carrinho vazio. `Loja.main()` captura essa exceção e também `NumberFormatException` para entradas inválidas. |

## Como rodar no Mac pelo VS Code

Use o terminal integrado do VS Code com o JDK 17 ou superior instalado.

```bash
git clone https://github.com/mgluz1/poo-java.git
cd poo-java
java -version
java Loja.java
```

Se já tiver clonado, abra a pasta `poo-java`, rode `git pull` e depois `java Loja.java`. O comando `java Loja.java` compila e executa o arquivo diretamente. A classe pública `Loja` contém o método `main`, e as demais classes estão no mesmo arquivo para facilitar a apresentação.

O roteiro e as perguntas de revisão estão em [APRESENTACAO.md](APRESENTACAO.md).
