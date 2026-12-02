import java.util.Arrays;
import java.util.Objects;

public class ArrayList {
    private int size;
    private String[] elements = new String[4];
    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    private void growIfFull() {
        if (size == elements.length) {
            elements = Arrays.copyOf(elements, elements.length * 2);
        }
    }

    public void add(String value) {
        growIfFull();
        elements[size] = value;
        size++;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
    }

    public String get(int index) {
        {}checkIndex(index);
        return elements[index];
    }

    public void add(int index, String value) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
        growIfFull();
        for (int index1 = size; index1 > index; index1--) {
            elements[index1] = elements[index1 - 1];
        }
        elements[index] = value;
        size++;
    }

    public String remove(int index) {
        checkIndex(index);
        String removed = elements[index];
        for (int index1 = index; index1 < size - 1; index1++) {
            elements[index1] = elements[index1 + 1];
        }
        size--;
        elements[size] = null;
        return removed;
    }

    public int indexOf(String value) {
        for (int index = 0; index < size; index++) {
            if (Objects.equals(elements[index], value)) {
                return index;
            }
        }
        return -1;
    }

    public boolean contains(String value) {
        return indexOf(value) != -1;
    }


}