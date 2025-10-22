package core;

import chromosome.Chromosome;
import operator.crossover.CrossoverOperator;
import operator.crossover.SinglePointCrossover;
import operator.mutation.BitFlipMutation;
import operator.mutation.MutationOperator;
import operator.replacement.ElitistReplacement;
import operator.replacement.ReplacementStrategy;
import operator.selection.SelectionOperator;
import operator.selection.TournamentSelection;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

import utils.Pair;


public class GeneticAlgorithm {
    private Supplier<Chromosome<?>> chromosomeFactory;
    private Function<Chromosome<?>, Double> fitnessFunction;
    private Function<Chromosome<?>, Chromosome<?>> repairChromosomeFunction;
    private Predicate<Chromosome<?>> feasibilityFunction;

    private SelectionOperator selectionOperator;
    private CrossoverOperator crossoverOperator;
    private MutationOperator mutationOperator;
    private ReplacementStrategy replacementStrategy;
    private GAConfig config;

    // Statistics
    private Chromosome<?> bestChromosome;
    private List<Double> bestFitnessHistory;
    private List<Chromosome<?>> population;
    private Random random;

    public GeneticAlgorithm(
            Supplier<Chromosome<?>> chromosomeFactory,
            Function<Chromosome<?>, Double> fitnessFunction,
            Function<Chromosome<?>, Chromosome<?>> repairChromosomeFunction,
            Predicate<Chromosome<?>> feasibilityFunction,
            SelectionOperator selectionOperator,
            CrossoverOperator crossoverOperator,
            MutationOperator mutationOperator,
            ReplacementStrategy replacementStrategy,
            GAConfig config
    ) {
        this.chromosomeFactory = chromosomeFactory;
        this.fitnessFunction = fitnessFunction;
        this.repairChromosomeFunction = repairChromosomeFunction;
        this.feasibilityFunction = feasibilityFunction;

        // Set default operators if not provided
        this.selectionOperator = selectionOperator;
        this.crossoverOperator = crossoverOperator;
        this.mutationOperator = mutationOperator;
        this.replacementStrategy = replacementStrategy;

        this.config = config;

        this.bestFitnessHistory = new ArrayList<>();
        this.population = new ArrayList<>();
        this.random = new Random();
    }


    public void initializePopulation() {
        population.clear();
        for (int i = 0; i < config.getPopulationSize(); i++) {
            Chromosome<?> chromosome = chromosomeFactory.get();
            chromosome.setFeasible(feasibilityFunction.test(chromosome));
            population.add(chromosome);
        }
    }


    public void evaluatePopulation() {
        for (Chromosome<?> chromosome : population) {
            chromosome.setFitness(fitnessFunction.apply(chromosome));
            chromosome.setFeasible(feasibilityFunction.test(chromosome));
        }
    }


    public Chromosome<?> repairChromosome(Chromosome<?> chromosome) {
        Chromosome<?> repairedChromosome = repairChromosomeFunction.apply(chromosome);
        repairedChromosome.setFitness(fitnessFunction.apply(repairedChromosome));
        repairedChromosome.setFeasible(feasibilityFunction.test(repairedChromosome));
        return repairedChromosome;
    }


    public Chromosome<?> run() {
        // Initialize
        initializePopulation();
        evaluatePopulation();

        bestChromosome = population.stream()
                .max(Comparator.comparing(Chromosome::getFitness))
                .orElse(population.getFirst());

        for (int generation = 0; generation < config.getNumGenerations(); generation++) {

            // Selection
            List<Chromosome<?>> parents = selectionOperator.select(population, config.getNumParents());

            // Generate offspring
            List<Chromosome<?>> offspring = new ArrayList<>();
            for (int i = 0; i < parents.size() - 1; i += 2) {
                Chromosome<?> parent1 = parents.get(i);
                Chromosome<?> parent2 = parents.get(i + 1);

                Chromosome<?> child1, child2;

                // Crossover
                if (random.nextDouble() < config.getCrossoverProbability()) {
                    Pair<Chromosome<?>, Chromosome<?>> children = crossoverOperator.crossover(parent1, parent2);
                    child1 = children.getFirst();
                    child2 = children.getSecond();
                } else {
                    child1 = parent1.copy();
                    child2 = parent2.copy();
                }

                // Mutation
                if (random.nextDouble() < config.getMutationProbability()) {
                    child1 = mutationOperator.mutate(child1);
                }
                if (random.nextDouble() < config.getMutationProbability()) {
                    child2 = mutationOperator.mutate(child2);
                }

                offspring.add(child1);
                offspring.add(child2);
            }

            // Evaluate offspring
            for (int i = 0; i < offspring.size(); i++) {
                Chromosome<?> child = offspring.get(i);

                child.setFeasible(feasibilityFunction.test(child));
                if (!child.isFeasible()) {
                    Chromosome<?> repairedChromosome = repairChromosome(child);
                    offspring.set(i, repairedChromosome.copy());
                }
            }


            // Replacement
            population = replacementStrategy.replace(population, offspring);
            evaluatePopulation();


            // Update best
            Chromosome<?> currentBest = population.stream()
                    .max(Comparator.comparing(Chromosome::getFitness))
                    .orElse(population.getFirst());

            if (currentBest.getFitness() > bestChromosome.getFitness()) {
                bestChromosome = currentBest.copy();
            }

            bestFitnessHistory.add(bestChromosome.getFitness());
            double avgFitness = population.stream()
                    .mapToDouble(Chromosome::getFitness)
                    .average()
                    .orElse(0.0);

            // Verbose output
            if (config.isVerbose() && generation % 10 == 0) {
                System.out.printf("Generation %d: Best=%.4f, Avg=%.4f%n",
                        generation, -bestChromosome.getFitness(), -avgFitness);
            }
        }

        return bestChromosome;
    }


    // Getters
    public Chromosome<?> getBestChromosome() {
        return bestChromosome;
    }

    public List<Double> getBestFitnessHistory() {
        return bestFitnessHistory;
    }

    public List<Chromosome<?>> getPopulation() {
        return population;
    }
}
