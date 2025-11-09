import java.util.Arrays;
import java.util.Random;
public class main {
    public static void printList(int[] s){
        for(int i:s){
            System.out.print(i+", ");
        }
        System.out.println();
    }
    public static void printList(Item[] s){
        for(Item i:s){
            System.out.print(i.toString()+", ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Random rand = new Random();
        final int n = 1500;
        final int cap = 1000;
        Item[] items;
        long sum = 0;
        boolean random = true;
        if(random) {
            items = new Item[n];
            for (int i = 0; i < n; i++) {
                items[i] = new Item(rand.nextInt(cap) + 1, rand.nextInt(cap) + 1);
                //System.out.println(items[i].toString());
                sum += items[i].weight;
            }
        }
        else{
            items = new Item[10];
            int[] profit = {10,8,1,8,9,2,5,7,6,1};
            int[] weight = {5,4,3,2,7,10,7,8,5,7};
            for (int i = 0; i < 10; i++) {
                items[i] = new Item(profit[i],weight[i]);
                System.out.println(items[i].toString());
                sum += items[i].weight;
            }
        }
        long capacity = sum/2;
        System.out.println(capacity);
        DynamicProgramming dp = new DynamicProgramming(items,(int)capacity);
        NemhauserUllmann nu = new NemhauserUllmann(items,capacity,true);
        CoreAlgorithm core = new CoreAlgorithm(items,capacity);
        CoreAlgorithm core2 = new CoreAlgorithm(items,capacity,2);
        System.out.println("Compute Dynamic");
        dp.computeKnapsack();
        System.out.println("Compute Nemhauser-Ullmann");
        nu.computeKnapsack();
        System.out.println("Compute Core");
        core.computeKnapsack();
        System.out.println("Compute Core2");
        core2.computeKnapsack();
        Item[] dpSet,nuSet,coreSet,core2Set;

        try {
            //dpSet = dp.returnSet();
            //nuSet = nu.returnSet();
            coreSet = core.returnSet();
            core2Set = core2.returnSet();
            //Arrays.sort(dpSet,(Item a, Item b)->
            //        Integer.signum(2*Integer.compare(a.profit,b.profit)+Integer.compare(a.weight,b.weight)));
            //Arrays.sort(nuSet,(Item a, Item b)->
            //        Integer.signum(2*Integer.compare(a.profit,b.profit)+Integer.compare(a.weight,b.weight)));
            Arrays.sort(coreSet,(Item a, Item b)->
                    Integer.signum(2*Long.compare(a.profit,b.profit)+Long.compare(a.weight,b.weight)));
            Arrays.sort(core2Set,(Item a, Item b)->
                    Integer.signum(2*Long.compare(a.profit,b.profit)+Long.compare(a.weight,b.weight)));
            //printList(dpSet);
            //printList(nuSet);
            //printList(coreSet);
            //printList(core2Set);
            System.out.println(dp.returnValue());
            System.out.println(nu.returnValue());
            System.out.println(core.returnValue());
            System.out.println(core2.returnValue());
        }
        catch (Exception e){
            System.out.println("Not run");
        }
    }
}
