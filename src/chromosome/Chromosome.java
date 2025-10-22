package chromosome;

import java.util.List;

public abstract class Chromosome<T> {
    protected List<T> genes;
    protected Double fitness;
    protected boolean isFeasible;

    public Chromosome(List<T> genes) {
        this.genes = genes;
        this.fitness = null;
        this.isFeasible = true;
    }

    public abstract Chromosome<T> copy();
    public abstract void randomize();

    public List<T> getGenes() {
        return genes;
    }

    public void setGenes(List<T> genes) {
        this.genes = genes;
    }

    public Double getFitness() {
        return fitness;
    }

    public void setFitness(Double fitness) {
        this.fitness = fitness;
    }

    public boolean isFeasible() {
        return isFeasible;
    }

    public void setFeasible(boolean feasible) {
        isFeasible = feasible;
    }

    @Override
    public String toString() {
        return String.format("%s(genes=%s, fitness=%s)",
                getClass().getSimpleName(), genes, fitness);
    }
}
