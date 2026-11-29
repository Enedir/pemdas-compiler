# AGENTS.md

Instruções para agentes de código neste repositório. Uso da biblioteca, build e publicação estão no [README](README.md); aqui fica só o que não dá para deduzir do código.

## Contexto

Biblioteca Java que resolve expressões algébricas passo a passo. Cada tema é um sistema especialista (`domain/expertsystem/<tema>`), com regras que registram os passos. O principal consumidor é o backend do [IFMath](https://github.com/Enedir/IFMath-2.1), que mostra esses passos e explicações aos alunos.

- `application/`: fachada pública (`ICompiler`/`Compiler`).
- `domain/grammar` e `infrastructure/`: léxico, gramática e código de três endereços.
- `domain/expertsystem/`: sistemas especialistas e suas regras.

## Versões e compatibilidade

- **JDK 17 ou mais novo:** o enforcer do `pom.xml` recusa versões menores e a CI testa com 17, 21 e 25. Um `.tool-versions` local (ignorado pelo git) pode estar apontando para Java 8; nesse caso o build falha logo no enforcer.
- **Duas linhas de versão:** a `2.x` exige Java 17. A `1.1.0` foi a última para Java 8, e é a que o backend do IFMath usa até migrar para Java 17 (IFMath-2.1#29). Uma correção de que o IFMath precise antes disso não chega a ele só com uma release `2.x`.
- **Versionamento:** a API pública inclui `ICompiler`, os sistemas especialistas, `IAnswer`/`Step` e as exceções de entrada. Mudança incompatível nessas classes, ou na versão mínima do Java, pede versão major.
- A versão do artefato vem da tag da release (o `pom.xml` fica em `-SNAPSHOT`). Não altere a versão à mão para publicar.

## Regras de código

- **Sem estado compartilhado:** o IFMath chama a biblioteca de várias threads. Regras e sistemas especialistas não podem guardar estado em campos `static` mutáveis, que foi o bug da #8. Para testar, siga o `polynomial/PolynomialConcurrencyTest`.
- **Sem saída no console:** a biblioteca não escreve em `System.out`/`System.err` nem chama `printStackTrace` (#11). Erros de entrada saem como `UnrecognizedLexemeException`, `UnrecognizedStructureException` ou `InvalidAlgebraicExpressionException`.
- **Explicações dos passos:** os textos de `Step.getReason()` aparecem para o aluno e ficam em português. Os testes comparam esses textos literalmente, assim como as expressões de cada passo.

## Mudanças de saída afetam o IFMath

Os testes de contrato do backend do IFMath congelam as respostas da API, que incluem os passos gerados aqui. Ao mudar os passos, as expressões ou os textos de um sistema especialista, registre a mudança no PR. Quem atualizar a versão no IFMath vai precisar regenerar e revisar os snapshots de lá.

## Convenções

- Nomes no código e o README em inglês (o README é o que aparece para quem usa a biblioteca pelo Maven Central). Issues, PRs e mensagens de commit em português.
- No corpo do commit e do PR, referencie a issue (`(#N)` no título ou `Refs #N`/`Closes #N`).
