package com.cineia.service;

import com.cineia.model.Usuario;
import com.cineia.persistence.JsonDAO;
import com.cineia.utils.Validaciones;

import java.util.List;
import java.util.Optional;

public class AuthService {
    private final JsonDAO dao;
    private Usuario usuarioActual;

    public AuthService(JsonDAO dao) {
        this.dao = dao;
    }

    public boolean registrarUsuario(String id, String nombre, String correo, String password) {
        List<Usuario> usuarios = dao.loadUsers();
        
        if (usuarios.stream().anyMatch(u -> u.getId().equals(id))) {
            return false;
        }

        if (usuarios.stream().anyMatch(u -> u.getCorreo().equals(correo))) {
            return false;
        }

        if (!Validaciones.emailValido(correo)) {
            return false;
        }

        Usuario nuevoUsuario = new Usuario(id, nombre, correo, password);
        usuarios.add(nuevoUsuario);
        dao.saveUsers(usuarios);
        return true;
    }

    public boolean iniciarSesion(String id, String password) {
        List<Usuario> usuarios = dao.loadUsers();
        Optional<Usuario> usuarioOpt = usuarios.stream()
                .filter(u -> u.getId().equals(id) && u.verificarPassword(password))
                .findFirst();

        if (usuarioOpt.isPresent()) {
            usuarioActual = usuarioOpt.get();
            return true;
        }
        return false;
    }

    public boolean eliminarCuenta(String id, String password) {
        List<Usuario> usuarios = dao.loadUsers();
        Optional<Usuario> usuarioOpt = usuarios.stream()
                .filter(u -> u.getId().equals(id) && u.verificarPassword(password))
                .findFirst();

        if (usuarioOpt.isPresent()) {
            usuarios.remove(usuarioOpt.get());
            dao.saveUsers(usuarios);
            usuarioActual = null;
            return true;
        }
        return false;
    }

    public boolean actualizarUsuario(String idActual, String nuevoId, String nuevoNombre, String nuevoCorreo, String nuevaPassword) {
        List<Usuario> usuarios = dao.loadUsers();
        Optional<Usuario> usuarioOpt = usuarios.stream()
                .filter(u -> u.getId().equals(idActual))
                .findFirst();

        if (usuarioOpt.isPresent()) {
            Usuario usuario = usuarioOpt.get();
            
            // Verificar si el nuevo ID ya existe (si es diferente al actual)
            if (!idActual.equals(nuevoId) && usuarios.stream().anyMatch(u -> u.getId().equals(nuevoId))) {
                return false;
            }
            
            // Verificar si el nuevo correo ya existe (si es diferente al actual)
            if (!usuario.getCorreo().equals(nuevoCorreo) && usuarios.stream().anyMatch(u -> u.getCorreo().equals(nuevoCorreo))) {
                return false;
            }
            
            // Validar el formato del correo
            if (!Validaciones.emailValido(nuevoCorreo)) {
                return false;
            }
            
            // Actualizar la información
            usuario.setId(nuevoId);
            usuario.setNombre(nuevoNombre);
            usuario.setCorreo(nuevoCorreo);
            usuario.setPassword(nuevaPassword);
            
            // Guardar cambios
            dao.saveUsers(usuarios);
            
            // Actualizar usuario actual si es el mismo
            if (usuarioActual != null && usuarioActual.getId().equals(idActual)) {
                usuarioActual = usuario;
            }
            
            return true;
        }
        return false;
    }

    public Usuario getUsuarioActual() {
        return usuarioActual;
    }

    public void cerrarSesion() {
        usuarioActual = null;
    }

    public boolean existeUsuario(String id) {
        List<Usuario> usuarios = dao.loadUsers();
        return usuarios.stream().anyMatch(u -> u.getId().equals(id));
    }
}