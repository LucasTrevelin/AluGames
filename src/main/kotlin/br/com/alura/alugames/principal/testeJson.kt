package org.example.br.com.alura.alugames.principal

import org.example.br.com.alura.alugames.servicos.ConsumoApi

fun main () {
    val consumo = ConsumoApi();
    val listaGamers = consumo.buscaGamers()

    println(listaGamers)
}