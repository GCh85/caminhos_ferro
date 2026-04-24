# 🚂 Sistema de gestão de Caminhos de Ferro

[![Java](https://img.shields.io/badge/Java-22-ED8B00?style=flat&logo=openjdk)](https://www.java.com/)
[![Maven](https://img.shields.io/badge/Maven-3.9-C71A36?style=flat&logo=apache-maven)](https://maven.apache.org/)
[![License](https://img.shields.io/badge/License-Academic-blue?style=flat)](LICENSE)

> **Projeto Final UC00603 - Programação Orientada a Objetos**

Sistema de gestão de caminhos de ferro em Java, desenvolvido com arquitetura em camadas (Core/App). Permite gerir passageiros, serviços de comboio, estações e itinerários.

---

## 📋 Índice

- [Funcionalidades](#-funcionalidades)
- [Arquitetura](#-arquitetura)
- [Tecnologias](#-tecnologias)
- [Estrutura do Projeto](#-estrutura-do-projeto)
- [Início Rápido](#-início-rápido)
- [Configuração](#-configuração)
- [Desenvolvimento Local](#-desenvolvimento-local)
- [Testes](#-testes)
- [Contribuição](#-contribuição)
- [Licença](#-licença)

---

## ✨ Funcionalidades

### Gestão de Passageiros
- 📝 Registo de passageiros (Nome, Data de Nascimento)
- 📋 Listagem por nome, idade ou valor gasto
- 🔍 Pesquisa por nome (substring)
- ✏️ Alteração de dados
- 🏷️ Categorias: Normal, Frequente, Especial

### Serviços e Estações
- 🚆 Importação de serviços de ficheiros `.import`
- 🚉 Listagem de estações ordenadas alfabeticamente
- 🔍 Filtragem por estação de origem, destino ou passagem
- 📄 Detalhe de serviços (segmentos, horários, preços)

### Itinerários
- 📋 Registo de itinerários por passageiro
- 🛤️ Consulta de itinerários por cliente

### Interface CLI
- 🎮 Menus interativos em consola
- 📁 Importação/exportação de dados

---

## 🏗️ Arquitetura

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                              APP (Consola)                                  │
│                     atec.poo.cferro.app                                     │
│  ┌──────────────┐  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐        │
│  │   Menus      │  │  Comandos   │  │   Labels    │  │  Exceptions │        │
│  │              │  │             │  │             │  │             │        │
│  │ • Passageiros│  │ • DoRegist  │  │ Mensagens   │  │ AppNoSuch...│        │
│  │ • Servicos   │  │ • DoShow... │  │ (PT/EN)     │  │ AppBad...   │        │
│  │ • Itinerarios│  │ • DoSearch  │  │             │  │             │        │
│  └──────────────┘  └─────────────┘  └─────────────┘  └─────────────┘        │
└───────────────────────────────────┬─────────────────────────────────────────┘
                                    │ Interface (UI)
                                    ▼
┌─────────────────────────────────────────────────────────────────────────────┐
│                        UI (Interface CLI)                                   │
│                   atec.poo.ui                                               │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐         │
│  │   Dialogo   │  │    Menu     │  │    Ler...   │  │  Exceptions │         │
│  │             │  │             │  │ LerString   │  │             │         │
│  │ • request   │  │ • titulo    │  │ LerInteiro  │  │             │         │
│  │   (String,  │  │ • opcoes    │  │ LerData     │  │             │         │
│  │    Int, ...)│  │             │  │ LerDouble   │  │             │         │
│  └─────────────┘  └─────────────┘  └─────────────┘  └─────────────┘         │
└───────────────────────────────────┬─────────────────────────────────────────┘
                                    │
                                    ▼
┌─────────────────────────────────────────────────────────────────────────────┐
│                           CORE (Lógica de Negócio)                          │
│                    atec.poo.cferro.core                                     │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐         │
│  │  Entidades  │  │   Serviços  │  │   Gestão    │  │   Ficheiros │         │
│  │             │  │             │  │             │  │             │         │
│  │ • Passageiro│  │ • Bilheteira│  │ • Caminho   │  │ • importFile│         │
│  │ • Servico   │  │             │  │   Ferro     │  │ • exportFile│         │
│  │ • Segmento  │  │             │  │             │  │             │         │
│  │ • Estacao   │  │             │  │             │  │             │         │
│  └─────────────┘  └─────────────┘  └─────────────┘  └─────────────┘         │
│                                                                             │
│  HashMap<Integer, Passageiro>     HashMap<Integer, Servico>                 │
│  HashMap<String, Estacao>                                                   │
└─────────────────────────────────────────────────────────────────────────────┘
```

---

## 🛠️ Tecnologias

| Tecnologia | Versão | Finalidade |
|------------|--------|------------|
| **Java** | 22 | Linguagem principal |
| **Maven** | 3.9 | Gestão de dependências e build |
| **JUnit** | 5 | Testes unitários |
| **Maven Plugins** | - | Compilação e packaging |

---

## 🚀 Estrutura do Projeto

```
ProjetoFinal_Java/
├── caminhos-de-ferro/              # Módulo principal
│   ├── core/                       # Lógica de negócio
│   │   ├── src/main/java/
│   │   │   └── atec/poo/cferro/core/
│   │   │       ├── Passageiro.java
│   │   │       ├── Servico.java
│   │   │       ├── Segmento.java
│   │   │       ├── Estacao.java
│   │   │       ├── Bilheteira.java
│   │   │       └── CaminhoFerro.java
│   │   └── pom.xml
│   │
│   ├── app/                        # Aplicação (menus e comandos)
│   │   ├── src/main/java/
│   │   │   └── atec/poo/cferro/app/
│   │   │       ├── App.java             # Ponto de entrada
│   │   │       ├── main/                # Menu principal
│   │   │       ├── passageiros/        # Gestão de passageiros
│   │   │       ├── servicos/           # Gestão de serviços
│   │   │       ├── itinerarios/        # Gestão de itinerários
│   │   │       └── exceptions/        # Exceções da app
│   │   └── pom.xml
│   │
│   └── pom.xml                     # Parent POM
│
├── cli-user-interface/            # Interface CLI reutilizável
│   ├── src/main/java/
│   │   └── atec/poo/ui/
│   │       ├── Dialogo.java
│   │       ├── Menu.java
│   │       ├── LerString.java
│   │       ├── LerInteiro.java
│   │       ├── LerData.java
│   │       ├── LerDouble.java
│   │       └── ...
│   └── pom.xml
│
├── pom.xml                         # Parent POM (root)
├── README.md
└── LICENSE
```

---

## ⚡ Início Rápido

### Pré-requisitos

- **Java Development Kit (JDK)** 22
- **Apache Maven** 3.9+
- Git

### Compilar e Executar

```bash
# 1. Clonar o repositório
git clone https://github.com/teu-usuario/projeto-final-java.git
cd projeto-final-java

# 2. Compilar o projeto
mvn clean install

# 3. Executar a aplicação
mvn exec:java -pl app -Dexec.mainClass="atec.poo.cferro.app.App"
```

### Scripts de Build

```bash
# Compilar todos os módulos
mvn clean compile

# Criar JAR executável
mvn package

# Executar testes
mvn test

# Limpar build
mvn clean
```

---

## ⚙️ Configuração

### Estrutura de Packages

```
atec.poo.cferro
├── core                    # Modelo e lógica de negócio
│   ├── Passageiro          # Entidade passageiro
│   ├── Servico             # Serviço de comboio
│   ├── Segmento            # Segmento entre estações
│   ├── Estacao             # Estação
│   ├── Bilheteira          # Gestão de passageiros
│   └── CaminhoFerro        # Fachada principal
│
├── app                     # Aplicação
│   ├── App.java            # Main
│   ├── main/               # Menu principal
│   ├── passageiros/        # Comandos passageiros
│   ├── servicos/           # Comandos serviços
│   ├── itinerarios/        # Comandos itinerários
│   └── exceptions/        # Exceções
│
└── ui (cli-user-interface) # Interface CLI
```

### Imports de Ficheiros

O sistema importa dados de ficheiros `.import` com o formato:

```
PASSENGER
id,nome,dataNascimento,categoria

SERVICE
id,precoTotal
origem,horaOrigem,destino,horaDestino,preco,duracao
origem,horaOrigem,destino,horaDestino,preco,duracao
...
```

---

## 💻 Desenvolvimento Local

### Pré-requisitos Adicionais

- IDE (IntelliJ IDEA, Eclipse ou VS Code)
- Java 22 SDK

### Passos

```bash
# 1. Importar projeto para IDE
# IntelliJ: File → Open → selecionar pasta do projeto

# 2. Compilar com Maven
mvn clean install

# 3. Executar
mvn exec:java -pl app -Dexec.mainClass="atec.poo.cferro.app.App"
```

### Configuração na IDE

Para IntelliJ IDEA:
1. File → Project Structure → Project SDK: 22
2. Modules → Adicionar módulos core, app, cli-user-interface
3. Run Configuration → Main class: `atec.poo.cferro.app.App`

---

## 🧪 Testes

### Executar Testes Unitários

```bash
# Executar todos os testes
mvn test

# Executar com relatório
mvn test -DgenerateReports=true
```

### Criar Ficheiros de Teste

```bash
# Criar pasta data se não existir
mkdir -p caminhos-de-ferro/app/data

# Criar ficheiro de teste (exemplo)
# Ver formato em Contexto/16 Jan_Context.txt
```

---

## 🔧 Conceitos POO Aplicados

### Encapsulamento
- Atributos privados nas classes de domínio
- Getters/setters controlados
- Validação nos métodos

### Herança
- Comandos (DoRegistUser, DoShowPassengers, etc.) herdam de `Comando`
- Menus especializam menus base

### Coleções e Interfaces
- HashMap para acesso rápido por ID
- ArrayList para ordenação
- Interface `Labels` para mensagens centralizadas

### Exceções
- Exceções personalizadas (AppNoSuchPassengerException, etc.)
- Tratamento em camadas

### Integração de Camadas
- Core: Lógica de negócio
- UI: Interface com utilizador
- App: Orquestração

---

## 📄 Formato dos Ficheiros de Importação

### Passageiros
```
PASSENGER
1,Maria Silva,1990-05-15,NORMAL
2,João Santos,1985-03-22,FREQUENTE
```

### Serviços
```
SERVICE
1001,50.00
Lisboa,09:00,Porto,12:30,50.00,210
Porto,13:00,Braga,14:00,10.00,60
```

---

## 🤝 Contribuição

1. Fork o repositório
2. Criar branch para feature (`git checkout -b feature/nova-funcionalidade`)
3. Commit das alterações (`git commit -m 'Adicionar nova funcionalidade'`)
4. Push para o branch (`git push origin feature/nova-funcionalidade`)
5. Abrir Pull Request

### Convenções de Código

- Seguir convenções de nomenclatura Java
- Usar **packages** organizados por funcionalidade
- Comentários Javadoc para APIs públicas
- Tratar exceções adequadamente

---

## 📄 Licença

Projeto académico desenvolvido para a **UC00603 - Programação Orientada a Objetos**.

---

## 👥 Autores

- **Goncalo** - [@GCh85](https://github.com/GCh85)

---

## 📞 Suporte

Para questões ou sugestões, criar uma [Issue](https://github.com/GCh85/projeto-final-java/issues).

---

<div align="center">

**Made with ☕ for UC00603**

[![Java](https://img.shields.io/badge/Java-22-ED8B00?style=flat&logo=openjdk)](https://www.java.com/)
[![Maven](https://img.shields.io/badge/Maven-3.9-C71A36?style=flat&logo=apache-maven)](https://maven.apache.org/)

</div>