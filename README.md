# Sistema de Biblioteca | library System
---
Sistema de biblioteca para treinar as boas práticas de Java, sendo, (OOP, Generics, Interface, MVC + Service e SRP
(**Single Responsibility Principle**) para uma arquitetura clean code.


![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)

## Funcionalidades
---

- Cadastrar usuários
- Listar livros cadastrados
- Pesquisar livro por ID
- Pegar livro emprestado
- Devolver livro

## Arquitetura em camadas
---
A aplicacao segue arquitetura em camadas para manter responsabilidades separadas e facilitar manutencao.



```notepad
library/
  controller/ # - Gestão do service e model para o usuário - #
  model/ #- entidades das classes - #
  service/ # - Regras de negócios - #
  view/ # - Vizualição do terminal - #
  Main.java # - Classe padrão para executar o projeto - #
  
```
## Tecnologia utilizada

---

- Java 17
## Ferramentas de suporte
---

- VS Code ou IntelliJ IDEA (suporte recomendado)
## Conclusão
Sistema feito para colocar em prática as regras de OOP e arquitetura clean. 



