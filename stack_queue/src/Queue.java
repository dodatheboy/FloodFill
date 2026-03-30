import java.util.Arrays;

public class Queue<T> extends AbstractCollection<T> {
    private Node<T> primeiro; // Início da fila
    private Node<T> ultimo;  // Fim da fila
    private int tamanho;

    public Queue(int i) {
        this.primeiro = null;
        this.ultimo = null;
        this.tamanho = 0;
    }

    public void enqueue(T input) {
        Node<T> novoNode = new Node<>(input);
        if (isEmpty()) {
            primeiro = novoNode;
            ultimo = novoNode;
        } else {
            ultimo.proximo = novoNode;
            ultimo = novoNode;
        }
        tamanho++;
    }

    public T dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        T input = primeiro.input;
        primeiro = primeiro.proximo;
        if (primeiro == null) {
            ultimo = null;
        }
        tamanho--;
        return input;
    }

    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return primeiro.input;
    }

    @Override
    public int tamanho() {
        return tamanho;
    }

    @Override
    public void clear() {
        primeiro = null;
        ultimo = null;
        tamanho = 0;
    }

    @Override
    public Object[] toArray() {
        Object[] array = new Object[tamanho];
        Node<T> atual = primeiro;
        int i = 0;
        while (atual != null) {
            array[i++] = atual.input;
            atual = atual.proximo;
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
