# Literalura

Literalura é um aplicativo de console desenvolvido em Java com Spring Boot, que permite buscar livros, listar livros e autores, além de consultar livros por idioma. Ele também integra a API pública [Gutendex](https://gutendex.com/) para buscar livros que ainda não estão no banco de dados local.

---

## 🏗 Estrutura do projeto

- `src/main/java/com/literalura`
    - `menu` → Classe `Menu`, interface de console.
    - `model` → Entidades JPA `Livro` e `Autor`.
    - `repository` → Interfaces JPA `LivroRepository` e `AutorRepository`.
    - `service` → Serviços `LivroService`, `AutorService` e `GutendexClient`.
    - `LiteraluraApplication` → Classe principal Spring Boot.

---

## ⚡ Funcionalidades

1. Buscar livro pelo título.
2. Listar todos os livros registrados.
3. Listar livros por idioma.
4. Listar autores registrados.
5. Listar autores vivos em determinado ano.

- Integração com API Gutendex para buscar livros que não estão na base local.
- Evita duplicação de autores e livros ao salvar no banco.

---

## 💻 Tecnologias utilizadas

- Java 17
- Spring Boot
- Spring Data JPA / Hibernate
- Banco de dados H2 (ou outro configurável)
- API externa: [Gutendex](https://gutendex.com/)
- Maven
- IntelliJ IDEA

---

## 🚀 Como executar

1. Clone o repositório:

git clone https://github.com/seu-usuario/literalura.git

2. Acesse o diretório do projeto:

cd literalura

3. Compile e rode com Maven:

./mvnw spring-boot:run

ou se estiver no Windows:

mvnw.cmd spring-boot:run

4. Siga as instruções no console para usar o menu.

Configurações

Banco de dados configurado no application.properties (por padrão H2 em memória).

Para alterar a fonte de dados, configure a URL, usuário e senha no application.properties.


---

## 📚 Observações

O aplicativo busca primeiro no banco de dados local e, se não encontrar, faz a consulta na API Gutendex.

Autores duplicados são evitados pelo nome; livros duplicados são evitados pelo título + idioma + autor.

Caso o autor esteja vivo, anoFalecimento deve ser null para que consultas de autores vivos funcionem corretamente.


---

## ✨ Exemplo de uso

Escolha o número de sua opção:
1 - Buscar livro pelo título
2 - Listar todos os livros registrados
3 - Listar livros por idioma
4 - Listar autores registrados
5 - Listar autores vivos em determinado ano
0 - Sair
Opção: 1
Digite o título do livro: Dracula
----- LIVRO -----
Título: Dracula
Autor: Bram Stoker
Idioma: en
Downloads: 5000


---

## ** Licença

Este projeto está sob a licença MIT. Consulte o arquivo LICENSE para mais informações.

