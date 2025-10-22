package examples;

import chromosome.Chromosome;
import chromosome.PermutationChromosome;
import core.GAConfig;
import core.GeneticAlgorithm;
import operator.crossover.OrderedCrossover;
import operator.mutation.SwapMutation;
import operator.replacement.ElitistReplacement;
import operator.selection.TournamentSelection;
import utils.Pair;

import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

import static java.util.Collections.max;

public class JSSPProblem {
    private Supplier<Chromosome<?>> chromosomeFactory;
    private Function<Chromosome<?>, Double> fitnessFunction;
    private Function<Chromosome<?>, Chromosome<?>> repairChromosomeFunction;
    private Predicate<Chromosome<?>> feasibilityFunction;

    private int numberOfJobs;
    private int numberOfMachines;

    private List<List<Pair<Integer, Double>>> scheduling;
    private List<OperationInfo> operationInfoList;

    public JSSPProblem(int numberOfJobs, int numberOfMachines) {
        this.numberOfJobs = numberOfJobs;
        this.numberOfMachines = numberOfMachines;
        scheduling = new ArrayList<>(numberOfJobs);
        for (int i = 0; i < numberOfJobs; i++) scheduling.add(new ArrayList<>());
        operationInfoList = new ArrayList<>();

    }

    public void initializeOperators() {
        int totalOperations = operationInfoList.size();

        this.repairChromosomeFunction = (chromosome) -> {
            List<Integer> genes = new ArrayList<>((List<Integer>) chromosome.getGenes());

            // Ensure operations within each job appear in correct order
            Map<Integer, List<Integer>> jobOps = new HashMap<>();
            for (int idx = 0; idx < genes.size(); idx++) {
                int opId = genes.get(idx);
                int jobNum = operationInfoList.get(opId).jobNumber;
                jobOps.computeIfAbsent(jobNum, k -> new ArrayList<>()).add(idx);
            }

            // For each job, sort operations by their natural order in scheduling
            for (List<Integer> opsindices : jobOps.values()) {
                List<Integer> toSort = new ArrayList<>(opsindices
                        .stream()
                        .map(genes::get)
                        .toList());
                Collections.sort(toSort);

                for (int i = 0; i < toSort.size(); i++) {
                    genes.set(opsindices.get(i), toSort.get(i));
                }
            }

            return new PermutationChromosome(totalOperations, genes);
        };

        this.chromosomeFactory = () ->
                this.repairChromosomeFunction.apply(new PermutationChromosome(totalOperations));

        this.feasibilityFunction = (chromosome) -> {
            List<Integer> genes = (List<Integer>) chromosome.getGenes();
            Map<Integer, Integer> lastSeenOrder = new HashMap<>();

            for (int opId : genes) {
                int job = operationInfoList.get(opId).jobNumber;
                if (lastSeenOrder.containsKey(job) && opId < lastSeenOrder.get(job)) {
                    return false;
                }
                lastSeenOrder.put(job, opId);
            }
            return true;
        };

        this.fitnessFunction = (chromosome) -> {
            List<Integer> genes = (List<Integer>) chromosome.getGenes();
            List<Double> jobs = new ArrayList<>(Collections.nCopies(this.numberOfJobs, 0.0));
            List<Double> machines = new ArrayList<>(Collections.nCopies(this.numberOfMachines, 0.0));

            for (int opId : genes) {
                int job = operationInfoList.get(opId).jobNumber;
                int machine = operationInfoList.get(opId).machineNumber;
                double workingHours = operationInfoList.get(opId).duration;
                Double lastWorking = Math.max(jobs.get(job), machines.get(machine)) + workingHours;
                jobs.set(job, lastWorking);
                machines.set(machine, lastWorking);

            }
            Double fitness = 0.0;
            for (Double j : jobs) {
                fitness = Math.max(fitness, j);
            }
            return -fitness;
        };

    }

    public Chromosome<?> solve() {
        initializeOperators();
        GeneticAlgorithm geneticAlgorithm = createGeneticAlgorithm();
        return geneticAlgorithm.run();
    }

    GeneticAlgorithm createGeneticAlgorithm() {
        GAConfig config = new GAConfig()
                .setPopulationSize(100)
                .setNumGenerations(500)
                .setNumParents(70)
                .setCrossoverProbability(0.8)
                .setMutationProbability(0.1)
                .setVerbose(true);

        return new GeneticAlgorithm(
                chromosomeFactory,
                fitnessFunction,
                repairChromosomeFunction,
                feasibilityFunction,
                new TournamentSelection(10),
                new OrderedCrossover(),
                new SwapMutation(0.2),
                new ElitistReplacement(2),
                config
        );
    }

    public void addOperation(int jobNumber, int machineNumber, Double numberOfWorkingHours) {
        scheduling.get(jobNumber).add(new Pair<>(machineNumber, numberOfWorkingHours));
        operationInfoList.add(new OperationInfo(jobNumber, machineNumber, numberOfWorkingHours));

    }

    public void addJob() {
        scheduling.add(new ArrayList<>());
        numberOfJobs++;
    }

    public void addMachine() {
        numberOfMachines++;
    }


    private static class OperationInfo {
        int jobNumber;
        int machineNumber;
        double duration;

        OperationInfo(int jobNumber, int machineNumber, double duration) {
            this.jobNumber = jobNumber;
            this.machineNumber = machineNumber;
            this.duration = duration;
        }
    }
}
