package cl.casol.backend.tickets.application.port.out;

import cl.casol.backend.tickets.domain.ConteoTickets;
import cl.casol.backend.tickets.domain.TicketsPorUsuario;
import cl.casol.backend.tickets.domain.FiltroTickets;
import cl.casol.backend.tickets.domain.PaginaTickets;
import cl.casol.backend.tickets.domain.Ticket;

import java.util.List;
import java.util.Optional;

/** Persistencia de tickets: guardar, listar y contar. */
public interface TicketRepositoryPort {
    /** Guarda el ticket, etiquetas y comentarios o historial nuevos. */
    Ticket guardar(Ticket ticket);

    /** Detalle completo con etiquetas, comentarios e historial. */
    Optional<Ticket> buscarPorId(Long id);

    /** Id del solicitante, para autorizar sin armar el agregado. */
    Optional<Integer> solicitanteDe(Long ticketId);

    /** Si el comentario es interno; vacío si no pertenece al ticket. */
    Optional<Boolean> comentarioInterno(Long ticketId, Long comentarioId);

    /** Listado paginado, del más reciente al más antiguo. */
    PaginaTickets<Ticket> buscar(FiltroTickets filtro, int pagina, int tamano);

    /** Listado liviano en una consulta, sin descripción. */
    List<ResumenTicketFila> listarLigero(Integer solicitanteId, int limite);

    /** Totales por estado; solicitanteId nulo cuenta todos. */
    ConteoTickets contar(Integer solicitanteId);

    /** Tickets tomados por cada técnico (activos y resueltos), de mayor a menor. */
    List<TicketsPorUsuario> contarPorTecnico();

    /** Siguiente correlativo para el código TK-año-NNNN. */
    int siguienteCorrelativo(int anio);
}
