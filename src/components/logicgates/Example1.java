package components.logicgates;

import java.util.Scanner;

import components.logicgates.LogicGatesKernel.Operator;

/**
 * Very simple application of logicGates.
 *
 * @author Parker Marcum
 */
public final class Example1 {

    /**
     * Private constructor.
     */
    private Example1() {
    }

    /**
     * Main method.
     *
     * @param args
     *            command line arguments
     */
    public static void main(String[] args) {

        Scanner reader = new Scanner(System.in);

        System.out.print("Enter a boolean value: ");
        String input = reader.nextLine();
        Boolean value = Boolean.parseBoolean(input);
        LogicGates lGate = new LogicGatesTree(value);
        System.out.print("Enter another boolean value: ");
        String input2 = reader.nextLine();
        Boolean value2 = Boolean.parseBoolean(input2);
        LogicGates rGate = new LogicGatesTree(value2);
        System.out.print("Enter an operator from [AND, OR, XOR, NAND, NOR]: ");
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
        LogicGates fullGate = new LogicGatesTree();
        fullGate.assemble(op, lGate, rGate);
        System.out.println("The value of this is: " + fullGate.compute());

        reader.close();
    }
}
