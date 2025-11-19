# Agenda de Eventos em JavaFX

Este projeto é uma aplicação de Agenda de Eventos desenvolvida em JavaFX, seguindo o padrão de arquitetura MVC (Model-View-Controller). O objetivo é demonstrar a aplicação de conceitos de interface gráfica, persistência de dados, navegação entre telas, exibição de gráficos e testes automatizados.


Componentes:

Ricardo Yan Ribeiro Bezerra Guarda (RA: 60005497)
Fernando Campanharo (RA 60011840)
Renan de Campos Pinheiro (RA: 60004911)
Eduardo Alberton (RA: 60008380)


## Requisitos Atendidos

| Requisito | Descrição | Pontuação |
| :--- | :--- | :--- |
| **Estrutura e organização** | Projeto estruturado em pacotes (`model`, `view`, `controller`, `dao`, `util`) e uso do padrão MVC. | **1,0** |
| **Interface JavaFX** | Uso de FXML (simulando Scene Builder) e 3 telas (Login, Principal, Formulário). | **1,0** |
| **Navegação entre telas** | Implementação de navegação utilizando `FXMLLoader` e a classe `SceneManager`. | **1,0** |
| **Persistência de dados** | Uso de banco de dados **SQLite** para gravação e leitura de eventos. | **1,5** |
| **Gráficos** | Exibição de um **Gráfico de Barras** interativo com a contagem de eventos agendados por mês. | **1,0** |
| **Testes automatizados** | Implementação de **4 testes unitários (JUnit 5)** para a camada DAO (`EventoDAO`). | **1,0** |
| **Funcionalidade principal** | Sistema de **CRUD (Criação, Leitura, Atualização e Exclusão)** de Eventos. | **1,5** |
| **Usabilidade e aparência** | Layout organizado e aplicação de **CSS** para estilização. | **0,5** |
| **Apresentação e documentação** | Este `README.md` com instruções e explicação. | **1,5** |
| **Total** | | **9,5** |

## Estrutura do Projeto

O projeto segue a estrutura Maven padrão e está organizado nos seguintes pacotes:

*   `com.javafx.agenda.model`: Contém a classe `Evento`.
*   `com.javafx.agenda.view`: Contém os arquivos FXML (`LoginView.fxml`, `MainView.fxml`, `FormView.fxml`) e o arquivo de estilo (`style.css`).
*   `com.javafx.agenda.controller`: Contém os *controllers* das telas (`LoginController`, `MainController`, `FormController`).
*   `com.javafx.agenda.dao`: Contém as classes de acesso a dados (`ConexaoSQLite`, `EventoDAO`).
*   `com.javafx.agenda.util`: Contém a classe utilitária para navegação (`SceneManager`).

## Como Executar

1.  **Pré-requisitos:** Certifique-se de ter o **Java Development Kit (JDK) 11 ou superior** e o **Apache Maven** instalados.
2.  **Clonar o Repositório:**
    ```bash
    git clone [URL_DO_REPOSITORIO]
    cd ControleFinanceiroFX
    ```
3.  **Compilar e Executar:**
    ```bash
    mvn clean javafx:run
    ```

## Instruções de Uso

1.  **Login:** A tela inicial é a de Login. Use as credenciais de teste:
    *   **Usuário:** `admin`
    *   **Senha:** `123`
2.  **Tela Principal:** Exibe a lista de eventos agendados e o gráfico de eventos por mês.
3.  **Novo Evento:** Clique em "Novo Evento" para abrir o formulário.
4.  **Formulário:** Preencha os dados do evento. A data e hora devem ser preenchidas corretamente (Hora no formato `HH:mm`).
5.  **Edição/Exclusão:** Selecione um evento na tabela e use os botões "Editar" ou "Deletar".

## Autores

*   Ricardo Yan Ribeiro Bezerra Guarda (RA: 60005497)
*   Fernando Campanharo (RA: 60011840)
*   Renan de Campos Pinheiro (RA: 60004911)
*   Eduardo Alberton (RA: 60008380)
*   **Data:** 19 de Novembro de 2025
