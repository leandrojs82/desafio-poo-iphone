package com.leandro;

public class Main {
    public static void main(String[] args) {

        iPhone iphone = new iPhone();

        // Teste Reprodutor Musical
        iphone.selecionarMusica("Imagine - John Lennon");
        iphone.tocar();
        iphone.pausar();

        // Teste Telefone
        iphone.ligar("99999-9999");
        iphone.atender();
        iphone.iniciarCorreioVoz();

        // Teste Navegador
        iphone.exibirPagina("https://www.apple.com");
        iphone.adicionarNovaAba();
        iphone.atualizarPagina();

    }
}