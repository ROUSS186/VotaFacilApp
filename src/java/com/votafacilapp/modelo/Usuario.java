package com.votafacilapp.modelo;

/**
 * Modelo que representa un usuario del sistema VotaFacilApp.
 * Esta clase almacena la información de los usuarios registrados
 * y facilita el intercambio de datos entre la aplicación web,
 * la base de datos y las demás capas del sistema.
 *
 * Proyecto: VotaFacilApp
 *
 * @author Rosmery Santana
 */
public class Usuario {

    // Identificador único del usuario
    private int idUsuario;

    // Nombre del usuario
    private String nombre;

    // Apellido del usuario
    private String apellido;

    // Documento de identidad
    private String documento;

    // Correo electrónico
    private String email;

    // Número de teléfono
    private String telefono;

    // Contraseña del usuario
    private String password;

    // Identificador del rol asignado al usuario
    private int rolId;

    /**
     * Constructor vacío.
     */
    public Usuario() {

    }

    /**
     * Constructor con todos los atributos.
     *
     * @param idUsuario Identificador del usuario.
     * @param nombre Nombre del usuario.
     * @param apellido Apellido del usuario.
     * @param documento Documento de identidad.
     * @param email Correo electrónico.
     * @param telefono Número de teléfono.
     * @param password Contraseña del usuario.
     * @param rolId Identificador del rol.
     */
    public Usuario(int idUsuario, String nombre, String apellido,
            String documento, String email, String telefono,
            String password, int rolId) {

        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.apellido = apellido;
        this.documento = documento;
        this.email = email;
        this.telefono = telefono;
        this.password = password;
        this.rolId = rolId;
    }

    /**
     * Obtiene el identificador del usuario.
     *
     * @return id del usuario.
     */
    public int getIdUsuario() {
        return idUsuario;
    }

    /**
     * Establece el identificador del usuario.
     *
     * @param idUsuario Identificador del usuario.
     */
    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    /**
     * Obtiene el nombre del usuario.
     *
     * @return Nombre del usuario.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del usuario.
     *
     * @param nombre Nombre del usuario.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el apellido del usuario.
     *
     * @return Apellido del usuario.
     */
    public String getApellido() {
        return apellido;
    }

    /**
     * Establece el apellido del usuario.
     *
     * @param apellido Apellido del usuario.
     */
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    /**
     * Obtiene el documento del usuario.
     *
     * @return Documento de identidad.
     */
    public String getDocumento() {
        return documento;
    }

    /**
     * Establece el documento del usuario.
     *
     * @param documento Documento de identidad.
     */
    public void setDocumento(String documento) {
        this.documento = documento;
    }

    /**
     * Obtiene el correo electrónico.
     *
     * @return Correo electrónico.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Establece el correo electrónico.
     *
     * @param email Correo electrónico.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Obtiene el número de teléfono.
     *
     * @return Teléfono del usuario.
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Establece el número de teléfono.
     *
     * @param telefono Número de teléfono.
     */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    /**
     * Obtiene la contraseña del usuario.
     *
     * @return Contraseña.
     */
    public String getPassword() {
        return password;
    }

    /**
     * Establece la contraseña del usuario.
     *
     * @param password Contraseña.
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Obtiene el identificador del rol.
     *
     * @return Identificador del rol.
     */
    public int getRolId() {
        return rolId;
    }

    /**
     * Establece el identificador del rol.
     *
     * @param rolId Identificador del rol.
     */
    public void setRolId(int rolId) {
        this.rolId = rolId;
    }

    /**
     * Muestra la información principal del usuario.
     */
    @Override
    public String toString() {
        return "Usuario{"
                + "idUsuario=" + idUsuario
                + ", nombre='" + nombre + '\''
                + ", apellido='" + apellido + '\''
                + ", documento='" + documento + '\''
                + ", email='" + email + '\''
                + ", telefono='" + telefono + '\''
                + ", rolId=" + rolId
                + '}';
    }

}