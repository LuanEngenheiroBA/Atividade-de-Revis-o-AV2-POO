package acervo;

public class Livro extends ItemAcervo implements Emprestavel {
    private String autor;
    private boolean emprestado;

    public Livro(String titulo, String autor) {
        super(titulo);
        this.autor = autor;
        this.emprestado = false;
    }

    @Override
    public String descricao() {
        String estado = emprestado ? " [Emprestado]" : " [Disponível]";
        return "Livro: \"" + getTitulo() + "\" - Autor: " + autor + estado;
    }

    @Override
    public boolean emprestar() {
        if (emprestado) {
            return false;
        }
        emprestado = true;
        return true;
    }

    @Override
    public void devolver() {
        emprestado = false;
    }

    @Override
    public boolean isEmprestado() {
        return emprestado;
    }
}