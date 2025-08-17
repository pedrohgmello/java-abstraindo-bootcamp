package pedrohgmello.com.github.domain;

import java.time.LocalDate;

public class Mentoria extends Conteudo {
    private LocalDate data;

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String toString(){
        return "{" +
                "\"titulo\":\"" + getTitulo() + "\"," +
                "\"descricao\":\"" + getDescricao() + "\"," +
                "\"data\":\"" + data.toString() + "\"" +
                "}";
    }

    @Override
    public double calcularXp() {
        return XP_PADRAO + 20d;
    }
}
