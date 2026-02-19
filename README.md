# ScreenMatch (OMDb Client) 🎬

Aplicação **console em Java** que realiza buscas na **API do OMDb** e retorna informações básicas de filmes/séries digitados pelo usuário.

> Projeto focado em prática de: **HTTP Client**, **consumo de API**, **parsing de JSON**, **tratamento de erros** e **variáveis de ambiente**.

---

## ✨ Funcionalidades

- Buscar filme ou série pelo **título** (input via terminal)
- Consumo da API do **OMDb** via `HttpClient` (Java)
- Serialização/desserialização de JSON com **Gson**
- Tratamento de erros:
    - Falha HTTP diferente de 200 → `ApiException`
    - Título não encontrado na OMDb → `TitleNotFoundException`
- Uso de **variável de ambiente** para manter a API Key fora do código (`OMDB_API_KEY`)

---

## 🧰 Tech Stack

- **Java (HttpClient / HttpRequest / HttpResponse)**
- **Gson**
- Integração com API REST (**HTTP + JSON**)
- Boas práticas: **exceptions customizadas** e **secrets via env var**

---

## 🗂️ Estrutura (principais classes)

- `Main`  
  Entrada da aplicação, lê o título e imprime o resultado.

- `OmdbService`  
  Responsável por:
    - Montar a URL com encoding (`URLEncoder`)
    - Executar a request HTTP
    - Validar resposta HTTP e mensagem de erro da própria OMDb
    - Converter JSON em objeto (`TituloOMDB` → `Titulo`)

- `TituloOMDB` (record)  
  DTO para mapear os campos retornados pela OMDb.

- `Titulo`  
  Modelo de domínio (ex.: nome, ano, duração) e comportamentos auxiliares.

- Exceptions:
    - `ApiException`
    - `TitleNotFoundException`

---

## ✅ Pré-requisitos

- Java instalado (recomendado Java 17+)
- Uma API Key do OMDb  
  Crie sua chave em: https://www.omdbapi.com/apikey.aspx

---

## 🔐 Configuração da API Key (obrigatório)

A aplicação lê a chave por variável de ambiente: `OMDB_API_KEY`.

### Windows (PowerShell)

    setx OMDB_API_KEY "SUA_CHAVE_AQUI"

### Linux/macOS (bash/zsh)

    export OMDB_API_KEY="SUA_CHAVE_AQUI"

> Depois de configurar, abra um novo terminal para garantir que a variável foi carregada.

---

## ▶️ Como executar

> O comando exato pode variar dependendo do seu setup (Maven/Gradle/IDE).  
> O essencial é rodar a classe `Main`.

### Rodando pela IDE

- Abra o projeto e execute a classe:
    - `br.com.alura.screenmatch.principal.Main`

### Rodando via terminal (exemplo com Maven)

    mvn clean package
    mvn exec:java -Dexec.mainClass="br.com.alura.screenmatch.principal.Main"

---

## 🧪 Exemplo de uso

    Digite o nome de um filme ou série: The Matrix
    Nome: The Matrix (1999)

---

## 📌 Próximos passos (ideias)

- Adicionar opções de busca por **ID** (`i=`) e **ano** (`y=`)
- Melhorar o parsing de duração (runtime) para casos variados
- Exibir mais campos (gênero, diretor, IMDb rating, etc.)
- Adicionar testes unitários para validações e parsing

---

## 👤 Autor

Bruno Rodrigues  
GitHub: https://github.com/brunorsnts