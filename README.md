# Estudo de Java: lógica de programação

Doze exercícios independentes de **Java** feitos no terminal para praticar entrada de dados, condicionais, laços e cálculos simples. Cada arquivo tem o seu próprio `main`.

## Exercícios

| Arquivo | O que faz |
|---|---|
| `task1.java` | Lê nome, idade e nomes dos pais, mostra os dados e compara o tamanho dos nomes |
| `task2.java` | Média de quatro notas, com resultado Aprovado, Recuperação ou Reprovado |
| `task3.java` | Converte reais para dólar, euro ou libra com taxas fixas escritas no código |
| `task4.java` | Calcula quantos dias se passaram desde a data de nascimento |
| `task5.java` | Desconto na compra: 10% acima de R$ 1.000 e 5% acima de R$ 500 |
| `task6.java` | Diz se um ano é bissexto |
| `task7.java` | Imposto fixo de 15% sobre um salário bruto anual e salário líquido |
| `task8.java` | Verifica se três lados formam um triângulo e o classifica (equilátero, isósceles, escaleno) |
| `task9.java` | Lê uma senha e pede para digitá-la de novo até acertar |
| `task10.java` | Jogo de adivinhar um número sorteado, com dica de maior ou menor |
| `task11.java` | Imprime valores a partir de um inicial, somando um incremento, até passar de 100 |
| `task12.java` | Conta as letras de uma palavra |

## Como executar

Com o JDK instalado, a partir da raiz do repositório:

```bash
cd javatp2/javatp2/src
javac task1.java
java task1
```

Troque `task1` pelo exercício desejado. Os comandos foram inferidos da estrutura (sem pacote, sem dependências externas) e não foram executados.

## Conceitos praticados

`Scanner`, tipos `int`, `double`, `long` e `String`, `if`/`else if`, `while`, `Random`, `LocalDate` e `ChronoUnit`, `String.format` e `printf`.

## Limitações observadas no código

- `task1`: `Scanner.next()` lê só até o primeiro espaço, então nomes compostos dos pais ficam cortados.
- `task2`: a faixa de recuperação é `media >= 5 && media < 6.9`, deixando médias de 6,9 até abaixo de 7 como Reprovado.
- `task3`: as taxas (5,38; 6,37; 7,42) são constantes do exercício, não cotações atuais.
- `task5` e `task12`: as mensagens de saída juntam texto e valor sem espaços.
- `task10`: o sorteio vai de 0 a 99, embora a mensagem diga "entre 0 e 100".
- `task11`: incremento zero ou negativo faz o laço nunca terminar.
- `task4` e vários outros: datas inválidas ou texto no lugar de número encerram o programa com exceção.
- As tarefas 1 a 4 são idênticas às do repositório `estudo-java-entrada-condicionais-datas`.
- Há arquivos `.class` versionados, e o `README.md` dentro de `javatp2/javatp2/` é o texto padrão do VS Code.
- O código foi lido, mas não compilado nem executado.
