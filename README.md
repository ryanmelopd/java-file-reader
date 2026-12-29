# Java File Reader

API REST em Spring Boot que recebe arquivos TXT ou CSV e devolve os registros em JSON.

Os atributos são definidos pela primeira linha do arquivo, então a mesma API interpreta conjuntos de dados diferentes sem precisar de uma classe específica para cada um.

## Tecnologias

- Java 21
- Spring Boot 4
- Apache Commons CSV
- Lombok
- Maven
- JUnit e MockMvc

## Como executar

É necessário ter o Java 21 e o Maven instalados.

```bash
git clone https://github.com/ryanmelopd/java-file-reader.git
cd java-file-reader
mvn spring-boot:run
```

A aplicação fica disponível em `http://localhost:8080`.

## Uso

`POST /api/arquivos`, com o corpo em `multipart/form-data` e o arquivo no campo `arquivo`.

```bash
curl -F "arquivo=@data/infos.txt" http://localhost:8080/api/arquivos
```

No Postman, selecione **Body > form-data**, crie a chave `arquivo` com o tipo **File** e escolha o arquivo.

### Exemplo

Arquivo enviado (`pessoas.txt`):

```
id;nome;idade;cidade
1;Ryan;19;Londrina
2;Lucas;24;Curitiba
```

Resposta (`200 OK`):

```json
{
  "nomeArquivo": "pessoas.txt",
  "totalRegistros": 2,
  "registros": [
    { "id": "1", "nome": "Ryan", "idade": "19", "cidade": "Londrina" },
    { "id": "2", "nome": "Lucas", "idade": "24", "cidade": "Curitiba" }
  ]
}
```

## Regras dos arquivos

- A extensão deve ser `.txt` ou `.csv`.
- A primeira linha contém os nomes dos atributos.
- Arquivos `.txt` usam `;` como separador.
- Arquivos `.csv` usam `;` se o cabeçalho tiver esse caractere. Caso contrário, usam `,`.
- Valores que contêm o separador devem estar entre aspas, como `"Londrina, PR"`.
- Cada registro deve ter a mesma quantidade de valores do cabeçalho.
- A codificação esperada é UTF-8 e o tamanho máximo é 2 MB.
- Todos os valores são devolvidos como texto.

## Erros

| Status | Situação |
|---|---|
| 400 | Formato não suportado, arquivo vazio, conteúdo inválido ou arquivo não enviado |
| 413 | Arquivo maior que 2 MB |

Formato da resposta:

```json
{
  "status": 400,
  "mensagem": "O arquivo está vazio."
}
```

## Estrutura do projeto

```
src/main/java/com/ryanmelopd/javafilereader/
├── controller/   ArquivoController
├── service/      ArquivoService
├── model/        Registro e enums/TipoArquivo
├── dto/          ArquivoRespostaDto, ErroResposta
├── exception/    exceções e GlobalExceptionHandler
└── LeitorArquivosApplication
```

## Testes

```bash
mvn test
```

- `ArquivoServiceTest`: leitura e validação dos arquivos.
- `ArquivoControllerTest`: requisições e respostas da API.