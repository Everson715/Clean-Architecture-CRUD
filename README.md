# Clean Architecture CRUD com Java e Spring Boot

## 📌 Descrição do Projeto

Este projeto consiste na implementação de um **CRUD (Create, Read, Update, Delete)** utilizando **Java** e **Spring Boot**, estruturado de acordo com os princípios da **Clean Architecture**.  

O principal intuito não é apenas entregar um CRUD funcional, mas **demonstrar domínio técnico**, organização arquitetural, boas práticas de código e separação clara de responsabilidades — pontos fortemente avaliados em contextos acadêmicos, processos seletivos e análises técnicas.

---

## 🎯 Objetivo

O objetivo deste projeto é:

- Demonstrar conhecimento sólido em **Java**
- Aplicar corretamente os conceitos de **Clean Architecture**
- Utilizar o **Spring Boot** como framework de suporte, sem acoplar regras de negócio a ele
- Evidenciar boas práticas como:
  - Inversão de dependência
  - Código desacoplado
  - Domínio rico
  - Arquitetura escalável e testável

Este projeto foi pensado como **portfólio técnico**, não apenas como um exercício básico.

---

## 🧱 Arquitetura Utilizada

A aplicação segue os princípios da **Clean Architecture**, dividindo o sistema em camadas bem definidas:

### 1. **Domain (Domínio)**
Camada central da aplicação.

- Contém as regras de negócio
- Não depende de frameworks
- Não conhece banco de dados, controllers ou Spring

Inclui:
- Entidades
- Value Objects
- Interfaces de repositório
- Exceções de domínio

### 2. **Application (Casos de Uso)**
Responsável por orquestrar as regras de negócio.

- Implementa os casos de uso do sistema
- Depende apenas do domínio
- Define fluxos como criar, buscar, atualizar e remover entidades

### 3. **Infrastructure (Infraestrutura)**
Camada técnica.

- Implementações concretas de repositórios
- Integração com banco de dados (JPA/Hibernate)
- Configurações do Spring

### 4. **Interface / Presentation**
Camada de entrada da aplicação.

- Controllers REST
- DTOs
- Mapeamento de dados de entrada e saída

---

## 🗂 Estrutura do Projeto (visão geral)

```

src/main/java
└── com.seunome.cleanarchitecturecrud
├── domain
├── application
├── infrastructure
└── interfaceadapter

```

Cada camada respeita o **fluxo de dependência de fora para dentro**, conforme definido pela Clean Architecture.

---

## 🚀 Tecnologias Utilizadas

- **Java 17**
- **Spring Boot**
- **Maven**
- **JPA / Hibernate**
- **H2 ou PostgreSQL** (dependendo do ambiente)
- **IntelliJ IDEA**

---

## 🧠 Por que Clean Architecture?

A escolha pela Clean Architecture permite:

- Facilidade de testes
- Evolução do sistema sem impacto em regras de negócio
- Independência de frameworks
- Código mais legível, sustentável e profissional

Essa abordagem é amplamente utilizada em sistemas corporativos e projetos de médio e grande porte.

---

## 📈 Evolução do Projeto

Este projeto foi desenvolvido de forma incremental, respeitando:

- Criação da base do projeto
- Estruturação das camadas
- Implementação progressiva do CRUD
- Clareza arquitetural em cada etapa

---

## 📎 Considerações Finais

Este projeto não tem como foco apenas “funcionar”, mas **ser bem estruturado, legível e tecnicamente correto**.  
Ele reflete uma preocupação real com arquitetura de software e engenharia, indo além de um CRUD tradicional.

---

**Autor:**  
José Everson (Bearzatto)  
Estudante de Engenharia de Software
