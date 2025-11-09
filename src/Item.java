public class Item {
    long profit;
    long weight;
    public Item(long profit, long weight){
        this.profit = profit;
        this.weight = weight;
    }
    public Item add(Item s){
        return new Item(profit+s.profit,weight+s.weight);
    }
    public void increment(Item s){
        profit+=s.profit;
        weight += s.weight;
    }
    public boolean dominates(Item s){
        return (profit >= s.profit && weight <= s.weight);
    }

    public float profit2weight(){
        return (float)(profit)/weight;
    }
    public String toString(){
        return "Profit: "+Long.toString(profit)+", Weight: "+Long.toString(weight);
    }
}
