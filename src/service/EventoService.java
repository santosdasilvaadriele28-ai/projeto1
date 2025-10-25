package service;

import model.Evento;
import model.CategoriaEvento;
import util.FileManager;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class EventoService {
    private List<Evento> eventos;
    private static final String FILE_PATH = "events.data";

    public EventoService() {
        eventos = FileManager.carregarEventos(FILE_PATH);
    }

    public void cadastrarEvento(Evento evento) {
        eventos.add(evento);
        FileManager.salvarEventos(FILE_PATH, eventos);
        System.out.println("Evento cadastrado com sucesso!");
    }

    public void listarEventos() {
        if (eventos.isEmpty()) {
            System.out.println("Nenhum evento cadastrado.");
            return;
        }

        eventos.stream()
                .sorted(Comparator.comparing(Evento::getHorario))
                .forEach(System.out::println);
    }

    public Evento buscarPorNome(String nome) {
        for (Evento e : eventos) {
            if (e.getNome().equalsIgnoreCase(nome)) {
                return e;
            }
        }
        return null;
    }

    public void listarEventosOcorrendo() {
        System.out.println("\nEventos ocorrendo agora:");
        eventos.stream()
                .filter(Evento::estaOcorrendo)
                .forEach(System.out::println);
    }

    public void listarEventosPassados() {
        System.out.println("\nEventos já ocorridos:");
        eventos.stream()
                .filter(Evento::jaOcorreu)
                .forEach(System.out::println);
    }

    public List<Evento> getEventos() {
        return eventos;
    }
}
