import java.util.Arrays;

public class Stack<T> extends AbstractCollection<T> {
    private Node<T> topo;
    private int tamanho;

    public Stack(int i) {
        this.topo = null;
        this.tamanho = 0;
    }

    public void push(T input) {
        Node<T> NovoNode = new Node<>(input);
        NovoNode.anterior = topo; // O novo nó aponta para o antigo topoo
        topo = NovoNode; // Atualiza o topoo
        tamanho++;
    }

    public T pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        T input = topo.input;
        topo = topo.anterior; // O topoo agora é o anterior
        tamanho--;
        return input;
    }

    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return topo.input;
    }

    @Override
    public int tamanho() {
        return tamanho;
    }

    @Override
    public void clear() {
        topo = null;
        tamanho = 0;
    }

    @Override
    public Object[] toArray() {
        Object[] array = new Object[tamanho];
        Node<T> atual = topo;
        int i = 0;
        while (atual != null) {
            array[i++] = atual.input;
            atual = atual.anterior; // Percorre pela lista de anteriores
        }
        return array;
    }

    @Override
    public String toString() {
        return Arrays.toString(toArray());
    }

    @Override
    public boolean isEmpty() {
        return tamanho == 0;
    }
}
