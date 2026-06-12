# Controle de Frequência Escolar com IA - Backend (Spring Boot)

Este projeto contém o backend da Fase 2 do sistema de **Controle de Frequência Escolar por Reconhecimento Facial**. Ele foi desenvolvido em Java utilizando o framework Spring Boot e tem como objetivo principal demonstrar a aplicação prática de padrões arquiteturais e princípios de design orientados a objetos.

## 🎯 Objetivos do Projeto
- **Arquitetura MVC (Model-View-Controller):** O projeto está estritamente dividido em Models (entidades), Views (representadas pelas requisições/respostas REST via JSON) e Controllers (gerenciadores de rotas).
- **Princípios SOLID:** Aplicação de responsabilidade única nos serviços (`Services`), inversão de dependência através de injeção de dependência (`@Autowired`), e substituição de Liskov.
- **Padrões de Projeto (GoF):**
  - **Strategy:** Implementado no algoritmo de reconhecimento facial, permitindo plugar facilmente uma IA real sem afetar as regras de negócio da catraca. O projeto usa atualmente um `MockReconhecimentoStrategy` para testes.
  - **Singleton:** Aplicado ao controle de hardware simulado (catraca), garantindo que exista apenas uma instância que controla a porta de entrada da instituição.

## 🚀 Tecnologias Utilizadas
- Java 17
- Spring Boot 3
- Spring Data JPA
- Banco de Dados H2 (Em Memória)
- Maven

## 👨‍🎓 Alunos Responsáveis
Este projeto foi desenvolvido como requisito acadêmico para a disciplina de Programação Orientada a Objetos pelos alunos:
- **João Emanuel Melo Barbosa Santos**
- **Miguel Augusto Lima de Oliveira**

## ⚙️ Como Executar
1. Certifique-se de ter o Java 17+ e o Maven instalados na sua máquina.
2. Clone o repositório.
3. No terminal, acesse a pasta raiz do projeto e execute:
   ```bash
   mvn spring-boot:run
   ```
4. A API estará rodando localmente em `http://localhost:8080`.
5. Utilize o arquivo `postman_collection.json` incluído neste repositório para testar os endpoints via Postman.
