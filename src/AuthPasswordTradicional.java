import java.util.HashMap;
import java.util.Map;

public class AuthPasswordTradicional implements MecanismoAutenticacion {
    private final Map<String, String> credencialesPorUsuario = new HashMap<>();

    public AuthPasswordTradicional() {
        credencialesPorUsuario.put("ana.gomez", "ClaveSegura123!");
        credencialesPorUsuario.put("carlos.ruiz", "DevPass2026#");
    }

    public void registrarUsuario(String usuario, String password) {
        if (usuario != null && !usuario.isBlank() && password != null && !password.isBlank()) {
            credencialesPorUsuario.put(usuario, password);
        }
    }

    @Override
    public boolean validarIdentidad(String identificador, String credencial) {
        if (identificador == null || credencial == null || credencial.length() < 8) {
            return false;
        }
        String passwordEsperada = credencialesPorUsuario.get(identificador);
        return passwordEsperada != null && passwordEsperada.equals(credencial);
    }

    @Override
    public String getNombreMecanismo() {
        return "Contraseña Tradicional";
    }
}