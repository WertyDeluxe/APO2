package org.felipe.pruebaoregon.model;

public class GeminiService {

    // Aquí luego inyectas la API KEY desde variables de entorno o archivo externo
    private String apiKey;

    public GeminiService(String apiKey) {
        this.apiKey = apiKey;
    }

    /**
     * Genera un diálogo para un enemigo según el contexto.
     * Por ahora, devolvemos un texto fijo para no depender de la API real.
     */
    public String generateEnemyDialogue(String enemyName, String situation) {
        // TODO: integrar con la API real de Gemini
        return "[GeminiStub] " + enemyName + " dice algo sobre: " + situation;
    }
}
