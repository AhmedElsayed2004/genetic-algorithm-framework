package operator.crossover;

import chromosome.Chromosome;
import utils.Pair;

public interface CrossoverOperator {
    Pair<Chromosome<?>, Chromosome<?>> crossover(Chromosome<?> parent1, Chromosome<?> parent2);

}
