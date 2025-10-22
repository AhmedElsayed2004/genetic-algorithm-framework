package chromosome;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class PermutationChromosome extends Chromosome<Integer> {
    private int length;
    private Random random = new Random();

    public PermutationChromosome(int length) {
        super(new ArrayList<>());
        this.length = length;
        randomize();
    }

    public PermutationChromosome(int length, List<Integer> genes) {
        super(new ArrayList<>(genes));
        this.length = length;
    }

    @Override
    public PermutationChromosome copy() {
        PermutationChromosome newChromosome = new PermutationChromosome(length, genes);
        newChromosome.fitness = this.fitness;
        newChromosome.isFeasible = this.isFeasible;
        return newChromosome;
    }

    @Override
    public void randomize() {
        genes.clear();
        for (int i = 0; i < length; i++) {
            genes.add(i);
        }
        Collections.shuffle(genes);
        fitness = null;
        isFeasible = true;
    }

    public int getLength() { return length; }
}