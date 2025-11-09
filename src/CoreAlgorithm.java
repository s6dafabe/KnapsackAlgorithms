import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;
import java.util.stream.IntStream;

public class CoreAlgorithm {
    private Item[] items;
    private long capacity;
    private Item[] optimalSet;
    private Item optimalValue;
    private boolean hasRun;

    private int coreLB;
    private int coreUB;

    private double eps;
    public CoreAlgorithm(Item[] items, long capacity){
        this.items = items;
        this.capacity = capacity;
        this.optimalSet = new Item[0];
        this.optimalValue = new Item(0,0);

        hasRun = false;
        this.eps = 1;
    }
    public CoreAlgorithm(Item[] items, long capacity, int eps){
        this.items = items;
        this.capacity = capacity;
        this.optimalSet = new Item[0];
        this.optimalValue = new Item(0,0);

        hasRun = false;
        this.eps = eps;
    }

    public float[] computeDantzigLoss(float ray){
        float[] loss = new float[items.length];
        for(int i = 0; i< items.length;i++){
            loss[i] = items[i].profit-ray*items[i].weight;
        }
        return loss;
    }
    public void computeKnapsack(){
        final int n = items.length;
        ArrayList<Item> optimalSet = new ArrayList<Item>();
        long optimalValue = 0;
        //Gamma is the loss diameter of the current core
        float gamma = 0;
        //Compute optimal fractional solution
        GreedyFractional fractionalAlgo = new GreedyFractional(items,capacity);
        fractionalAlgo.computeKnapsack();
        //Compute Dantzig Ray and Corresponding Loss of each Item
        float fractionalSolution = 0;
        float ray = 0;
        try{
            fractionalSolution = fractionalAlgo.getProfit();
            ray = fractionalAlgo.getBreakItem().profit2weight();
        }
        catch(Exception e){}
        float[] loss = computeDantzigLoss(ray);
        /*Sort items after loss for easy expanding of core, sortIdx is list of item ids, while sortedItems/sortedLoss
        are the corresponding sorted Item Objects and loss values
        */
        Integer[] sortIdx = IntStream.range(0,n).boxed().toArray(Integer[]::new);
        Arrays.sort(sortIdx,(Integer a,Integer b)->-Float.compare(loss[a],loss[b]));

        Item[] sortedItems = new Item[n];
        float[] sortedLoss = new float[n];
        for(int i = 0;i< n;i++){
            sortedItems[i] = items[sortIdx[i]];
            sortedLoss[i] = loss[sortIdx[i]];
        }
        //Compute all initially fixed items, i.e. all items above the Dantzig Ray (for gamma = 0, the core is empty)
        int upperRayValue = 0;
        long remainingCap = capacity;
        coreLB = 0;
        coreUB = 0;
        ArrayList<Item> core = new ArrayList<Item>();
        Item[] restrictedKnapsack = new Item[0];
        while(sortedLoss[coreLB] > 0){
            optimalSet.add(sortedItems[coreLB]);
            upperRayValue+=sortedItems[coreLB].profit;
            remainingCap-=sortedItems[coreLB].weight;
            coreLB++;
        }
        coreLB--;
        coreUB = coreLB;
        optimalValue = upperRayValue;
        //We are done if the integrality gap is lower than the core diameter
        while(fractionalSolution - optimalValue > gamma){
            //Expand core by eps elements in each step
            int expansions = 0;
            while (expansions < eps) {
                //If core contains all elements, no more increments possible
                if(coreUB == 0 && coreLB == n-1) break;
                //First case: Cheapest element to expand is above the core (lower index in sorted list)
                if (coreUB != 0 && (coreLB == n - 1 || Math.abs(sortedLoss[coreLB + 1]) > Math.abs(sortedLoss[coreUB]))) {
                    gamma = Math.abs(sortedLoss[coreUB]);
                    Item newItem = optimalSet.remove(coreUB);
                    upperRayValue -= newItem.profit;
                    remainingCap += newItem.weight;
                    core.add(newItem);
                    coreUB--;
                }
                //Second case: Cheapest element to expand is below the core (higher index in sorted list)
                else {
                    coreLB++;
                    gamma = Math.abs(sortedLoss[coreLB]);
                    core.add(sortedItems[coreLB]);
                }
                expansions++;
            }
            NemhauserUllmann nuAlgo = new NemhauserUllmann(core.toArray(new Item[0]), remainingCap);
            nuAlgo.computeKnapsack();
            try {
                restrictedKnapsack = nuAlgo.returnSet();
                optimalValue = upperRayValue + nuAlgo.returnValue().profit;
            }
            catch (Exception e){}

        }

        for(Item coreItem: restrictedKnapsack){
            optimalSet.add(coreItem);
            remainingCap-=coreItem.weight;
        }

        this.optimalSet = optimalSet.toArray(new Item[0]);
        this.optimalValue = new Item(optimalValue,capacity-remainingCap);
        hasRun = true;
    }
    public Item returnValue() throws Exception{
        if(!hasRun){
            throw new Exception("Algorithm has not run");
        }
        return optimalValue;
    }
    public Item[] returnSet() throws Exception{
        if(!hasRun){
            throw new Exception("Algorithm has not run");
        }
        return optimalSet;
    }
}
