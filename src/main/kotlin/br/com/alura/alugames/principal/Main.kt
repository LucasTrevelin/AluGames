package org.example.br.com.alura.alugames.principal

import org.example.br.com.alura.alugames.modelo.Gamer
import org.example.br.com.alura.alugames.modelo.Jogo
import org.example.br.com.alura.alugames.servicos.ConsumoApi
import transformarEmIdade
import java.util.*

fun main() {
    var leitura = Scanner(System.`in`)
    var gamer = Gamer.criarGamer(leitura)
    println("Cadastro concluído com sucesso. Dados do gamer:")
    println(gamer)
    println("Idade do gamer: " + gamer.dataNascimento?.transformarEmIdade())
    do {
        println("Digite um cõdigo de jogo para buscar: ")
        val busca = leitura.nextLine()

        val buscaApi = ConsumoApi()
        val informacaoJogo = buscaApi.buscaJogo(busca)

        var meuJogo: Jogo? = null

        val resultado = runCatching {
            meuJogo = Jogo(
                informacaoJogo.info.title,
                informacaoJogo.info.thumb
            )

        }

        resultado.onFailure {
            println("Jogo inexistente. Tente outro id.")
        }

        resultado.onSuccess {
            println("Deseja inserir uma descrição personalizada? S/N")
            val opcao = leitura.nextLine()

            if (opcao.equals("s", true)){
                println(gamer.jogosBuscados)
                println("Insira a descrição personalizada para o jogo:")
                val descricaoPersonalizada = leitura.nextLine()
                meuJogo?.descricao = descricaoPersonalizada
            } else {
                meuJogo?.descricao = meuJogo.titulo
            }
            gamer.jogosBuscados.add(meuJogo)
            println(meuJogo)
        }

      println("Deseja buscar um novo jogo? S/N")
        val resposta = leitura.nextLine()
    } while (resposta.equals("s", true))
    println("Jogos buscados:")
    println(gamer.jogosBuscados)


    println("\nJogos ordenados por título:")
    gamer.jogosBuscados.sortBy {
        it?.titulo
    }
    gamer.jogosBuscados.forEach {
        println("Título: " + it?.titulo)
    }

    val jogosFiltrados = gamer.jogosBuscados.filter {
        it?.titulo?.contains("batman", true) ?: false
    }

    println("j\n Jogos filtrados:")
    println(jogosFiltrados)

    println("Deseja excluir algum jogo da lista original? (S/N)")
    val opcao = leitura.nextLine()
    println("Informe a posição do jogo que deseja excluir:")
    val posicao = leitura.nextInt()
    gamer.jogosBuscados.removeAt(posicao)

    println(gamer.jogosBuscados)

    println("Busca realizada com sucesso! Encerrando o AluGames.")

}