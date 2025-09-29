package ar.edu.unlam.pb2.dominio;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private Inventario inventario;
    private List<Usuario> usuarios;

    public Biblioteca() {
        this.inventario = new Inventario();
        this.usuarios = new ArrayList<>();
    }

    public void registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public Inventario getInventario() {
        return inventario;
    }
}
