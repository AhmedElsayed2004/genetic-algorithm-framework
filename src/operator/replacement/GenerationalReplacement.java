package operator.replacement;

import chromosome.Chromosome;

import java.util.List;

public class GenerationalReplacement implements ReplacementStrategy{
    @Override
    public List<Chromosome<?>> replace(List<Chromosome<?>> population, List<Chromosome<?>> offspring) {
        return offspring;
    }
}
