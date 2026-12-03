public class ControlRemoto {
    private ReproductorAudio reproductor;

    public ControlRemoto(ReproductorAudio reproductor) {
        this.reproductor = reproductor;
    }

    public void pulsarPlay() {
        reproductor.play();
    }

    public void pulsarPause() {
        reproductor.pause();
    }

    public void ajustarVolumen(int nuevoVolumen) {
        reproductor.cambiarVolumen(nuevoVolumen);
    }
}