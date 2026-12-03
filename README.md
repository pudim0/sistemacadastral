# Sistema Cadastral

Aplicativo de terminal escrito em Java para cadastrar e gerenciar pessoas. Cada registro contém nome, CPF, idade, e-mail e telefone. Os dados são lidos e gravados em um arquivo JSON usando a biblioteca Gson.

## Funcionalidades

- Cadastrar pessoas, verificando nome, idade e CPF.
- Listar todas as pessoas cadastradas.
- Buscar e remover uma pessoa pelo CPF.
- Atualizar os dados de uma pessoa.
- Validar o CPF, aceitando os formatos `12345678909` e `123.456.789-09`.
- Carregar os registros de `pessoas.json` ao iniciar o programa.

O CPF precisa ser válido e único. A idade deve estar entre 1 e 120 anos. E-mail e telefone são armazenados como texto, sem validação de formato.

## Requisitos

- JDK 11 ou superior.
- A dependência Gson já está incluída em `lib/gson-2.15.0.jar`.

## Como compilar e executar no Windows

Abra o PowerShell na pasta raiz do projeto e compile os arquivos:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
$sources = Get-ChildItem .\src\*.java | ForEach-Object { $_.FullName }
javac -cp ".\lib\gson-2.15.0.jar" -d .\out $sources
```

Inicie o programa:

```powershell
java -cp "out;lib\gson-2.15.0.jar" src.Main
```

Execute os comandos a partir da raiz do projeto. O arquivo `pessoas.json` é criado nessa pasta quando um cadastro é salvo.

## Utilização

No menu, informe o número da operação:

| Opção | Operação |
| --- | --- |
| `1` | Cadastrar pessoa |
| `2` | Listar pessoas |
| `3` | Buscar pessoa pelo CPF |
| `4` | Remover pessoa pelo CPF |
| `5` | Atualizar pessoa |
| `0` | Sair |

Ao cadastrar, informe nome, CPF, idade, e-mail e telefone quando solicitados. O programa pede novamente o nome, CPF ou idade caso os valores não atendam às validações.

## Estrutura do projeto

```text
src/
  Main.java             # Menu e interação com o usuário
  Pessoa.java           # Modelo de dados da pessoa
  PessoaService.java    # Regras e operações sobre os cadastros
  PessoaRepository.java # Leitura e gravação do arquivo JSON
  CpfValidator.java     # Validação dos dígitos do CPF
lib/
  gson-2.15.0.jar       # Dependência para manipular JSON
```

## Persistência dos dados

Os registros são carregados de `pessoas.json` ao iniciar e novos cadastros são gravados nesse arquivo. **No estado atual, as operações de atualização e remoção não são gravadas no JSON**; essas alterações valem apenas até o programa ser encerrado.
