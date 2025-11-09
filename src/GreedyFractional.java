import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.IntStream;

public class GreedyFractional {
        private long capacity;
        private Item[] items;
        private Item breakItem;
        private float profit;
        private boolean hasRun;
        public GreedyFractional(Item[] items, long capacity){
            this.items = items;
            this.capacity = capacity;
            this.breakItem = null;
            this.profit = 0;

            hasRun = false;

        }
        public void computeKnapsack(){
            Arrays.sort(items,(Item a, Item b)->-Float.compare(a.profit2weight(),b.profit2weight()));
            int knapsack = 0;
            int breakIdx = 0;
            while(knapsack <= capacity && breakIdx < items.length-1){
                knapsack += items[breakIdx].weight;
                profit += items[breakIdx].profit;
                breakIdx++;
            }
            breakIdx--;
            profit -= (knapsack-capacity)*items[breakIdx].profit2weight();
            breakItem = items[breakIdx];
            hasRun = true;
        }
        public float getProfit() throws Exception{
            if(! hasRun){
                throw new Exception("Algorithm has not run");
            }
            return profit;
        }
        public Item getBreakItem() throws Exception{
            if(! hasRun){
                throw new Exception("Algorithm has not run");
            }
            return breakItem;
        }
}
