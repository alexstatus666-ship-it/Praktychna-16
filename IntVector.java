public class IntVector {
    private int size;
    private int[] values = new int[2];

    public int size() {
        return size;
    }

    public int capacity() {
        return values.length;
    }

    public void add(int value) {
        add(size, value);
    }

    private void check(int index, boolean inserting) {
        int limit = inserting ? size : size - 1;
        if (index < 0 || index > limit)
            throw new IndexOutOfBoundsException("Неприпустимий індекс: " + index);
    }

    public int get(int index) {
        check(index, false);
        return values[index];
    }

    public void add(int index, int value) {
        check(index, true);
        if (size == values.length) {
            int[] larger = new int[size * 2];
            System.arraycopy(values, 0, larger, 0, size);
            values = larger;
        }
        System.arraycopy(values, index, values, index + 1, size - index);
        values[index] = value;
        size++;
    }

    public int remove(int index) {
        int old = get(index);
        System.arraycopy(values, index + 1, values, index, size - index - 1);
        size--;
        return old;
    }
}
