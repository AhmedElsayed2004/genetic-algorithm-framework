package core;

public class GAConfig {
    private int populationSize;
    private int numGenerations;
    private int numParents;
    private double crossoverProbability;
    private double mutationProbability;
    private int tournamentSize;
    private int eliteSize;
    private boolean verbose;

    public GAConfig() {
        // Default values
        this.populationSize = 100;
        this.numGenerations = 100;
        this.numParents = 50;
        this.crossoverProbability = 0.8;
        this.mutationProbability = 0.1;
        this.tournamentSize = 3;
        this.eliteSize = 2;
        this.verbose = true;
    }

    public GAConfig setPopulationSize(int populationSize) {
        this.populationSize = populationSize;
        return this;
    }

    public GAConfig setNumGenerations(int numGenerations) {
        this.numGenerations = numGenerations;
        return this;
    }

    public GAConfig setNumParents(int numParents) {
        this.numParents = numParents;
        return this;
    }

    public GAConfig setCrossoverProbability(double crossoverProbability) {
        this.crossoverProbability = crossoverProbability;
        return this;
    }

    public GAConfig setMutationProbability(double mutationProbability) {
        this.mutationProbability = mutationProbability;
        return this;
    }

    public GAConfig setTournamentSize(int tournamentSize) {
        this.tournamentSize = tournamentSize;
        return this;
    }

    public GAConfig setEliteSize(int eliteSize) {
        this.eliteSize = eliteSize;
        return this;
    }

    public GAConfig setVerbose(boolean verbose) {
        this.verbose = verbose;
        return this;
    }

    public int getPopulationSize() { return populationSize; }
    public int getNumGenerations() { return numGenerations; }
    public int getNumParents() { return numParents; }
    public double getCrossoverProbability() { return crossoverProbability; }
    public double getMutationProbability() { return mutationProbability; }
    public int getTournamentSize() { return tournamentSize; }
    public int getEliteSize() { return eliteSize; }
    public boolean isVerbose() { return verbose; }
}
