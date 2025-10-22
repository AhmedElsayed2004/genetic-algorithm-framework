package operator.selection;

import chromosome.Chromosome;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

public class TournamentSelection implements SelectionOperator {
    private int tournamentSize;
    private Random random = new Random();

    public TournamentSelection(int tournamentSize) {
        this.tournamentSize = tournamentSize;
    }

    public TournamentSelection() {
        this(3);
    }

    @Override
    public List<Chromosome<?>> select(List<Chromosome<?>> population, int numParents) {
        List<Chromosome<?>> parents = new ArrayList<>();
        for (int i = 0; i < numParents; i++) {
            List<Chromosome<?>> tournament = new ArrayList<>();
            for (int j = 0; j < tournamentSize; j++) {
                tournament.add(population.get(random.nextInt(population.size())));
            }
            Chromosome<?> winner = tournament.stream()
                    .max(Comparator.comparing(c -> c.getFitness() != null ? c.getFitness() : Double.NEGATIVE_INFINITY))
                    .orElse(tournament.getFirst());
            parents.add(winner.copy());
        }
        return parents;
    }
}