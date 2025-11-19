# Sistema de Compra de Ingressos 🎬

Projeto desenvolvido em **Java** para a disciplina de Programação Orientada a Objetos (POO). 

O objetivo desta atividade foi refatorar um código estruturado para aplicar os conceitos de **Classes**, **Objetos** e **Encapsulamento**.

## 📝 Funcionalidades

- Exibição de catálogo de filmes com detalhes (Nome, Diretor, Gênero, Duração).
- Seleção de filme e horário da sessão.
- Cálculo automático de valores de ingressos:
  - Inteira: R$ 24,00
  - Meia: R$ 12,00
- Resumo final da compra com valor total.

## 🛠 Estrutura do Projeto

O código foi dividido em classes para respeitar a responsabilidade única e o encapsulamento:

- **Main.java**: Ponto de entrada do sistema.
- **MenuController.java**: Gerencia a interação com o usuário (`Scanner`) e fluxo de telas.
- **Filme.java**: Modelo que representa os dados do filme.
- **Ingresso.java**: Contém a lógica de cálculo de preços e os dados da venda.

## 🚀 Como rodar

Certifique-se de ter o Java (JDK) instalado.

1. Clone o repositório:
   ```bash
   git clone https://github.com/Aramisbr/projetoCinema.git
   
2. Entre na pasta do projeto e compile os arquivos:
   ```bash
   javac *.java

3. Execute o sistema:
   ```bash
   java Main
```