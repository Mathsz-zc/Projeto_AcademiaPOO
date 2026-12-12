package Academia;

import java.time.*;
import java.util.ArrayList;
import java.util.List;
import static java.time.temporal.ChronoUnit.DAYS;

/**
 * Regras de negócio do agendamento: prazos de confirmação e cancelamento
 * e verificação de vagas. Único lugar onde essas regras ficam.
 *
 * @author mathe
 */
public class RegrasAgendamento {

    /**
     * Construtor vazio: os metodos sao estaticos.
     */
    public RegrasAgendamento() {
    }

    /**
     * Dias minimos antes da aula para confirmar o agendamento.
     */
    private static final int DIAS_CONFIRMAR = 5;
    /**
     * Dias minimos antes da aula para cancelar com reembolso de 50%.
     */
    private static final int DIAS_ESTORNO = 3;

    /**
     * Confirmação permitida até 5 dias corridos antes do INÍCIO do período (diária ou mensal).
     *
     * @param ag agendamento
     * @return true se ainda estiver no prazo
     */
    public static boolean podeConfirmar(Agendamento ag) {
        return DAYS.between(LocalDate.now(), ag.getDataAgendada().toLocalDate()) >= DIAS_CONFIRMAR;
    }

    /**
     * IDs dos agendamentos preliminares que passaram do prazo de confirmação.
     *
     * @return lista com os ids dos agendamentos vencidos
     */
    public static List<String> verificarPrazoAuto() {
        List<String> vencidos = new ArrayList<>();
        for (Agendamento ag : InterfaceGerenciarAgendamentos.arrayAgendamento) {
            if (ag.getPreliminar() && !podeConfirmar(ag)) {
                vencidos.add(ag.getId());
            }
        }
        return vencidos;
    }

    /**
     * Prazo de cancelamento manual.
     * return 1 = cancela sem estorno, 0 = cancela com estorno de 50%, -1 = não encontrado.
     * Preliminar nunca foi cobrado (sem estorno). Confirmado tem estorno se faltam
     * 3 dias ou mais para o INÍCIO; depois que o período começou (mensal incluso) não há estorno.
     *
     * @param ID id do agendamento
     * @return 1 = cancela sem reembolso, 0 = cancela com reembolso de 50%, -1 = nao encontrado
     */
    public static int verificarPrazoManual(String ID) {
        for (Agendamento ag : InterfaceGerenciarAgendamentos.arrayAgendamento) {
            if (ag.getId().equals(ID)) {
                if (ag.getPreliminar()) {
                    return 1;
                }
                long dias = DAYS.between(LocalDate.now(), ag.getDataAgendada().toLocalDate());
                return dias < DIAS_ESTORNO ? 1 : 0;
            }
        }
        System.out.println("Agendamento nao encontrado");
        return -1;
    }

    /**
     * O período não pode começar no passado.
     *
     * @param ag agendamento
     * @return true se a data de inicio for hoje ou depois
     */
    public static boolean inicioValido(Agendamento ag) {
        return !ag.getDataAgendada().toLocalDate().isBefore(LocalDate.now());
    }

    /**
     * Há vaga em todos os dias do período, na mesma sala e no mesmo horário?
     * Diária olha 1 dia; mensal olha cada dia do mês.
     *
     * @param novo agendamento que se quer adicionar
     * @return true se houver vaga
     */
    public static boolean temVaga(Agendamento novo) {
        if (novo.getSala() == null) {
            return false;
        }
        int capacidade = novo.getSala().getCapacidade();
        for (LocalDate dia = novo.getDataAgendada().toLocalDate();!dia.isAfter(novo.getDataFim()); dia = dia.plusDays(1)) {
            int ocupadas = 0;
            for (Agendamento ag : InterfaceGerenciarAgendamentos.arrayAgendamento) {
                if (ag.getSala().getNome().equals(novo.getSala().getNome())
                        && ag.getDataAgendada().getHour() == novo.getDataAgendada().getHour()
                        && ag.cobre(dia)) {
                    ocupadas++;
                }
            }
            if (ocupadas >= capacidade) {
                return false;
            }
        }
        return true;
    }

    /**
     * Representacao em texto do objeto.
     *
     * @return texto com os dados do objeto
     */
    @Override
    public String toString() {
        return "RegrasAgendamento{diasConfirmar=" + DIAS_CONFIRMAR + ", diasEstorno=" + DIAS_ESTORNO + '}';
    }
    
}
