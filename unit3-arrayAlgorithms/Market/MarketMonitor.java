/*
Questions

1. I was able to find the highest, lowest, and average price without an array because I only need to
remember a few running values. Each new price is compared to the stored highest and lowest,
and it is added to a running sum that is divided by the number of ticks (50). The old prices
can safely be discarded if just looking for max, min, and avg.

2. Their program will print a Low of $0.00 the entire time. The lowest price starts at 0, but
stock prices are always higher than 0, so the condition for a new lowest price never becomes true.

3. If one forgets to continue fetching data, the line never changes, so the loop keeps processing the
same price. The loop never ends and the monitor prints the same repeatedly.

4. They are instance variables so the object remembers their values between calls to processTick.
Local variables would be erased when the method ends, so the monitor would forget the high, low, and
total after every tick.

5. No, it is not possible to find the median this way. The median needs the middle value of all the
prices in sorted order, which requires keeping every price. Tracking variables only hold summaries
like a max, min, or average, not ones that depend on position.

*/
public class MarketMonitor {
    private double currentPrice;
    private double tickChange;
    private double lowestPrice;
    private double highestPrice;
    private int totalTicks;
    private double priceSum;
    // Extensions
    private int upTicks;
    private int downTicks;
    private double biggestJump;
    private int currentStreak;
    private int longestStreak;
    public MarketMonitor(){
        totalTicks=0;
        currentPrice=0; tickChange=0; highestPrice=0; lowestPrice=0; priceSum=0;
        upTicks=0; downTicks=0; biggestJump=0; currentStreak=0; longestStreak=0;

    }

public double getAveragePrice(){
    return priceSum/totalTicks;
}

 public void processTick(double price)
    {
        if (totalTicks == 0) {
            tickChange = 0;
            highestPrice = price;
            lowestPrice = price;
        } else {
            tickChange = price - currentPrice;
            if (price > highestPrice)
            {
                highestPrice = price;
            }
            else if (price < lowestPrice)
            {
                lowestPrice = price;
            }
        }
        
        currentPrice = price;
        totalTicks++;
        priceSum += currentPrice;

        if (tickChange > 0) {
            upTicks++;
            currentStreak++;
            if (currentStreak > longestStreak)
            {
                longestStreak = currentStreak;
            }
        }
        else {
            currentStreak = 0;
            if (tickChange < 0)
            {
                downTicks++;
            }
        }

        if (Math.abs(tickChange) > biggestJump) {
            biggestJump = Math.abs(tickChange);
        }
    }

    public String getWinning() {
        if (upTicks > downTicks) {
            return "Winning";
        } else if (downTicks > upTicks) {
            return "Losing";
        }
        return "Net Zero";
    }

    public double getBiggestJump() {
        return biggestJump;
    }

    public int getLongestStreak() {
        return longestStreak;
    }

    public boolean isAlert() {
        double average = getAveragePrice();
        return Math.abs(currentPrice - average) > average * 0.005;
    }

    public double getCurrentPrice() {
        return currentPrice;
    }

    public double getHighestPrice() {
        return highestPrice;
    }

    public double getLowestPrice() {
        return lowestPrice;
    }

    public int getTotalTicks() {
        return totalTicks;
    }



    public String toString() {
        return String.format("Tick %d | Price: $%,.2f (%+.2f) | High: $%,.2f | Low: $%,.2f | Avg: $%,.2f",
                totalTicks, currentPrice, tickChange, highestPrice, lowestPrice, getAveragePrice());
    }

    
}