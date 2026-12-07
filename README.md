# Sistema Cadastral

Aplicativo de console em Java para cadastrar e gerenciar pessoas. Os registros são mantidos em memória durante a execução e persistidos em um arquivo JSON por meio da biblioteca Gson.

## Funcionalidades

- Cadastrar pessoas com nome, CPF, idade, e-mail e telefone.
- Listar todos os cadastros.
- Buscar uma pessoa pelo CPF.
- Remover uma pessoa pelo CPF.
- Atualizar os dados de uma pessoa.
- Validar CPF com ou sem máscara, como `12345678909` ou `123.456.789-09`.
- Impedir o cadastro de CPFs duplicados.
- Carregar automaticamente os dados existentes ao iniciar.

## Regras de validação

| Campo | Regra |
| --- | --- |
| Nome | Não pode ficar vazio |
| CPF | Deve conter 11 dígitos, não pode ter todos os números iguais e precisa passar pela validação dos dígitos verificadores |
| Idade | Deve estar entre 1 e 120 anos |
| E-mail | Armazenado como texto; o formato não é validado |
| Telefone | Armazenado como texto; o formato não é validado |

Os CPFs são normalizados antes de serem armazenados, ficando gravados somente com números.

## Requisitos

- JDK 11 ou superior
- Biblioteca Gson 2.15.0, já disponível em `lib/gson-2.15.0.jar`

## Compilar e executar no Windows

Na raiz do projeto, execute no PowerShell:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
$sources = Get-ChildItem -Path .\src -Filter *.java | ForEach-Object { $_.FullName }
javac -cp ".\lib\gson-2.15.0.jar" -d .\out $sources
java -cp ".\out;.\lib\gson-2.15.0.jar" src.Main
```

As alterações feitas em cadastros são gravadas no arquivo `pessoas.json`, criado na pasta em que o programa é executado.

## Como utilizar

Ao iniciar, o programa apresenta o menu abaixo:

| Opção | Operação |
| --- | --- |
| `1` | Cadastrar pessoa |
| `2` | Listar pessoas |
| `3` | Buscar pessoa pelo CPF |
| `4` | Remover pessoa pelo CPF |
| `5` | Atualizar pessoa |
| `0` | Sair |

Durante o cadastro, nome, CPF e idade são solicitados novamente caso estejam inválidos. Na atualização, o programa também verifica se os novos dados são válidos e se o novo CPF já pertence a outra pessoa.

## Estrutura do projeto

```text
.
├── lib/
│   └── gson-2.15.0.jar
├── src/
│   ├── Main.java             # Menu e interação pelo terminal
│   ├── Pessoa.java           # Modelo dos dados de uma pessoa
│   ├── PessoaService.java    # Regras de cadastro e operações
│   ├── PessoaRepository.java # Carregamento e gravação do JSON
│   └── CpfValidator.java     # Validação e normalização do CPF
└── pessoas.json              # Dados persistidos após salvar
```

## Persistência

O [PessoaRepository.java](src/PessoaRepository.java) usa `pessoas.json` como arquivo de dados:

- Ao iniciar, a aplicação tenta carregar os registros existentes.
- Ao cadastrar, atualizar ou remover uma pessoa, a lista atual é salva novamente.
- Se o arquivo não existir ou não puder ser carregado, a aplicação começa com uma lista vazia.
- O arquivo é criado na pasta atual de execução, portanto é importante executar o programa a partir da raiz do projeto.
