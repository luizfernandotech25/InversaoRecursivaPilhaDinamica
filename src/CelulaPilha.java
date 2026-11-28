
public class CelulaPilha {

    private int dado;
    private CelulaPilha proximo;

    public CelulaPilha() {
        this.dado = 0;
        this.proximo = null;
    }

    public CelulaPilha(int dado, CelulaPilha proximo) {
        this.dado = dado;
        this.proximo = proximo;
    }

    public int getDado() {
        return dado;
    }

    public void setDado(int dado) {
        this.dado = dado;
    }

    public CelulaPilha getProximo() {
        return proximo;
    }

    public void setProximo(CelulaPilha proximo) {
        this.proximo = proximo;
    }
}
