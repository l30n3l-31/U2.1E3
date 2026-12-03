public class ReproductorAudio {
    private int volumenActual;
    private String estado;

    public ReproductorAudio() {
        this.volumenActual = 50;
        this.estado = "DETENIDO";
    }

    public void play() {
        if ("REPRODUCIENDO".equals(estado)) {
            System.out.println("[ReproductorAudio] Ya se encuentra reproduciendo.");
            return;
        }
        estado = "REPRODUCIENDO";
        System.out.println("[ReproductorAudio] Estado: " + estado + " | Volumen: " + volumenActual);
    }

    public void pause() {
        if (!"REPRODUCIENDO".equals(estado)) {
            System.out.println("[ReproductorAudio] No se puede pausar si no está reproduciendo (Estado actual: " + estado + ").");
            return;
        }
        estado = "PAUSADO";
        System.out.println("[ReproductorAudio] Estado: " + estado + " | Volumen: " + volumenActual);
    }

    public void cambiarVolumen(int nuevoVolumen) {
        if (nuevoVolumen < 0 || nuevoVolumen > 100) {
            System.out.println("[ReproductorAudio] Volumen inválido (" + nuevoVolumen + "). Debe estar entre 0 y 100.");
            return;
        }
        this.volumenActual = nuevoVolumen;
        System.out.println("[ReproductorAudio] Volumen actualizado a " + volumenActual + " | Estado: " + estado);
    }
}