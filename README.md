# 🏨 Sistema de Gestão de Hotel

## 📖 Sobre o Projeto

Este projeto é um sistema de gerenciamento de reservas de hotel desenvolvido em Java para a disciplina de **"Técnicas de Programação Aplicada à Engenharia"**. O objetivo principal foi aplicar na prática os pilares da **Programação Orientada a Objetos (POO)**, como herança, polimorfismo, encapsulamento e abstração.

O sistema possui uma interface de console e permite dois tipos de acesso: **Administrador**, com controle total sobre o hotel, e **Cliente**, para a realização e consulta de reservas.

---

## ✨ Funcionalidades

O sistema oferece um conjunto robusto de funcionalidades para cada tipo de usuário:

### 👨‍💼 Painel do Administrador (`MenuAdministrador.java`)
- **Gestão de Quartos:**
  - Adicionar novos quartos dos tipos `Comum`, `Gold` e `Diamond`.
  - Remover um quarto específico pelo seu código.
  - Remover **todos** os quartos do sistema.
- **Gestão de Clientes:**
  - Listar todos os clientes cadastrados.
  - Remover um cliente específico pelo CPF.
  - Remover **todos** os clientes do sistema.
- **Relatórios e Listagens:**
  - Listar todos os quartos cadastrados, ordenados por código.
  - Consultar as reservas de um cliente específico.
  - Gerar relatórios de desempenho, incluindo:
    - **Relatório de Meses:** Exibe os meses ordenados pelo número de reservas.
    - **Relatório de Quartos:** Mostra os quartos mais reservados e o lucro total gerado por cada um. (O lucro é calculado no momento da reserva, considerando o valor da diária, a duração e uma taxa de 40% da diária para cada hóspede adicional).

- **Persistência de Dados:**
  - Salvar o estado completo do hotel (quartos, clientes e reservas) em um arquivo binário (`.dat`).
  - Carregar os dados a partir de um arquivo binário para restaurar o estado do sistema.

### 👤 Painel do Cliente (`MenuCliente.java`)
- **Cadastro e Acesso:**
  - O sistema verifica se o cliente já possui cadastro através do CPF.
  - Permite o cadastro de novos clientes (nome, CPF, telefone).
- **Gestão de Reservas:**
  - Efetuar uma reserva, escolhendo o quarto, datas e quantidade de hóspedes. O sistema calcula o preço final automaticamente.
  - Cancelar uma reserva existente.
- **Consultas:**
  - Ver as informações e benefícios de cada tipo de quarto (`Comum`, `Gold`, `Diamond`).
  - Listar todos os quartos disponíveis no hotel.
  - Consultar as datas em que um quarto específico já está reservado.
  - Visualizar o histórico de suas próprias reservas e o valor total gasto.

---

## 🏛️ Arquitetura e Conceitos de POO Aplicados

A estrutura do projeto foi pensada para exercitar conceitos fundamentais de Orientação a Objetos:

- **Herança e Abstração:** A classe `Quarto` é `abstract`, definindo um contrato comum para todos os tipos de quarto. As classes `QuartoComum`, `QuartoGold` e `QuartoDiamond` herdam de `Quarto`, especializando seu comportamento. A classe `QuartoDiamond` herda de `QuartoGold`, demonstrando herança multinível.

- **Polimorfismo:** Métodos como `getValorDiarias()`, `getTipo()` e `toString()` são sobrescritos nas subclasses de `Quarto`, permitindo que o sistema trate todos os tipos de quarto de forma genérica, mas executando o comportamento específico de cada um.

- **Encapsulamento:** Todos os atributos das classes de modelo (como `Cliente`, `Reserva`, `Quarto`) são `private`, e o acesso a eles é controlado por meio de métodos `getters`, garantindo a integridade dos dados.

- **Composição e Colaboração de Objetos:** A classe `Reserva` é um excelente exemplo de composição, pois é composta por objetos `Cliente` e `Quarto`. Além disso, ela demonstra uma forte colaboração: ao ser instanciada, a `Reserva` não apenas calcula o valor total da estadia, mas também atualiza imediatamente o atributo `totalGerado` do objeto `Quarto` correspondente.

- **Padrão de Projeto Singleton:** A classe `Hotel` implementa o padrão Singleton (`Hotel.getHotel()`). Isso garante que exista apenas **uma única instância** do hotel em todo o sistema, centralizando o controle de todos os dados (listas de quartos, clientes e reservas).

- **Uso de APIs Nativas:** O projeto utiliza a API `java.time` (especificamente `LocalDate`) para realizar o cálculo da data de checkout de forma segura e robusta, somando a duração da estadia à data de início (`dataEntrada.plusDays(quantidadeDias)`).

- **Serialização de Objetos:** A funcionalidade de salvar e carregar dados utiliza a interface `Serializable`, permitindo que o objeto `Hotel` e todos os seus dados associados sejam convertidos em um fluxo de bytes e gravados em arquivo.

---

## 📂 Estrutura do Projeto

O código-fonte está organizado nas seguintes classes principais:

- `Hotel.java`: Classe central que utiliza o padrão Singleton para gerenciar as listas de quartos, clientes e reservas.
- `MenuAdministrador.java`: Interface de console para as funcionalidades do administrador.
- `MenuCliente.java`: Interface de console para as funcionalidades do cliente.
- `Cliente.java`: Classe de modelo que representa um cliente.
- `Reserva.java`: Classe de modelo que representa uma reserva, vinculando um `Cliente` a um `Quarto` e contendo a lógica de cálculo de datas e preços.
- `Quarto.java`: Classe abstrata base para os tipos de quarto.
- `QuartoComum.java`, `QuartoGold.java`, `QuartoDiamond.java`: Subclasses que representam os tipos específicos de quarto.
- `ContadorMes.java`: Classe utilitária para auxiliar na geração de relatórios mensais.