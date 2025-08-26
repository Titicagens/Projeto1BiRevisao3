import entidades.Profissional
import entidades.Servico
import enumeradores.Ferramentas
import enumeradores.Setor
import enumeradores.Sexo

fun main() {
    val instalacao : Servico = Servico(
        ferramentas = Ferramentas.ALICATE,
        Profissional(
            nome = "Airton Senna",
            cpf = 1234566789,
            sexo = Sexo.MASCULINO,
            idade = 28,
            salario  = "1800".toBigDecimal(),
            telefone = 757493902,
            função = "instalador",
            experiencia = "Alta",
            setor = Setor.MONTAGEM
        ),

        100.50,
        "moto",
        "serviço simples",
        "Incluída",
        "Sim",
        "Excelente",
        155.0)
}