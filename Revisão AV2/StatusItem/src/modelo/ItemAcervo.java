// src/modelo/ItemAcervo.java
package modelo;

public class ItemAcervo {
    private String titulo;
    private StatusItem status;

    public ItemAcervo(String titulo) {
        this.titulo = titulo;
        this.status = StatusItem.DISPONIVEL;
    }

    public String getTitulo() {
        return titulo;
    }

    public StatusItem getStatus() {
        return status;
    }

    protected void setStatus(StatusItem status) {
        this.status = status;
    }

    public String descricao() {
        return titulo + " [" + status + "]";
    }
}