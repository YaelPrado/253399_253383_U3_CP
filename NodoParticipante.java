public class NodoParticipante {
    private Participante dato;
    private NodoParticipante izq;
    private NodoParticipante der;

    public NodoParticipante(Participante dato) {
        this.dato = dato;
    }

    public Participante getDato() {
        return dato;
    }

    public void setDato(Participante dato) {
        this.dato = dato;
    }

    public NodoParticipante getIzq() {
        return izq;
    }

    public void setIzq(NodoParticipante izq) {
        this.izq = izq;
    }

    public NodoParticipante getDer() {
        return der;
    }

    public void setDer(NodoParticipante der) {
        this.der = der;
    }
}
