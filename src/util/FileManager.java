package util;

import model.Evento;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class FileManager {

    public static List<Evento> carregarEventos(String path) {
        List<Evento> eventos = new ArrayList<>();
        File file = new File(path);

        if (!file.exists()) return eventos;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            eventos = reader.lines()
                    .filter(line -> !line.trim().isEmpty())
                    .map(Evento::fromDataString)
                    .collect(Collectors.toList());
        } catch (IOException e) {
            System.out.println("Erro ao carregar eventos: " + e.getMessage());
        }

        return eventos;
    }

    public static void salvarEventos(String path, List<Evento> eventos) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            for (Evento e : eventos) {
                writer.write(e.toDataString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar eventos: " + e.getMessage());
        }
    }
}
