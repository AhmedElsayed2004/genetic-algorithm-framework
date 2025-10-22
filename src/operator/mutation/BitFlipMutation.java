package operator.mutation;

import chromosome.Chromosome;

import java.util.List;
import java.util.Random;

public class BitFlipMutation implements MutationOperator{
    private double mutationRate;
    private Random random = new Random();

    public BitFlipMutation(double mutationRate) {
        this.mutationRate = mutationRate;
    }

    public BitFlipMutation() {
        this(0.01);
    }

    @Override
    @SuppressWarnings("unchecked")
    public Chromosome<?> mutate(Chromosome<?> chromosome) {
        Chromosome<?> mutated = chromosome.copy();
        List<Integer> genes = (List<Integer>) mutated.getGenes();

        for (int i = 0; i < genes.size(); i++) {
            if (random.nextDouble() < mutationRate) {
                genes.set(i, 1 - genes.get(i));
            }
        }

        mutated.setFitness(null);
        return mutated;
    }
}
