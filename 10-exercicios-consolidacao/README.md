# Exercícios de Consolidação — Simulador de Luta

## Objetivo

Reimplementar do zero, de forma independente, um simulador de lutas em terminal para consolidar fundamentos de Programação Orientada a Objetos em Java: encapsulamento, validação de invariantes no domínio, uso de `enum` com regras próprias e separação entre regras de negócio (`dominio`) e interface de terminal (`main`).

## Conceitos

- **Separação entre `dominio` e apresentação (`main`):** para manter as regras de negócio livres de `Scanner` e `System.out.println` para não prender o código ao terminal e viabilizar testes automatizados no futuro.
- **Encapsulamento e invariantes:** atributos privados, setters restritos à própria classe e validações com `IllegalArgumentException` para impedir estados inválidos logo na criação ou nas operações.
- **`enum` com estado e comportamento (`CategoriaLutador`):** substituição de cadeias de `if/else if` por constantes que carregam suas faixas de peso e resolvem a classificação via método estático.
- **Imutabilidade na leitura (`List.copyOf`):** retorno de uma cópia imutável do histórico de rounds para que a camada de apresentação exiba os dados sem poder alterar o estado interno de `Luta`.
- **Critério contra complexidade desnecessária:** avaliação do papel real de `repositorio` e `servico` antes de criar camadas sem fluxo correspondente.

## O que entendi

- Mantive `Lutador`, `Luta` e `CategoriaLutador` sem `Scanner` nem `System.out.println` para permitir testes automatizados, desacoplar as regras de negócio do terminal (em um backend real os dados chegam via API/serviços, não por teclado) e separar erros de entrada/interface das regras do domínio.
- Para exibir o andamento dos rounds sem imprimir direto em `Luta`, registrei os eventos em uma `List<String>` interna e deleguei a impressão à camada `main`, expondo o histórico com `List.copyOf(historico)`.
- Não utilizei camadas `repositorio` e `servico` neste exercício porque o escopo trabalha com 6 lutadores fixos em memória para simular uma única luta; essas camadas passam a fazer sentido quando há armazenamento/busca persistente e coordenação de múltiplos fluxos.
- Corrigi dois erros de lógica durante a revisão:
  - A condição de encerramento antecipado precisou usar `diferencaPontos <= roundsRestante` (em vez de `<`) para manter a luta ativa enquanto o empate ainda for matematicamente possível (ex.: `2x0` com 2 rounds restantes).
  - No empate final, `resultado` passou a receber `"Empate"` em vez de `null`, evitando imprimir `"Resultado Final: null"` no histórico.

## Exercícios

- `simuladorluta/dominio/CategoriaLutador.java`: `enum` que define as faixas de peso (`Inexistente`, `Leve`, `Médio`, `Médio-Pesado` e `Pesado`) e classifica o lutador pelo peso.
- `simuladorluta/dominio/Lutador.java`: entidade de lutador com validação de nome, nacionalidade, idade mínima, altura, peso e cartel, além de métodos de negócio (`ganharLuta`, `empatarLuta`, `perderLuta`) para atualizar o histórico.
- `simuladorluta/dominio/Luta.java`: regras de agendamento (`marcarLuta`) e simulação por rounds (`lutar`) com bloqueio de lutadores iguais, categorias incompatíveis, categoria `Inexistente`, execução duplicada e encerramento por vantagem matemática irreversível.
- `simuladorluta/main/Menu.java`: exibição numerada dos lutadores disponíveis e validação do índice escolhido no terminal.
- `simuladorluta/main/SimuladorLuta.java`: ponto de entrada que instancia 6 lutadores fixos, lê as escolhas via `Scanner`, executa uma luta de 5 rounds e imprime o histórico retornado por `Luta`.

## Dúvidas e pontos para continuar praticando

- Guardar `CategoriaLutador` diretamente como tipo do atributo em `Lutador` (em vez de converter cedo para `String`), evitando comparações por texto em `Luta`.
- Validar referências `null` antes de chamar `.isBlank()` em `nome` e `nacionalidade` (evitando `NullPointerException`).
- Ajustar convenções de estilo em `CategoriaLutador` (atributos de instância `private` em *camelCase*) e remover variáveis/métodos sem uso em `Luta` (`empate` e `setHistorico`).
- Praticar interfaces e polimorfismo em um próximo exercício, além de avançar para coleções, testes automatizados com JUnit e persistência real.

## Referências utilizadas

- Reimplementação independente inspirada no exercício anterior `09-poo/ex04/Luta.java` (baseado originalmente no curso de POO do Curso em Vídeo), agora remodelado sem cópia.

## Detalhes opcionais por exercício

- **Origem e adaptação:** inspirado na proposta clássica de simulação de lutas (`09-poo/ex04`), reescrito do zero com foco em separação de pacotes (`dominio` e `main`), classificação por `enum`, validação com exceções, histórico imutável de rounds e regra de encerramento antecipado por vantagem matemática (nesta versão configurada para 1 a 5 rounds).
- **Limitações conhecidas:** 6 lutadores fixos em memória (sem cadastro dinâmico nem persistência), sem testes automatizados (JUnit) e sem camada de repositório/serviço por decisão de escopo.
- **Execução:**
  - **JDK utilizado:** `26.0.2.1` *(nota: `SimuladorLuta` declara `static void main(String[] args)` sem `public`, exigindo JDK compatível com esse recurso — ex.: JDK 25+ ou `--enable-preview` em JDK 21–24)*.
  - **Diretório de partida:** `10-exercicios-consolidacao`
  - **Compilação e execução (conferir localmente no terminal):**
    ```bash
    javac -d /tmp/simuladorluta-out simuladorluta/dominio/*.java simuladorluta/main/*.java
    java -cp /tmp/simuladorluta-out simuladorluta.main.SimuladorLuta
    ```
  - **Entrada esperada:** dois números inteiros de `1` a `6` correspondentes ao desafiante e ao desafiado da mesma categoria.
- **Caso verificado:** *(conferência manual pendente de registro após execução local)*
  - **Caso 1 (vitória / vantagem matemática):** Entrada: `1 e 2`. Esperado: menu interativo com os personagens de escolha para a luta e encerrar antes do 5º round quando a diferença superar os rounds restantes. Observado: saída formatada dos vencedores por round, em que o Putscript consagrou a vitória pelo placar de 3x1 (luta interrompida no round 4 por causa da vantagem irreversível).
  - **Caso 2 (empate ou erro de validação):** Entrada: `[ex.: 1 e 3, categorias diferentes, ou 1 e 1]`. Esperado: lançar IllegalArgumentException com a mensagem 'Erro, o desafiante e o desafiado escolhidos não podem lutar um contra o outro'. Observado: o programa identificou o erro e interrompeu a criação do objeto para disparar a mensagem 'Erro, o desafiante e o desafiado escolhidos não podem lutar um contra o outro'.
