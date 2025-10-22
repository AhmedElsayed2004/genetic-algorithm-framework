package operator.mutation;

import chromosome.Chromosome;

import java.util.List;
import java.util.Random;

public class SwapMutation implements MutationOperator {
    private double mutationRate;
    private Random random = new Random();

    public SwapMutation(double mutationRate) {
        this.mutationRate = mutationRate;
    }

    public SwapMutation() {
        this(0.2);
    }

    @Override
    public Chromosome<?> mutate(Chromosome<?> chromosome) {
        if (random.nextDouble() > mutationRate) {
            return chromosome.copy();
        }

        Chromosome<?> mutated = chromosome.copy();
        List<Integer> genes = (List<Integer>) mutated.getGenes();

        if (genes.size() < 2) return mutated;

        int idx1 = random.nextInt(genes.size());
        int idx2 = random.nextInt(genes.size());

        Integer temp = genes.get(idx1);
        genes.set(idx1, genes.get(idx2));
        genes.set(idx2, temp);

        mutated.setFitness(null);
        return mutated;
    }
}
