
import java.util.Arrays;

public class ArrayStack<T> implements MyStack<T> {
    private Object[] data;
    private int top;
    
    public ArrayStack() {// Constructor 1, es invoca el constructor 2 pasando un 10
        this(10); // capacidad inicial por defecto
    }
    public ArrayStack(int initialCapacity) { //Constructor 2 inicializa el arreglo
       this.data = new Object[initialCapacity];
    }
    @Override
    public void push(T value) {
    
       this.data[top++] = value; //Le agrega un valor a nuestro arregola y agrega top en 1


    }
    @SuppressWarnings("unchecked")
    @Override
    public T pop() {
        if(isEmpty()){
            System.out.println("No hay elementos en la stack ");
            return null;
        }
        T value = (T) data[--top];// es la ulñtima posicion del arreglo y convertimos a tipo T
        data[top] = null;
        return value;
    }
    @Override
    public T peek() {
        if(isEmpty()){
            System.out.println("No hay elementos en la stack ");
            return null;
        }
        return (T) data[top]; // devuelve el ultimo elemento sin eliminarlo
    }

    @Override
    public boolean isEmpty() {
        return top == 0;
    }
    @Override
    public int size() {
        return top;
    }
    @Override
    public void clear() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'clear'");
    }

    public void addCapacity(){
       if(top == data.length){
        int newCap = data.length * 2;
        data= Arrays.copyOf(data, newCap); // el nuevo valor de data va a ser otro arreglo del doble de tamaño pero lo 
        //los datos que ya tenia se mantienen
       }
    }
    @Override
    public void printStack() {
        for(int i = top -1; i >= 0; i--){
            System.out.println("-----");
            System.out.println(data[i]);
        }
        
    }

  

}
