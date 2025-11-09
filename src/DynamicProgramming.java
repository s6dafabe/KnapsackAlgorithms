import java.util.ArrayList;
import java.util.BitSet;
public class DynamicProgramming {
    Item[] items;
    int capacity;
    Item[] optimalSet;
    Item optimalValue;
    boolean hasRun;
    public DynamicProgramming(Item[] items, int capacity){
        this.items = items;
        this.capacity = capacity;
        this.optimalSet = new Item[0];
        this.optimalValue = new Item(0,0);
        hasRun = false;
    }
    public void computeKnapsackOld(){
        final int n = items.length;
        Item[][] dp = new Item[n][capacity+1];
        boolean[][] addedItem = new boolean[n][capacity+1];
        for(int i = 0; i < n;i++){
            dp[i][0] = items[i].weight == 0 ? items[i] : new Item(0,0);
            addedItem[i][0] = items[i].weight == 0 && items[i].profit > 0;
        }
        for(int i=1; i <= capacity;i++){
            dp[0][i] = items[0].weight <= i ? items[0] : new Item(0,0);
            addedItem[0][i] = items[0].weight <= i && items[0].profit > 0;
        }
        for(int i = 1;i<n;i++){
            for(int w=1; w <= capacity;w++){
                if(w < items[i].weight){
                    dp[i][w] = dp[i-1][w];
                    addedItem[i][w] = false;
                    continue;
                }
                Item candidate = dp[i-1][(int)(w-items[i].weight)].add(items[i]);
                if(dp[i-1][w].profit < candidate.profit){
                    dp[i][w] = candidate;
                    addedItem[i][w] = true;
                }
                else{
                    dp[i][w] = dp[i-1][w];
                    addedItem[i][w] = false;
                }
            }
        }
        int pointerItem = n-1;
        int pointerCap = capacity;
        ArrayList<Integer> solutionSet = new ArrayList<>();
        while(pointerCap > 0 && pointerItem >= 0){
            if(!addedItem[pointerItem][pointerCap]){
                pointerItem--;
                continue;
            }
            solutionSet.add(pointerItem);
            pointerCap -= items[pointerItem].weight;
            pointerItem--;
        }
        optimalSet = new Item[solutionSet.size()];
        for(int i = 0; i < solutionSet.size();i++){
            optimalSet[solutionSet.size()-i-1] = items[solutionSet.get(i)];
        }
        optimalValue = dp[n-1][capacity];
        hasRun = true;
    }
    public void computeKnapsack(){
        final int n = items.length;
        long[][] dp = new long[2][capacity+1];
        BitSet[][] addedItem = new BitSet[2][capacity+1];
        for(int i=0; i <= capacity;i++){
            dp[0][i] = items[0].weight <= i ? items[0].profit : 0;
            addedItem[0][i] = new BitSet(n);
            addedItem[1][i] = new BitSet(n);
            if(items[0].weight <= i && items[0].profit > 0){
                addedItem[0][i].set(0);
            }
        }
        System.out.println();
        for(int i = 1;i<n;i++){
            System.out.print(i+"\r");
            for(int w = 0; w <= capacity;w++){
                if(w < items[i].weight){
                    addedItem[1][w] = (BitSet) addedItem[0][w].clone();
                    dp[1][w] = dp[0][w];
                    continue;
                }
                long candidate = dp[0][(int)(w-items[i].weight)]+items[i].profit;
                if(dp[0][w] < candidate){
                    dp[1][w] = candidate;
                    addedItem[1][w] = (BitSet)addedItem[0][(int)(w-items[i].weight)].clone();
                    addedItem[1][w].set(i);
                }
                else{
                    addedItem[1][w] = (BitSet)addedItem[0][w].clone();
                    dp[1][w] = dp[0][w];
                }
            }
            dp[0] = dp[1].clone();
            addedItem[0] = addedItem[1].clone();
        }
        System.out.println();
        optimalSet = new Item[addedItem[1][capacity].cardinality()];
        int pointer = 0;
        for(int i = 0; i < addedItem[1][capacity].size();i++){
            if(addedItem[1][capacity].get(i)) {
                optimalSet[pointer] = items[i];
                optimalValue.increment(items[i]);
                pointer++;
            }
        }
        hasRun = true;
    }
    /*public void computeKnapsackBroken(){
        final int n = items.length;
        int[][] dp = new int[2][capacity+1];
        BTPointer[][] addedItem = new BTPointer[2][capacity+1];
        for(int i=0; i <= capacity;i++){
            dp[0][i] = items[0].weight <= i ? items[0].profit : 0;
            addedItem[0][i] = (items[i].weight == 0 && items[i].profit > 0) ? new BTPointer(-1,0):new BTPointer(-1,-1);
        }
        System.out.println();
        for(int i = 1;i<n;i++){
            System.out.print(i+"\r");
            for(int w = 0; w <= capacity;w++){
                if(w < items[i].weight){
                    addedItem[1][w] = new BTPointer(addedItem[0][w]);
                    dp[1][w] = dp[0][w];
                    continue;
                }
                int candidate = dp[0][w-items[i].weight]+items[i].profit;
                if(dp[0][w] < candidate){
                    dp[1][w] = candidate;
                    addedItem[1][w] = new BTPointer(w-items[i].weight,i);
                }
                else{
                    addedItem[1][w] = new BTPointer(addedItem[0][w]);
                    dp[1][w] = dp[0][w];
                }
            }
            dp[0] = dp[1].clone();
            addedItem[0] = addedItem[1].clone();
        }
        ArrayList<Integer> itemSet = new ArrayList<>();
        int remainder = addedItem[1][capacity];
        System.out.println(remainder);
        for(int i = n-1; i <= 0;i--){
            if(remainder >= 1<<i) {
                itemSet.add(i);
                System.out.print("add "+i);
                remainder -=  1<<i;
            }
            if(remainder == 0){
                break;
            }
        }
        optimalSet = new Item[itemSet.size()];
        for(int i = 0; i < itemSet.size();i++){
            optimalSet[i] = items[itemSet.get(i)];
        }
        hasRun = true;
    }*/
    public Item[] returnSet() throws Exception{
        if(!hasRun){
            throw new Exception("Algorithm has not run yet");
        }
        return optimalSet;
    }
    public Item returnValue() throws Exception{
        if(!hasRun){
            throw new Exception("Algorithm has not run yet");
        }
        return optimalValue;
    }
}
