import java.util.ArrayList;

public class NemhauserUllmann {
    Item[] items;
    long capacity;
    Item[] optimalSet;
    Item optimalValue;
    boolean hasRun;

    boolean verbose;
    public NemhauserUllmann(Item[] items, long capacity){
        this.items = items;
        this.capacity = capacity;
        this.optimalSet = new Item[0];
        this.optimalValue = new Item(0,0);
        hasRun = false;
        this.verbose = false;
    }
    public NemhauserUllmann(Item[] items, long capacity, boolean verbose){
        this.items = items;
        this.capacity = capacity;
        this.optimalSet = new Item[0];
        this.optimalValue = new Item(0,0);
        hasRun = false;
        this.verbose = verbose;
    }
    public void computeKnapsack(){
        final int n = items.length;
        ArrayList<Item> previousParetoSet = new ArrayList<Item>();
        ArrayList<ArrayList<Integer>> solutionSets = new ArrayList<ArrayList<Integer>>();
        previousParetoSet.add(new Item(0,0));
        solutionSets.add(new ArrayList<Integer>());
        if(verbose)System.out.println();
        for(int i = 1 ; i <= n ;i++){
            if(verbose)System.out.print(i+"\r");
            ArrayList<Item> newParetoSet = new ArrayList<Item>();
            ArrayList<ArrayList<Integer>> newSolutionSets = new ArrayList<ArrayList<Integer>>();
            Item newItem = items[i-1];
            ArrayList<Item> paretoPlusItem = new ArrayList<>();
            for(Item item: previousParetoSet){
                paretoPlusItem.add(item.add(newItem));
            }

            int pointerA = 0,pointerB = 0;
            while(pointerA < previousParetoSet.size() && pointerB < paretoPlusItem.size()){
                Item itemA = previousParetoSet.get(pointerA);
                Item itemB = paretoPlusItem.get(pointerB);
                if(itemA.dominates(itemB)){
                    pointerB++;
                    continue;
                }
                else if(itemB.dominates(itemA)){
                    pointerA++;
                    continue;
                }
                if(itemA.profit < itemB.profit){
                    newParetoSet.add(itemA);
                    newSolutionSets.add(solutionSets.get(pointerA));
                    pointerA++;
                }
                else{
                    newParetoSet.add(itemB);
                    ArrayList<Integer> solSet = new ArrayList<Integer>(solutionSets.get(pointerB));
                    solSet.add(i-1);
                    newSolutionSets.add(solSet);
                    pointerB++;
                }

            }
            while(pointerA < previousParetoSet.size()){
                Item itemA = previousParetoSet.get(pointerA);
                newParetoSet.add(itemA);
                newSolutionSets.add(solutionSets.get(pointerA));
                pointerA++;
            }
            while(pointerB < paretoPlusItem.size()){
                Item itemB = paretoPlusItem.get(pointerB);
                newParetoSet.add(itemB);
                ArrayList<Integer> solSet = new ArrayList<Integer>(solutionSets.get(pointerB));
                solSet.add(i-1);
                newSolutionSets.add(solSet);
                pointerB++;
            }
            previousParetoSet = newParetoSet;
            solutionSets = newSolutionSets;
        }
        if(verbose)System.out.println();
        int optimalIndex = 0;
        while(optimalIndex < previousParetoSet.size() && previousParetoSet.get(optimalIndex).weight <= capacity){
            optimalIndex++;
        }
        optimalSet = new Item[solutionSets.get(optimalIndex-1).size()];
        for(int i = 0; i < solutionSets.get(optimalIndex-1).size();i++){
            optimalSet[i] = items[solutionSets.get(optimalIndex-1).get(i)];
        }
        optimalValue = previousParetoSet.get(optimalIndex-1);
        hasRun = true;
    }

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
