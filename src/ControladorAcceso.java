public class ControladorAcceso {
    private MecanismoAutenticacion mecanismoActual;

    public ControladorAcceso(MecanismoAutenticacion mecanismoInicial) {
        if (mecanismoInicial == null) {
            throw new IllegalArgumentException("El mecanismo de autenticación no puede ser nulo.");
        }
        this.mecanismoActual = mecanismoInicial;
    }

    public void setMecanismoAutenticacion(MecanismoAutenticacion nuevoMecanismo) {
        if (nuevoMecanismo == null) {
            throw new IllegalArgumentException("El mecanismo de autenticación no puede ser nulo.");
        }
        this.mecanismoActual = nuevoMecanismo;
    }

    public boolean procesarIngreso(String identificador, String credencial) {
        boolean accesoConcedido = mecanismoActual.validarIdentidad(identificador, credencial);
        if (accesoConcedido) {
            System.out.printf("[ACCESO PERMITIDO] Usuario: '%s' | Método: %s%n",
                    identificador, mecanismoActual.getNombreMecanismo());
        } else {
            System.out.printf("[ACCESO DENEGADO]  Usuario: '%s' | Método: %s (credencial inválida)%n",
                    identificador, mecanismoActual.getNombreMecanismo());
        }
        return accesoConcedido;
    }

    public boolean procesarIngresoConMecanismo(MecanismoAutenticacion mecanismo, String identificador, String credencial) {
        setMecanismoAutenticacion(mecanismo);
        return procesarIngreso(identificador, credencial);
    }
}