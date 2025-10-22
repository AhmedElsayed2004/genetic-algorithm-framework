package chromosome;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

class FloatChromosome extends Chromosome<Double> {
    private int length;
    private double minVal;
    private double maxVal;
    private Random random = new Random();

    public FloatChromosome(int length, double minVal, double maxVal) {
        super(new ArrayList<>());
        this.length = length;
        this.minVal = minVal;
        this.maxVal = maxVal;
        randomize();
    }

    public FloatChromosome(int length, double minVal, double maxVal, List<Double> genes) {
        super(new ArrayList<>(genes));
        this.length = length;
        this.minVal = minVal;
        this.maxVal = maxVal;
    }

    @Override
    public FloatChromosome copy() {
        FloatChromosome newChrom = new FloatChromosome(length, minVal, maxVal, genes);
        newChrom.fitness = this.fitness;
        newChrom.isFeasible = this.isFeasible;
        return newChrom;
    }

    @Override
    public void randomize() {
        genes.clear();
        for (int i = 0; i < length; i++) {
            genes.add(random.nextDouble() * (maxVal - minVal) + minVal);
        }
        fitness = null;
        isFeasible = true;
    }

    public int getLength() { return length; }
    public double getMinVal() { return minVal; }
    public double getMaxVal() { return maxVal; }
}
