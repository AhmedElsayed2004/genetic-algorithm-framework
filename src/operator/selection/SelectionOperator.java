package operator.selection;

import chromosome.Chromosome;

import java.util.List;

public interface SelectionOperator {
    List<Chromosome<?>> select(List<Chromosome<?>> population, int numParents);
}