# 🚗 Carro – Padrão Composite

Este projeto é uma implementação em **Java** do **Padrão de Projeto Composite**, aplicada à simulação de um carro com diversas partes compostas e simples.  
O desenvolvimento teve como foco demonstrar os princípios de **composição hierárquica**, cálculo recursivo de propriedades (peso), e manter um histórico de commits **rastreável, incremental e documentado** conforme os requisitos da atividade.

---

## 🎯 Objetivo e Restrições

O objetivo principal era aplicar o padrão **Composite** para permitir que partes simples e compostas de um carro fossem tratadas de forma uniforme. As restrições definidas foram:

- Cada parte do carro deve ter **nome** e **peso**.
- Partes compostas podem conter outras partes (simples ou compostas).
- O cálculo do peso total do carro deve ser **recursivo**.
- Todo o projeto deve documentar **uso da IA** e justificar **ajustes manuais** realizados.
- A cada soma, o sistema deve imprimir:
<pre style="white-space: pre-wrap; word-wrap: break-word; background-color:#f6f8fa; padding:12px; border-radius:6px;">
Somando agora o peso de NOME_DA_PARTE: PESO_DA_PARTE. Total parcial: SOMA_PARCIAL
</pre>

## 🗂️ Estrutura de Pastas (Java)

<pre style="white-space: pre-wrap; word-wrap: break-word; background-color:#f6f8fa; padding:12px; border-radius:6px;">
CarComposite/
│
├── src/
│   └── car/
│       ├── components/
│       │   ├── CarComponent.java       ← classe abstrata (base do Composite)
│       │   ├── CarPart.java            ← classe Folha (Leaf)
│       │   └── CarComposite.java       ← classe Composta (Composite)
│       │
│       ├── structure/
│       │   └── CarBuilder.java         ← monta a hierarquia completa do carro
│       │
│       └── Main.java                   ← executa e calcula peso total
│
└── README.md                           ← documentação + prompts da IA
</pre>

## 🧭 Diagrama UML Simplificado

<pre style="white-space: pre-wrap; word-wrap: break-word; background-color:#f6f8fa; padding:12px; border-radius:6px;">
                 ┌───────────────────────────────┐
                 │        CarComponent           │  ◄── Classe Abstrata
                 │───────────────────────────────│
                 │ +getName(): String            │
                 │ +getWeight(): double          │
                 │ +add(CarComponent): void      │
                 │ +remove(CarComponent): void   │
                 │ +calculateWeight(double): double │
                 └───────────────▲───────────────┘
                                 │
        ┌────────────────────────┴────────────────────────┐
        │                                                 │
┌───────────────────────────┐                ┌───────────────────────────┐
│         CarPart           │                │        CarComposite       │
│───────────────────────────│                │───────────────────────────│
│ -name : String            │                │ -name : String            │
│ -weight : double          │                │ -children : List<CarComponent> │
│───────────────────────────│                │───────────────────────────│
│ +calculateWeight(total): double │           │ +add(), +remove()        │
│                               │             │ +calculateWeight(total): double │
└───────────────────────────┘                └───────────────────────────┘
                                                      ▲
                                                      │
                                           ┌──────────────────┐
                                           │   CarBuilder     │
                                           │──────────────────│
                                           │ +buildCar()      │
                                           └──────────────────┘
                                                      ▲
                                                      │
                                           ┌──────────────────┐
                                           │      Main        │
                                           │──────────────────│
                                           │ +main(String[])  │
                                           └──────────────────┘
</pre>

## 📜 Histórico de Commits

| Commit    | Descrição                                                                           |
| --------- | ----------------------------------------------------------------------------------- |
| **chore** | Cria estrutura inicial do projeto CarComposite e adiciona .gitignore                |
| **feat**  | Implementa classe abstrata `CarComponent` base do padrão Composite                  |
| **feat**  | Implementa `CarPart`, representando folhas com cálculo de peso e mensagem formatada |
| **feat**  | Implementa `CarComposite`, representando partes compostas do carro                  |
| **feat**  | Implementa `CarBuilder`, atribuindo valores e montando hierarquia do carro          |
| **feat**  | Cria `Main.java` para execução e cálculo do peso total                              |
| **fix**   | Corrige exibição de caracteres especiais no console                                 |

---

## 💬 Documentação de Uso da IA

Cada commit documenta o uso da IA:

- **Prompts utilizados:** Solicitação de estrutura de Composite, cálculo recursivo, mensagens parciais e diagrama UML.
- **Ajustes manuais:** Correção de encoding, padronização de nomes, mensagens formatadas, organização de pacotes.
- **Benefício dos ajustes:** Garantem execução correta, leitura clara da saída, e aderência aos requisitos do exercício.

---

## 🧮 Exemplo de Saída

<pre style="white-space: pre-wrap; word-wrap: break-word; background-color:#f6f8fa; padding:12px; border-radius:6px;">
=== Calculando o peso total do carro ===

Calculando peso de: Carro
Calculando peso de: Carroceria
Somando agora o peso de Para-lamas: 15.00. Total parcial: 15.00
Somando agora o peso de Portas: 40.00. Total parcial: 55.00
Somando agora o peso de Painéis: 25.00. Total parcial: 80.00
Somando agora o peso de Porta-malas: 20.00. Total parcial: 100.00
Somando agora o peso de Capô: 18.00. Total parcial: 118.00

Calculando peso de: Chassi
Calculando peso de: Trem de Força
Somando agora o peso de Motor: 120.00. Total parcial: 238.00
Somando agora o peso de Transmissão: 50.00. Total parcial: 288.00
Somando agora o peso de Diferencial: 35.00. Total parcial: 323.00
Somando agora o peso de Rodas: 80.00. Total parcial: 403.00
Somando agora o peso de Suspensão: 60.00. Total parcial: 463.00

Peso total do carro: 463.00 kg                        
</pre>

## 👩‍💻 Comandos para rodar o projeto (VSCODE)

- Para gerar o bin estando na raiz do projeto
<pre style="white-space: pre-wrap; word-wrap: break-word; background-color:#f6f8fa; padding:12px; border-radius:6px;">
javac -encoding UTF-8 -d bin src/car/components/*.java src/car/structure/*.java src/car/Main.java
</pre>

- Para rodar o main.java
<pre style="white-space: pre-wrap; word-wrap: break-word; background-color:#f6f8fa; padding:12px; border-radius:6px;">
java -cp bin car.Main 
</pre>

## 👩‍💻 Dupla Desenvolvedora

- **Ismaylla Batista**
- **Raphaela Samille**
