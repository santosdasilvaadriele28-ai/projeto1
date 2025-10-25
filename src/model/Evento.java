package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Evento {
    private String nome;
    private String endereco;
    private CategoriaEvento categoria;
    private LocalDateTime horario;
    private String descricao;

    public Evento(String nome, String endereco, CategoriaEvento categoria, LocalDateTime horario, String descricao) {
        this.nome = nome;
        this.endereco = endereco;
        this.categoria = categoria;
        this.horario = horario;
        this.descricao = descricao;
    }

    public String getNome() { return nome; }
    public String getEndereco() { return endereco; }
    public CategoriaEvento getCategoria() { return categoria; }
    public LocalDateTime getHorario() { return horario; }
    public String getDescricao() { return descricao; }

    public boolean estaOcorrendo() {
        LocalDateTime agora = LocalDateTime.now();
        return horario.isBefore(agora.plusHours(2)) && horario.isAfter(agora.minusHours(2));
    }

    public boolean jaOcorreu() {
        return horario.isBefore(LocalDateTime.now());
    }

    @Override
    public String toString() {
        return String.format("Evento: %s | Categoria: %s | Local: %s | Data/Hora: %s | %s",
                nome,
                categoria,
                endereco,
                horario.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")),
                descricao);
    }

    public String toDataString() {
        return nome + ";" + endereco + ";" + categoria + ";" +
                horario.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME) + ";" + descricao;
    }

    public static Evento fromDataString(String data) {
        String[] partes = data.split(";");
        return new Evento(
                partes[0],
                partes[1],
                CategoriaEvento.valueOf(partes[2]),
                LocalDateTime.parse(partes[3]),
                partes[4]
        );
    }
}
