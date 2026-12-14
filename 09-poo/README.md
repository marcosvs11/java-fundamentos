# Programação orientada a objetos em Java

## Por onde começar

- [Luta por rounds](ex04/Luta.java). A partir do UltraEmojiCombat do Curso em Vídeo, ampliei a simulação com pontuação por round, atualização de cartel e encerramento por vantagem matemática. Se a vantagem for igual ao número de rounds restantes, ainda é possível empatar.
- [Interface de repositório](ex12/repositorio/Repositorio.java). O programa [RepositorioTest](ex12/test/RepositorioTest.java) exercita o contrato. As implementações simulam o salvamento com mensagens no terminal. O exercício não conecta a um banco nem grava arquivo.

## Executar a luta

A partir da raiz do repositório, no terminal Linux:

```bash
javac -d out 09-poo/ex04/*.java
java -cp out ex04.InscreverLutador
```

O programa já escolhe dois lutadores. Digite um inteiro de 1 a 12 para definir a quantidade de rounds. O resultado de cada round é sorteado. Para conferir a validação manualmente, execute de novo e informe 0: a luta deve ser recusada antes do primeiro round.

## Índice

Os programas com main permitem observar o comportamento no terminal. O nome Test identifica exemplos de execução manual neste tópico.

| Exercício | O que observar | Classe de entrada |
| --- | --- | --- |
| [ex01](ex01/) | Classes, instâncias e estado de canetas e compromissos | [ObjetoCaneta](ex01/ObjetoCaneta.java), [ObjetoCompromisso](ex01/ObjetoCompromisso.java) |
| [ex02](ex02/) | Encapsulamento de uma conta bancária | [ContaBancoVieira](ex02/ContaBancoVieira.java) |
| [ex03](ex03/) | Controle remoto e contrato Controlador | [Objeto](ex03/Objeto.java) |
| [ex04](ex04/) | Associação entre lutadores e regras da luta | [InscreverLutador](ex04/InscreverLutador.java) |
| [ex05](ex05/) | Pessoa, livro e contrato de publicação | [PessoaTest01](ex05/test/PessoaTest01.java) |
| [ex06](ex06/) | Associações entre estudantes, professores, locais e seminários | [AssociacaoTest](ex06/test/AssociacaoTest.java) |
| [ex07](ex07/) | Herança entre pessoa, aluno, professor e funcionário | [HerancaTest](ex07/test/HerancaTest.java) |
| [ex08](ex08/) | Especialização e navegação na hierarquia de pessoas | [NavegacaoHerancaTest](ex08/test/NavegacaoHerancaTest.java) |
| [ex09](ex09/) | Referência final e estado do comprador | [ReferenciaTest](ex09/test/ReferenciaTest.java) |
| [ex10](ex10/) | Enumerações para clientes e pagamentos | [ClienteTest](ex10/test/ClienteTest.java) |
| [ex11](ex11/) | Classe Animal, sobrescrita e sobrecarga | [ZoologicoTest](ex11/test/ZoologicoTest.java) |
| [ex12](ex12/) | Cálculo de imposto e implementações de repositório | [ProdutoTest](ex12/test/ProdutoTest.java), [ProdutoTest2](ex12/test/ProdutoTest2.java), [ProdutoTest3](ex12/test/ProdutoTest3.java), [RepositorioTest](ex12/test/RepositorioTest.java) |

## Continuidade

Ao rever POO na Maratona Java do DevDojo, vou acrescentar a referência da aula ao exercício correspondente e registrar o que adaptei. Um novo problema de POO entra na próxima pasta numerada.
