// src/modelo/Emprestavel.java
package modelo;

public interface Emprestavel {
    void emprestar();
    void devolver();
    boolean isDisponivel();
}