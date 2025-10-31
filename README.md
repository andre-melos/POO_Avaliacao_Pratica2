POO — Avaliação Prática 2

Sistema simples de gerenciamento de veículos desenvolvido para praticar orientação a objetos em Java, com foco em:

- Classes abstratas

- Herança

- Métodos de acesso (get/set)

- Sobrescrita de método (@Override)

✅ O que foi implementado (tarefas do enunciado)

1. Classe abstrata Veiculo

- Atributos: marca (público), modelo (público) e ano (privado).

- Métodos de acesso: getAno() e setAno(int ano).

- Método abstrato: informacoesVeiculo() para retornar os dados do veículo.

2. Classe Carro (herda de Veiculo)

- Atributo adicional: numeroPortas (público).

- Implementação de informacoesVeiculo() retornando marca, modelo, ano e número de portas.

3. Classe Moto (herda de Veiculo)

- Atributo adicional: cilindrada (privado) + getCilindrada() e setCilindrada(int).

- Implementação de informacoesVeiculo() retornando marca, modelo, ano e cilindrada.

4. Classe Main

- Instancia um Carro e uma Moto.

- Define os atributos por meio de campos públicos e métodos set/get quando privados.

- Imprime o resultado de informacoesVeiculo() para cada objeto.

▶️ Como executar 

Requisitos

- Java 8+ instalado (recomendado Java 17).

- Opcional: IntelliJ IDEA (ou outro IDE).

Executar via IntelliJ IDEA

- Abra o projeto no IntelliJ.

- Clique com o botão direito no arquivo Main.java → Run 'Main.main()'.

🧩 Detalhes de cada classe 

1. Veiculo (abstrata)

- Responsabilidade: centraliza atributos e comportamentos comuns.

- Encapsulamento: ano é privado; acesso por getAno()/setAno().

- Polimorfismo: obriga subclasses a implementarem informacoesVeiculo().

2. Carro

- Atributo extra: numeroPortas (público conforme enunciado).

- Sobrescrita: informacoesVeiculo() monta a string com todos os dados.

3. Moto

- Atributo extra: cilindrada (privado), com get/set.

- Sobrescrita: informacoesVeiculo() monta a string com todos os dados.

4. Main

- Demonstra instanciação, definição de atributos e uso de métodos.

- Exibe as informações de cada veículo no console.