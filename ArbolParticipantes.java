public class ArbolParticipantes {
    private NodoParticipante raiz;

    public boolean estaVacio() {
        return raiz == null;
    }

    public boolean agregar(Participante nuevo) {
        if (raiz == null) {
            raiz = new NodoParticipante(nuevo);
            return true;
        }
        return insertar(raiz, nuevo);
    }

    private boolean insertar(NodoParticipante actual, Participante nuevo) {
        int matriculaActual = actual.getDato().getMatricula();

        if (nuevo.getMatricula() < matriculaActual) {
            if (actual.getIzq() == null) {
                actual.setIzq(new NodoParticipante(nuevo));
                return true;
            }
            return insertar(actual.getIzq(), nuevo);
        }
        if (nuevo.getMatricula() > matriculaActual) {
            if (actual.getDer() == null) {
                actual.setDer(new NodoParticipante(nuevo));
                return true;
            }
            return insertar(actual.getDer(), nuevo);
        }
        return false;
    }

    public void visualizarParticipantes() {
        System.out.printf("%-12s %-12s%n", "Matrícula", "Categoría");
        inorden(raiz);
    }

    private void inorden(NodoParticipante nodo) {
        if (nodo != null) {
            inorden(nodo.getIzq());
            Participante p = nodo.getDato();
            System.out.printf("%-12d %-12s%n", p.getMatricula(), p.getCategoria());
            inorden(nodo.getDer());
        }
    }

    public int contarParticipantes() {
        return contar(raiz);
    }

    private int contar(NodoParticipante nodo) {
        if (nodo == null) {
            return 0;
        }
        return 1 + contar(nodo.getIzq()) + contar(nodo.getDer());
    }

    public double promedioEdades() {
        int total = contarParticipantes();
        if (total == 0) {
            return 0;
        }
        return (double) sumarEdades(raiz) / total;
    }

    private int sumarEdades(NodoParticipante nodo) {
        if (nodo == null) {
            return 0;
        }
        return nodo.getDato().getEdad() + sumarEdades(nodo.getIzq()) + sumarEdades(nodo.getDer());
    }

    public int[] contarPorCategoria() {
        int[] conteo = new int[Categoria.values().length];
        acumularCategorias(raiz, conteo);
        return conteo;
    }

    private void acumularCategorias(NodoParticipante nodo, int[] conteo) {
        if (nodo != null) {
            conteo[nodo.getDato().getCategoria().ordinal()]++;
            acumularCategorias(nodo.getIzq(), conteo);
            acumularCategorias(nodo.getDer(), conteo);
        }
    }
}