package vistas;

import dao.UsuarioDAO;
import vo.Usuario;

public class App {
    public static void main(String[] args) {
        Usuario usuario = new Usuario();
        usuario.setNombre("Pedro");
        usuario.setEmail("pedro@mail.com");

        UsuarioDAO usuarioDAO = new UsuarioDAO();
        usuarioDAO.registrarUsuario(usuario);

        System.out.println("Usuario registrado.");
    }
}
