package operator.selection;

import chromosome.Chromosome;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

class RouletteWheelSelection implements SelectionOperator {
    private Random random = new Random();

    @Override
    public List<Chromosome<?>> select(List<Chromosome<?>> population, int numParents) {
        // Handle negative fitness values by shifting
        double minFitness = population.stream()
                .mapToDouble(c -> c.getFitness() != null ? c.getFitness() : 0.0)
                .min().orElse(0.0);

        List<Double> adjustedFitness = new ArrayList<>();
        for (Chromosome<?> ind : population) {
            double fit = ind.getFitness() != null ? ind.getFitness() : 0.0;
            adjustedFitness.add(minFitness < 0 ? fit - minFitness + 1 : fit);
        }

        double totalFitness = adjustedFitness.stream().mapToDouble(Double::doubleValue).sum();
        if (totalFitness == 0) {
            List<Chromosome<?>> parents = new ArrayList<>();
            for (int i = 0; i < numParents; i++) {
                parents.add(population.get(random.nextInt(population.size())).copy());
            }
            return parents;
        }

        List<Chromosome<?>> parents = new ArrayList<>();
        for (int i = 0; i < numParents; i++) {
            double randValue = random.nextDouble() * totalFitness;
            double cumSum = 0;
            for (int j = 0; j < population.size(); j++) {
                cumSum += adjustedFitness.get(j);
                if (cumSum >= randValue) {
                    parents.add(population.get(j).copy());
                    break;
                }
            }
        }
        return parents;
    }
}