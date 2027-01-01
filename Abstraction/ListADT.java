class MyList {
    private int[] arr;
    private int size;
    private int capacity;

    MyList(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
        size = 0;
    }

    // Insert an element at the end
    public void ListADT(int value) {
        if (size < capacity) {
            arr[size] = value;
            size++;
        } else {
            System.out.println("List is full");
        }
    }

    // Display list elements
    public void display() {
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String[] args) {
        MyList list = new MyList(5);
        list.ListADT(10);
        list.ListADT(20);
        list.ListADT(30);

        list.display();
    }
}
