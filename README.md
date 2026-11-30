# Lógica de Programação Básica

Cada exercício está em um programa Java independente:

- `BabySteps.java`: cria a variável `Planeta` com o valor `Plutão` e exibe o valor.
- `HelloClarice.java`: lê o nome e exibe `Olá, [nome]`.
- `ABitOfInformation.java`: lê o nome e a idade e exibe a mensagem completa.

Compile e execute cada programa na pasta do projeto:

```text
javac -encoding UTF-8 BabySteps.java
java BabySteps

javac -encoding UTF-8 HelloClarice.java
java HelloClarice

javac -encoding UTF-8 ABitOfInformation.java
java ABitOfInformation
```

## 4 - A Bit of Geometry

Cada forma tem um programa próprio. Os valores podem ser informados com ponto
ou vírgula como separador decimal.

```text
javac -encoding UTF-8 Retangulo.java
java Retangulo

javac -encoding UTF-8 Quadrado.java
java Quadrado

javac -encoding UTF-8 Losango.java
java Losango

javac -encoding UTF-8 Trapezio.java
java Trapezio

javac -encoding UTF-8 Paralelogramo.java
java Paralelogramo

javac -encoding UTF-8 Triangulo.java
java Triangulo

javac -encoding UTF-8 Circulo.java
java Circulo
```

## Exercícios 5 a 25

Os programas abaixo resolvem individualmente os enunciados do arquivo recebido.
Para compilar todos os arquivos Java de uma vez, use:

```text
javac -encoding UTF-8 *.java
```

Depois, execute cada exercício pelo nome da classe, por exemplo `java Alturas`:

| Exercício | Arquivo / classe |
| --- | --- |
| 5 - Positivo, negativo ou neutro | `PositivoNegativoNeutro` |
| 6 - Maior de três valores | `MaiorDeTres` |
| 6.1 - Maior de quatro valores | `MaiorDeQuatro` |
| 7 - Soma dos dois maiores entre três | `SomaDosDoisMaioresDeTres` |
| 7.1 - Soma dos dois maiores entre cinco | `SomaDosDoisMaioresDeCinco` |
| 8 - Divisão com segundo valor positivo | `DivisaoSegura` |
| 9 - Dez valores e média | `DezValoresMedia` |
| 10 - Média de quatro avaliações | `MediaAprovacao` |
| 11 - Contagem de 30 a 0 | `BombaRelogio` |
| 12 - Contagem de 10 a 1 | `ContagemRegressiva` |
| 13 - Média dos inteiros de um intervalo | `MediaIntervalo` |
| 14 - Médias de vários alunos | `MediaAlunos` |
| 15 - Comparação de alturas | `Alturas` |
| 16 - Percentual dos votos | `PercentualVotos` |
| 17 - Custo final de um carro | `CustoCarro` |
| 18 - Salário de vendedor | `SalarioVendedor` |
| 19 - Verificação de triângulo | `ValidaTriangulo` |
| 20 - Recibo de compra | `NotaFiscal` |
| 21 - Elegibilidade para aposentadoria | `Aposentadoria` |
| 22 - Sequências numéricas em grupos | `SequenciasNumericas` |
| 23 - Sequência repetida em grupos | `SequenciasRepetidas` |
| 24 - Salário com hora extra | `SalarioComHoraExtra` |
| 25 - Inversão e separação de valores | `InverterVetor` |

No exercício 20, o imposto de 20% é exibido à parte, enquanto o total segue a
fórmula fornecida no enunciado: valor da venda menos desconto.
