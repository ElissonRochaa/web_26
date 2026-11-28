import { useState } from "react";
import CampusFilter from "../components/CampusFilter";
import EventCard from "../components/EventCard";
import EventDetails from "../components/EventDetails";
import type { Event } from "../types/Event";

interface ListagemEventosProps {
  events: Event[];
  onRegister: (eventId: number) => void;
}

export default function ListagemEventos({
  events,
  onRegister,
}: ListagemEventosProps) {
  const [selectedCampus, setSelectedCampus] = useState<
    "Todos os campi" | "Recife" | "Garanhuns"
  >("Todos os campi");

  // Guardamos só o id: quando a lista é recarregada da API,
  // o modal mostra a versão atualizada do evento (vagas, inscrito...)
  const [selectedEventId, setSelectedEventId] =
    useState<number | null>(null);

  const selectedEvent =
    events.find((event) => event.id === selectedEventId) ?? null;

  const filteredEvents =
    selectedCampus === "Todos os campi"
      ? events
      : events.filter(
          (event) => event.campus === selectedCampus
        );

  return (
    <>
      <main className="events-container">
        <CampusFilter
          selectedCampus={selectedCampus}
          onChange={setSelectedCampus}
        />

        <section className="events-list">
          {filteredEvents.map((event) => (
            <EventCard
              key={event.id}
              event={event}
              onDetails={(e) => setSelectedEventId(e.id)}
              onRegister={onRegister}
            />
          ))}
        </section>

        {filteredEvents.length === 0 && (
          <div className="empty-state">
            Nenhum evento encontrado para este campus.
          </div>
        )}
      </main>

      {selectedEvent && (
        <EventDetails
          event={selectedEvent}
          onClose={() => setSelectedEventId(null)}
          onRegister={onRegister}
        />
      )}
    </>
  );
}
