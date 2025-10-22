package operator.mutation;

import chromosome.Chromosome;

public interface MutationOperator {
    Chromosome<?> mutate(Chromosome<?> chromosome);

}
