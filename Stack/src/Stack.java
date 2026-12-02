public class Stack {
    private int size;
    private String [] stackContainer = new String [4];

    public boolean isEmpty(){
        return size == 0;
    }

    public void push(String value){
       if(size == stackContainer.length){
           throw new IllegalArgumentException("stack is full");
       }
       stackContainer[size] = value;
       size++;
    }

    public String pop(){
        if(isEmpty()){
            throw new IllegalArgumentException("Stack is empty");
        }
        size--;
        return stackContainer[size];
    }

    public String peek(){
        if(isEmpty()){
            throw new IllegalArgumentException("Stack is empty");
        }
        return stackContainer[size-1];
    }

    public String searchAtIndex(int num) {
        if (num < 0 || num >= size) {
            throw new IllegalArgumentException("Invalid-index");
        }
        return stackContainer[num];
    }

    public int indexOf(String value){
        for(int count = 0; count < size; count++){
            if(value.equals(stackContainer[count])){
                return count;
            }
        }
        return -1;
    }

    public int size(){
        return size;
    }
}