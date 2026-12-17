# Meu Álbum

**Aluno:** Victor Gabriel Pinto Pontes  
**Turma:** Desenvolvimento de Sistemas  
**Tema:** Álbum de figurinhas

## Sobre o aplicativo

O Meu Álbum é um aplicativo Android desenvolvido para controlar uma coleção de figurinhas. Com ele é possível cadastrar, editar, excluir e acompanhar as figurinhas que estão faltando ou que estão repetidas.

## Tecnologias utilizadas

- Java
- Android Studio
- XML
- SQLite
- RecyclerView
- JUnit

## Requisitos funcionais

- RF01 - O app deve permitir cadastrar figurinhas com código, nome, coleção e quantidade, sem duplicar códigos na mesma coleção.
- RF02 - O app deve listar as figurinhas cadastradas.
- RF03 - O app deve permitir consultar uma figurinha pelo seu id.
- RF04 - O app deve permitir editar os dados de uma figurinha.
- RF05 - O app deve permitir excluir uma figurinha pedindo confirmação.
- RF06 - O app deve validar os dados antes de salvar.
- RF07 - O app deve mostrar as figurinhas coladas, faltantes e repetidas.
- RF08 - O app deve permitir aumentar a quantidade e trocar figurinhas repetidas.

## Matriz de rastreabilidade

| Requisito | Classe ou método | Teste |
|---|---|---|
| RF01 | FormularioActivity.salvar, FigurinhaDao.inserir | validar_figurinhaCompleta_naoLancaExcecao e teste manual de cadastro |
| RF02 | MainActivity.carregarLista, FigurinhaAdapter, FigurinhaDao.listarTodas | Teste manual da listagem |
| RF03 | FigurinhaDao.buscarPorId, FormularioActivity.carregarFigurinha | Teste manual de consulta |
| RF04 | FigurinhaDao.atualizar, FormularioActivity.salvar | Teste manual de edição |
| RF05 | FigurinhaDao.excluir, FormularioActivity.confirmarExclusao | Teste manual de exclusão |
| RF06 | FigurinhaValidator, DadosInvalidosException | validar_codigoVazio_lancaExcecao, validar_codigoLongoDemais_lancaExcecao, validar_quantidadeNegativa_lancaExcecao, converterNumero_textoNaoNumerico_lancaExcecao, converterNumero_numeroComEspacos_converte |
| RF07 | RegrasAlbum, ResumoAlbum | estaRepetida_duasUnidades_retornaTrueEUmaParaTroca, estaRepetida_umaUnidade_retornaFalse, estaFaltando_zeroUnidades_retornaTrueESemTroca, calcularResumo_albumMisturado_contaTudoCerto |
| RF08 | RegrasAlbum.registrarTirada, RegrasAlbum.registrarTroca | registrarTroca_comRepetida_diminuiUmaUnidade, registrarTroca_semRepetida_lancaExcecaoENaoAltera, registrarTirada_abaixoDoLimite_somaUmaUnidade, registrarTirada_noLimite_lancaExcecao, registrarTirada_quantidadeNegativa_lancaExcecao |

## Organização do projeto

- model: dados da figurinha.
- validacao: validação dos dados e exceção própria.
- regras: regras de negócio e resumo do álbum.
- data: banco SQLite, DAO e tratamento de erros.
- ui: telas do aplicativo e adapter da lista.

O banco utiliza ContentValues e parâmetros nas consultas SQL. Os erros são registrados no Logcat e informados ao usuário.

A navegação entre as duas telas utiliza Intent explícita.

## Como executar

1. Clone o repositório.
2. Abra o projeto no Android Studio.
3. Aguarde a sincronização do Gradle.
4. Selecione um celular ou emulador Android.
5. Clique em Run para executar.

## Testes

Foram criados 15 testes unitários com JUnit, divididos entre as classes FigurinhaValidatorTest e RegrasAlbumTest.

Para executar:

    .\gradlew.bat :app:testDebugUnitTest

Também foram realizados testes no celular para verificar o cadastro, edição, exclusão, troca de figurinhas, rotação da tela e permanência dos dados depois de fechar o aplicativo.

## Capturas de tela

| Meu Álbum | Cadastro | Edição |
|---|---|---|
| <img src="docs/album.jpeg" width="240"> | <img src="docs/cadastro.jpeg" width="240"> | <img src="docs/edicao.jpeg" width="240"> |

## Defeitos encontrados e corrigidos

### Cadastro duplicado

Durante os testes no celular percebi que era possível cadastrar uma figurinha com o mesmo código e coleção de outra já cadastrada.

O problema estava no DAO, que não verificava se a figurinha já existia. Criei o método verificarDuplicada para realizar essa verificação antes de cadastrar ou editar.

Depois da correção testei novamente no celular e o cadastro duplicado foi bloqueado.

### Quantidade negativa - investigação com depurador

Durante a revisão das regras do álbum encontrei um problema no método registrarTirada da classe RegrasAlbum.

Utilizei o depurador Java (JDB) pelo terminal e coloquei um breakpoint nesse método. A quantidade da figurinha estava com valor -1 e, quando continuei a execução, passou para 0 sem apresentar erro.

Resultado observado:

    Quantidade antes: -1
    Breakpoint hit: RegrasAlbum.registrarTirada()
    figurinha.quantidade = -1
    Quantidade depois: 0

Corrigi o método adicionando uma verificação para impedir quantidades negativas e lançar DadosInvalidosException.

Também adicionei o teste registrarTirada_quantidadeNegativa_lancaExcecao para verificar essa situação novamente. Todos os testes passaram depois da alteração.