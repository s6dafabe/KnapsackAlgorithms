public class BTPointer {
    public int capPointer;
    public int newItem;

    public BTPointer(int cap, int item){
        capPointer = cap;
        newItem = item;
    }
    public BTPointer(BTPointer bt){
        capPointer = bt.capPointer;
        newItem = bt.newItem;
    }
}
