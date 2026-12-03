import java.util.HashMap;
import java.util.Map;

public class AuthBiometrica implements MecanismoAutenticacion {
    private final Map<String, String> huellasRegistradas = new HashMap<>();

    public AuthBiometrica() {
        huellasRegistradas.put("ana.gomez", "BIO-FINGERPRINT-9941");
        huellasRegistradas.put("carlos.ruiz", "BIO-FACEID-7710");
    }

    public void registrarTokenBiometrico(String identificador, String tokenBiometrico) {
        if (identificador != null && !identificador.isBlank() && tokenBiometrico != null) {
            huellasRegistradas.put(identificador, tokenBiometrico);
        }
    }

    @Override
    public boolean validarIdentidad(String identificador, String credencial) {
        if (identificador == null || credencial == null || !credencial.startsWith("BIO-")) {
            return false;
        }
        String tokenEsperado = huellasRegistradas.get(identificador);
        return tokenEsperado != null && tokenEsperado.equals(credencial);
    }

    @Override
    public String getNombreMecanismo() {
        return "Autenticación Biométrica";
    }
}