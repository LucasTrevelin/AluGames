import org.example.br.com.alura.alugames.modelo.Gamer

fun main() {
    val gamer1 = Gamer("Lucas", "lucastreve@gmail.com")
    val gamer2 = Gamer("Amanda", "amanda.c.p.o@hotmail.com", "12/09/1992", "amanda_bagaceira")

    println(gamer1)
    println(gamer2)

    gamer1.let {
        it.dataNascimento = "27/02/1991"
        it.usuario = "AbuLTre"
    }.also{
        println(gamer1.idInterno)
    }

    println(gamer1)
}