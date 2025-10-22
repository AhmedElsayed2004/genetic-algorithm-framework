package operator.replacement;

import chromosome.Chromosome;

import java.util.List;

public interface ReplacementStrategy {
    List<Chromosome<?>> replace(List<Chromosome<?>> population, List<Chromosome<?>> offspring);

}
