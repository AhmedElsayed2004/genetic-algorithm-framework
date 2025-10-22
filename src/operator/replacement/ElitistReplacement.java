package operator.replacement;

import chromosome.Chromosome;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static java.lang.Math.min;

public class ElitistReplacement implements ReplacementStrategy {
    private int k;

    public ElitistReplacement(int k) {
        this.k = k;
    }

    public ElitistReplacement(){
        this.k = 10;
    }

    @Override
    public List<Chromosome<?>> replace(List<Chromosome<?>> population, List<Chromosome<?>> offspring) {
        List<Chromosome<?>> newPopulation = new ArrayList<Chromosome<?>>(population);
        newPopulation.sort(Comparator.comparing(
                (Chromosome<?> c) -> c.getFitness() != null ? c.getFitness() : Double.NEGATIVE_INFINITY
        ).reversed());
        newPopulation = newPopulation.subList(0, min(k, newPopulation.size()));
        newPopulation.addAll(offspring);
        return newPopulation;
    }
}
