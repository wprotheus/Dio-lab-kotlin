package br.dev.olimpus
enum class Nivel { BASICO, INTERMEDIARIO, DIFICIL }

data class Usuario(val nome: String)

data class ConteudoEducacional(
    var nome: String,
    val duracao: Int = 60,
    val nivel: Nivel = Nivel.BASICO)

data class Formacao(
    val nome: String,
    val nivel: Nivel,
    var conteudos: List<ConteudoEducacional>
) {

    val inscritos = mutableListOf<Usuario>()
    
    fun matricular(usuario: Usuario) {
        if (inscritos.contains(usuario)){
            println("Usuário ${usuario.nome} já está matriculado na formação \"$nome\".")
        }
        else{
            inscritos.add(usuario)
            println("Usuário ${usuario.nome} matriculado com sucesso na formação \"$nome\".")
        }
    }
}

fun main() {
    val kotlinBasico = ConteudoEducacional(
        nome = "Introdução ao Kotlin",
        duracao = 90,
        nivel = Nivel.BASICO
    )

    val colecoesKotlin = ConteudoEducacional(
        nome = "Coleções em Kotlin",
        duracao = 120,
        nivel = Nivel.INTERMEDIARIO
    )

    val corrotinasKotlin = ConteudoEducacional(
        nome = "Corrotinas com Kotlin",
        duracao = 180,
        nivel = Nivel.DIFICIL
    )

    val formacaoKotlinDeveloper = Formacao(
        nome = "Formação Kotlin Developer",
        nivel = Nivel.INTERMEDIARIO,
        conteudos = listOf(kotlinBasico, colecoesKotlin, corrotinasKotlin)
    )

    val alunoNeto = Usuario("Neto")
    val alunoParreira = Usuario("Parreira")
    val alunoBatista = Usuario("Batista")
    val alunoWvehuiah = Usuario("Wvehuiah")

    println("\n**** Alunos Matriculados ****\n")
    
    formacaoKotlinDeveloper.matricular(alunoNeto)
    formacaoKotlinDeveloper.matricular(alunoBatista)
    formacaoKotlinDeveloper.matricular(alunoWvehuiah)
    formacaoKotlinDeveloper.matricular(alunoNeto)

    println("\n**** Detalhes da Formação ****\n")
    println("Nome: ${formacaoKotlinDeveloper.nome}")
    println("Nível: ${formacaoKotlinDeveloper.nivel}")
    println("Conteúdo:")
    formacaoKotlinDeveloper.conteudos.forEach { conteudo ->
        println("-> ${conteudo.nome} - ${conteudo.duracao} minutos.")
    }
    println("Alunos Matriculados:")
    formacaoKotlinDeveloper.inscritos.forEach { usuario ->
        println("-> ${usuario.nome}")
    }

    val formacaoBasicaKotlin = Formacao(
        nome = "Kotlin para Iniciantes",
        nivel = Nivel.BASICO,
        conteudos = listOf(kotlinBasico)
    )

    formacaoBasicaKotlin.matricular(alunoParreira)
    formacaoBasicaKotlin.matricular(alunoNeto)

    println("\n**** Resumo Formações ****\n")
    println("Formação: ${formacaoKotlinDeveloper.nome} -> ${formacaoKotlinDeveloper.inscritos.size} inscritos.")
    println("Formação: ${formacaoBasicaKotlin.nome} -> ${formacaoBasicaKotlin.inscritos.size} inscritos.")

}