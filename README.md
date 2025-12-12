# 📱 Desafio POO – Modelagem e Diagramação do iPhone

Este repositório contém a solução do desafio de **Programação Orientada a Objetos (POO)** proposto pela plataforma DIO, cujo objetivo é modelar, diagramar e implementar um componente inspirado nas funcionalidades apresentadas no lançamento do **iPhone em 2007**.

---

## 🎯 Objetivo do Desafio

Modelar e implementar, utilizando **UML e Java**, um conjunto de funcionalidades do iPhone, divididas em três componentes:

- 🎵 **Reprodutor Musical**
- 📞 **Aparelho Telefônico**
- 🌐 **Navegador na Internet**

O desafio inclui:

✔ Criar um **diagrama UML** representando classes e interfaces  
✔ Implementar as interfaces e a classe `iPhone` em Java  
✔ Organizar o código em um projeto simples e funcional  

---

## 📐 Diagrama UML

Diagrama construído na sintaxe **Mermaid**, compatível com Markdown e GitHub:

```mermaid
classDiagram
    direction LR

    interface ReprodutorMusical {
        +tocar()
        +pausar()
        +selecionarMusica(String musica)
    }

    interface AparelhoTelefonico {
        +ligar(String numero)
        +atender()
        +iniciarCorreioVoz()
    }

    interface NavegadorInternet {
        +exibirPagina(String url)
        +adicionarNovaAba()
        +atualizarPagina()
    }

    class iPhone {
    }

    iPhone ..|> ReprodutorMusical
    iPhone ..|> AparelhoTelefonico
    iPhone ..|> NavegadorInternet
