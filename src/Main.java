import chromosome.Chromosome;
import chromosome.PermutationChromosome;
import examples.JSSPProblem;
import operator.crossover.CrossoverOperator;
import operator.crossover.OrderedCrossover;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String filePath = "C:\\Users\\pc\\Desktop\\Java_Projects\\genetic-algorithm-framework\\src\\big_test.txt";
        try {
            JSSPProblem jsspProblem = readProblemFromFile(filePath);

            Chromosome<?> best = jsspProblem.solve();
            System.out.println("Best chromosome found: " + best);
            System.out.println("Fitness: " + best.getFitness());

        } catch (IOException e) {
            System.err.println("Error reading JSSP input file: " + e.getMessage());
        }


    }

    private static JSSPProblem readProblemFromFile(String filePath) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

            String[] firstLine = reader.readLine().trim().split("\\s+");
            int numJobs = Integer.parseInt(firstLine[0]);
            int numMachines = Integer.parseInt(firstLine[1]);

            JSSPProblem problem = new JSSPProblem(numJobs, numMachines);

            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) continue;

                String[] parts = line.trim().split("\\s+");
                int jobNumber = Integer.parseInt(parts[0]);
                int machineNumber = Integer.parseInt(parts[1]);
                double duration = Double.parseDouble(parts[2]);

                problem.addOperation(jobNumber, machineNumber, duration);
            }

            problem.initializeOperators(); // set up chromosomeFactory, etc.
            return problem;
        }
    }
}