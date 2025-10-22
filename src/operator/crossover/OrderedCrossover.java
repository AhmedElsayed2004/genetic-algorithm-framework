package operator.crossover;

import chromosome.Chromosome;
import utils.Pair;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class OrderedCrossover implements CrossoverOperator {
    private Random random = new Random();

    @Override
    public Pair<Chromosome<?>, Chromosome<?>> crossover(Chromosome<?> parent1, Chromosome<?> parent2) {
        Chromosome<?> child1 = parent1.copy();
        Chromosome<?> child2 = parent2.copy();

        List<Integer> genes1 = (List<Integer>) child1.getGenes();
        List<Integer> genes2 = (List<Integer>) child2.getGenes();
        int size = genes1.size();

        if (size < 3) {
            return new Pair<>(child1, child2);
        }

        int point1 = random.nextInt(size);
        int point2 = random.nextInt(size);
        if (point1 > point2) {
            int temp = point1;
            point1 = point2;
            point2 = temp;
        }


        // Copy segment
        for (int i = 0; i < size; i++) {
            if (i < point1 || i > point2) {
                genes1.set(i, -1);
                genes2.set(i, -1);
            }

        }

        // Fill remaining
        fillRemaining(genes1, (List<Integer>) parent2.getGenes(), point2, size);
        fillRemaining(genes2, (List<Integer>) parent1.getGenes(), point2, size);

        child1.setFitness(null);
        child2.setFitness(null);

        return new Pair<>(child1, child2);
    }

    private void fillRemaining(List<Integer> child, List<Integer> parent, int start, int size) {
        int childIdx = start;
        int parentIdx = start;

        while (child.contains(-1)) {
            if (!child.contains(parent.get(parentIdx))) {
                child.set(childIdx, parent.get(parentIdx));
                childIdx++;
                if (childIdx >= size) childIdx %= size;
            }
            parentIdx++;
            if (parentIdx >= size) parentIdx %= size;
        }
    }
}
