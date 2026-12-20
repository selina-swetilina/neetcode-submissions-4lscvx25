class MyCircularQueue {
    int arr[];
    int f = -1;
    int r = -1;
    int k;
    public MyCircularQueue(int k) {
        arr = new int[k];
        this.k = k;
    }
    
    public boolean enQueue(int value) {
        if(f == -1){
            arr[0] = value;
            f = r = 0;
            return true;
        }
        if((r + 1) % k == f){
            return false;
        }
        r = (r + 1) % k;
        arr[r] = value;
        return true;
    }
    
    public boolean deQueue() {
        if(f == -1){
            return false;
        }
        if(f == r){
            arr[f] = 0;
            f = r = -1;
            return true;
        }
        arr[f] = 0;
        f = (f + 1) % k;
        return true;
    }
    
    public int Front() {
        if(isEmpty()){
            return -1;
        }
        return arr[f];
    }
    
    public int Rear() {
        if(isEmpty()){
            return -1;
        }
        return arr[r];
    }
    
    public boolean isEmpty() {
        if(f == -1){
            return true;
        }
        return false;
    }
    
    public boolean isFull() {
        if((r + 1) % k == f){
            return true;
        }
        return false;
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */