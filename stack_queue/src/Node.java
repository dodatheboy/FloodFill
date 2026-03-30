class Node<T> {
    T input;
    Node<T> anterior;
    Node<T> proximo;

    public Node(T input) {
        this.input = input;
        this.anterior = null;
    }
}
