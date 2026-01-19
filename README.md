# Nível do Herói

<p>Projeto simples em Java que classifica o nível de um herói com base no valor informado pelo usuário. A aplicação roda no console e utiliza estruturas condicionais para determinar o ranking do herói.</p>

## 📖 Descrição

<p>O programa solicita continuamente o nome e o nível (XP) de um herói. Com base no valor informado, ele retorna uma mensagem indicando o nível correspondente, como Ferro, Bronze, Prata, Ouro, entre outros.</p>

<p>O fluxo de execução ocorre em um loop infinito, permitindo a classificação de múltiplos heróis sem encerrar o programa.</p>

## 🧠 Lógica de Classificação

<p>Os níveis são definidos de acordo com os seguintes intervalos:</p>

<p>
- Menor que 1000 → Ferro<br>
- Entre 1001 e 2000 → Bronze<br>
- Entre 2001 e 5000 → Prata<br>
- Entre 5001 e 7000 → Ouro<br>
- Entre 7001 e 8000 → Platina<br>
- Entre 8001 e 9000 → Ascendente<br>
- Entre 9001 e 10000 → Imortal<br>
- Maior que 10000 → Radiante
</p>

## 🛠️ Tecnologias Utilizadas

<p>Este projeto foi desenvolvido utilizando:</p>

<p>
- Java<br>
- Scanner (java.util.Scanner) para entrada de dados via terminal
</p>

## ▶️ Como Executar o Projeto

<p>Siga os passos abaixo para executar o programa localmente:</p>

<p>
1. Clone o repositório:<br>
<code>git clone https://github.com/LeandroMeca/nivel_heroi.git</code>
</p>

<p>
2. Acesse a pasta do projeto:<br>
<code>cd nivel_heroi</code>
</p>

<p>
3. Compile o arquivo Java:<br>
<code>javac Main.java</code>
</p>

<p>
4. Execute o programa:<br>
<code>java Main</code>
</p>

## 💡 Exemplo de Uso

<p>Entrada:</p>

<p>
Nome do herói: Thor<br>
Nível: 8500
</p>

<p>Saída:</p>

<p>
O Herói de nome Thor está no nível de Ascendente
</p>

## ⚠️ Observações

<p>O programa utiliza um loop infinito (<code>while(true)</code>). Para encerrar a execução, é necessário interromper manualmente pelo terminal (CTRL + C).</p>

## 📄 Licença

<p>Projeto criado para fins educacionais e prática de lógica de programação em Java.</p>
