package operator.replacement;

import chromosome.Chromosome;

import java.util.ArrayList;
import java.util.List;

public class SteadyStateReplacement implements ReplacementStrategy {
    private List<Chromosome<?>> selectedChromosomes;

    public SteadyStateReplacement(List<Chromosome<?>> selectedChromosomes) {
        this.selectedChromosomes = selectedChromosomes;
    }

    @Override
    public List<Chromosome<?>> replace(List<Chromosome<?>> population, List<Chromosome<?>> offspring) {
        List<Chromosome<?>> newPopulation = new ArrayList<Chromosome<?>>();
        for (Chromosome<?> chromosome : population) {
            if (!selectedChromosomes.contains(chromosome))
                newPopulation.add(chromosome);
        }
        newPopulation.addAll(offspring);
        return newPopulation;
    }
}
