public class Main {
    public static void main(String[] args) {
        ReproductorAudio reproductor = new ReproductorAudio();
        ControlRemoto control = new ControlRemoto(reproductor);

        control.pulsarPlay();
        control.ajustarVolumen(75);
        control.ajustarVolumen(120); // Validación: fuera de rango
        control.pulsarPause();
    }
}