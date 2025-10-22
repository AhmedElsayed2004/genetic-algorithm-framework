package chromosome;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BinaryChromosome extends Chromosome<Integer> {
    private int length;
    private Random random = new Random();


    public BinaryChromosome(List<Integer> genes) {
        super(genes);
        length = genes.size();
    }

    public BinaryChromosome(int length) {
        super(new ArrayList<>());
        this.length = length;
        randomize();
    }


    @Override
    public Chromosome<Integer> copy() {
        BinaryChromosome newChromosome = new BinaryChromosome(genes);
        newChromosome.fitness = fitness;
        newChromosome.isFeasible = isFeasible;
        return newChromosome;
    }

    @Override
    public void randomize() {
        genes.clear();
        for (int i = 0; i < length; i++) {
            genes.add(random.nextInt(2));
        }
        fitness = null;
        isFeasible = true;
    }
}
