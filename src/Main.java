import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {

        // Data atual do momento em que o exercício está sendo executado
        LocalDateTime agora = LocalDateTime.now();

        // Converte o dia atual para o enum criado
        DiaDaSemana diaAtual = converterDiaDaSemana(agora.getDayOfWeek());

        // Cria o evento com a data atual
        Evento evento = new Evento("Estudo de Java", agora, diaAtual);

        System.out.println("=== EVENTO ORIGINAL ===");
        evento.exibirEvento();

        // Adiciona 5 dias à data do evento
        LocalDateTime novaDataHora = evento.getDataHora().plusDays(5);
        evento.setDataHora(novaDataHora);
        evento.setDiaDaSemana(converterDiaDaSemana(novaDataHora.getDayOfWeek()));

        System.out.println("\n=== EVENTO APÓS ADICIONAR 5 DIAS ===");
        evento.exibirEvento();

        // Fuso local do sistema
        ZoneId fusoLocal = ZoneId.systemDefault();

        // Fusos pedidos no exercício
        ZoneId fusoSaoPaulo = ZoneId.of("America/Sao_Paulo");
        ZoneId fusoGMT = ZoneId.of("GMT");

        // Associa a data/hora do evento ao fuso local e converte
        ZonedDateTime dataLocal = evento.getDataHora().atZone(fusoLocal);
        ZonedDateTime dataSaoPaulo = dataLocal.withZoneSameInstant(fusoSaoPaulo);
        ZonedDateTime dataGMT = dataLocal.withZoneSameInstant(fusoGMT);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss z");

        System.out.println("\n=== DATAS CONVERTIDAS ===");
        System.out.println("São Paulo: " + dataSaoPaulo.format(formatter));
        System.out.println("GMT: " + dataGMT.format(formatter));
    }

    public static DiaDaSemana converterDiaDaSemana(DayOfWeek dayOfWeek) {
        switch (dayOfWeek) {
            case MONDAY:
                return DiaDaSemana.SEGUNDA;
            case TUESDAY:
                return DiaDaSemana.TERÇA;
            case WEDNESDAY:
                return DiaDaSemana.QUARTA;
            case THURSDAY:
                return DiaDaSemana.QUINTA;
            case FRIDAY:
                return DiaDaSemana.SEXTA;
            case SATURDAY:
                return DiaDaSemana.SÁBADO;
            case SUNDAY:
                return DiaDaSemana.DOMINGO;
            default:
                throw new IllegalArgumentException("Dia inválido.");
        }
    }
}