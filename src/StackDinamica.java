
public class StackDinamica {

    private CelulaPilha top;

    public StackDinamica() {
        this.top = null;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public void push(int valor) {
        CelulaPilha novaCelula = new CelulaPilha(valor, top);
        top = novaCelula;
    }

    public int pop() {

        if (isEmpty()) {
            System.out.println("Pilha vazia! Nao ha elementos para remover.");
            return 0;
        }

        int valor = top.getDado();
        top = top.getProximo();

        return valor;
    }

    public int top() {

        if (isEmpty()) {
            System.out.println("Pilha vazia! Nao ha elemento no topo.");
            return 0;
        }

        return top.getDado();
    }

    public void imprimir() {

        if (isEmpty()) {
            System.out.println("Pilha vazia!");
            return;
        }

        CelulaPilha atual = top;

        System.out.print("Topo -> ");

        while (atual != null) {
            System.out.print(atual.getDado() + " -> ");
            atual = atual.getProximo();
        }

        System.out.println("Base");
    }

    private void inserirNaBase(int valor) {

        if (isEmpty()) {
            push(valor);
            return;
        }

        int elemento = pop();

        inserirNaBase(valor);

        push(elemento);
    }

    public void inverter() {

        if (isEmpty()) {
            return;
        }

        int elemento = pop();

        inverter();

        inserirNaBase(elemento);
    }

        public void liberar() {

        while (!isEmpty()) {
            top = top.getProximo();
        }

        System.out.println("Pilha liberada.");
    }
}
