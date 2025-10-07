package arrayResize;

class Array {
    int currentCapacity = 16;
    float loadFactor = 0.75f;
    int threshold = (int) (currentCapacity * loadFactor);
    int[] oldArray = new int[currentCapacity];
    int size = 0;

    public void add(int value) {
        if (size >= threshold) {
            arrayResize();
        }
        oldArray[size++] = value;
    }

    public void arrayResize() {
        int newCapacity = currentCapacity * 2;
        int[] newArray = new int[newCapacity];
        System.arraycopy(oldArray, 0, newArray, 0, oldArray.length);
        oldArray = newArray;
        currentCapacity = newCapacity;
        threshold = (int) (currentCapacity * loadFactor);
        System.out.println("Resized to capacity: " + currentCapacity);
    }

    public void printArray() {
        for (int i = 0; i < size; i++) {
            System.out.print(oldArray[i] + " ");
        }
        System.out.println();
    }
}

class Main {
    public static void main(String[] args) {
        Array arr = new Array();
        for (int i = 1; i <= 20; i++) {
            arr.add(i);
        }
        arr.printArray();
    }
}