# Chess Game in Kotlin

Implementação completa do jogo de xadrez desenvolvida em **Kotlin**, com arquitetura modular que separa totalmente a lógica de domínio das interfaces de utilizador. O projeto oferece suporte tanto para execução em **linha de comandos (CMD)** como para **interface gráfica (GUI)** construída sobre a biblioteca `CanvasLib` (Por desenvolver).

---

## Funcionalidades

* **Regras Oficiais Completas:** Movimentação e captura válidas para todas as peças (Peão, Torre, Cavalo, Bispo, Dama e Rei).
* **Jogadas Especiais:**
  * **Roque (Castling):** Pequeno e grande roque com validação de histórico de movimentos e casas atacadas.
  * **En Passant:** Captura especial de peões após avanço duplo.
  * **Promoção de Peão (Pawn Promotion):** Conversão interativa ao atingir a última fila do tabuleiro.
* **Deteção de Estado de Jogo:** Identificação automática de **Xeque (Check)**, **Xeque-Mate (Checkmate)** e prevenção de movimentos ilegais que deixem o próprio Rei exposto.
* **Interface (CMD & GUI):** Possibilidade de jogar via terminal ou através de janela gráfica interativa com renderização em grelha 8×8 (por desenvolver).

---

## Tecnologias Utilizadas

* **Linguagem:** Kotlin (JVM)
* **Build Tool:** Gradle
* **Interface Gráfica:** `io.github.palex65:CanvasLib-jvm:1.0.2` (Por desenvolver)

---

## Arquitetura do Projeto

O código encontra-se organizado de forma a isolar as regras de negócio da camada de apresentação:

```text
ChessGame/
├── build.gradle.kts          # Configuração de dependências (CanvasLib) e build
└── src/
    └── main/
        └── kotlin/
            ├── ...           # Modelo de domínio (ChessMatch, ChessPiece, Board, Position)
            ├── ...           # Lógica específica de cada peça e regras especiais
            └── ...           # Interfaces de utilizador (Modo Consola e Modo Gráfico (Por desenvolver))
