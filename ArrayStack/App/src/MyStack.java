public interface MyStack<T> {
    //Contrato --> para implementar los metodos que estan en la interfaz
    void push(T value);
    T pop();
    T peek();
    boolean isEmpty();
    int size();
    void clear(); //vaciar la pila
    void printStack();
    
}
