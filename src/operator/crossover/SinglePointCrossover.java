package operator.crossover;

import chromosome.Chromosome;
import utils.Pair;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SinglePointCrossover implements CrossoverOperator {
    private Random random = new Random();

    @Override
    public Pair<Chromosome<?>, Chromosome<?>> crossover(Chromosome<?> parent1, Chromosome<?> parent2) {
        Chromosome<?> child1 = parent1.copy();
        Chromosome<?> child2 = parent2.copy();

        List<?> genes1 = (List<?>) child1.getGenes();
        List<?> genes2 = (List<?>) child2.getGenes();

        if (genes1.size() < 2) {
            return new Pair<>(parent1.copy(), parent2.copy());
        }

        int point = random.nextInt(genes1.size() - 1) + 1;


        for (int i = point; i < genes1.size(); i++) {
            Object temp = genes1.get(i);
            ((List<Object>) genes1).set(i, genes2.get(i));
            ((List<Object>) genes2).set(i, temp);
        }
        child1.setFitness(null);
        child2.setFitness(null);

        return new Pair<>(child1, child2);
    }
}
