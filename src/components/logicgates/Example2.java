package components.logicgates;

import java.util.Scanner;

import components.logicgates.LogicGatesKernel.Operator;

/**
 * More advanced application of Logic Gates.
 *
 * @author Parker Marcum
 */
public final class Example2 {

    /**
     * Private constructor.
     */
    private Example2() {
    }

    /**
     * Recursive method for creating tree.
     *
     * @param inputNeeded
     * @param reader
     * @return logicGates tree
     */
    public static LogicGates makeTree(double inputNeeded, Scanner reader) {

        LogicGates gate = null;
        double inputs = inputNeeded;
        if (inputNeeded > 2) {
            inputs -= 2;
            LogicGates leftGate = makeTree(inputs, reader);
            inputs -= 2;
            LogicGates rightGate = makeTree(inputs, reader);
            System.out.print("Enter an operator [AND, OR, XOR, NAND, NOR]: ");
            String opString = reader.nextLine();
            Operator op = null;
            if (opString.equals("AND")) {
                op = Operator.AND;
            } else if (opString.equals("OR")) {
                op = Operator.OR;
            } else if (opString.equals("XOR")) {
                op = Operator.XOR;
            } else if (opString.equals("NAND")) {
                op = Operator.NAND;
            } else {
                op = Operator.NOR;
            }
            gate = new LogicGatesTree();
            gate.assemble(op, leftGate, rightGate);
        } else {
            System.out.print("Enter a boolean: ");
            String boolStr = reader.nextLine();
            Boolean bool = Boolean.parseBoolean(boolStr);
            gate = new LogicGatesTree(bool);
        }

        return gate;
    }

    /**
     * Main method.
     *
     * @param args
     *            command line arguments
     */
    public static void main(String[] args) {

        Scanner reader = new Scanner(System.in);
        System.out.println("How tall of a logic tree do you want?");
        String treeHTString = reader.nextLine();
        int treeHT = Integer.parseInt(treeHTString);
        final double inputNeeded = Math.pow(2, treeHT);
        LogicGates tree = makeTree(inputNeeded, reader);
        Boolean finalValue = tree.compute();
        System.out
                .println("The final value of your logic tree is " + finalValue);

        reader.close();
    }
}
