package chromosome;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

class IntegerChromosome extends Chromosome<Integer> {
    private int length;
    private int minVal;
    private int maxVal;
    private Random random = new Random();

    public IntegerChromosome(int length, int minVal, int maxVal) {
        super(new ArrayList<>());
        this.length = length;
        this.minVal = minVal;
        this.maxVal = maxVal;
        randomize();
    }

    public IntegerChromosome(int length, int minVal, int maxVal, List<Integer> genes) {
        super(new ArrayList<>(genes));
        this.length = length;
        this.minVal = minVal;
        this.maxVal = maxVal;
    }

    @Override
    public IntegerChromosome copy() {
        IntegerChromosome newChromosome = new IntegerChromosome(length, minVal, maxVal, genes);
        newChromosome.fitness = this.fitness;
        newChromosome.isFeasible = this.isFeasible;
        return newChromosome;
    }

    @Override
    public void randomize() {
        genes.clear();
        for (int i = 0; i < length; i++) {
            genes.add(random.nextInt(maxVal - minVal + 1) + minVal);
        }
        fitness = null;
        isFeasible = true;
    }

    public int getLength() { return length; }
    public int getMinVal() { return minVal; }
    public int getMaxVal() { return maxVal; }
}
