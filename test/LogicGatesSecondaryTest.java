import static org.junit.Assert.assertEquals;

import org.junit.Test;

import components.logicgates.LogicGates;
import components.logicgates.LogicGatesKernel.Operator;
import components.logicgates.LogicGatesTree;

/**
 * Junit testing of LogicGates secondary methods.
 *
 * @author Parker Marcum
 */
public abstract class LogicGatesSecondaryTest {

    /**
     * Tests implementation of toString method.
     */
    @Test
    public final void testToString() {
        LogicGates gate = new LogicGatesTree();
        LogicGates leftGate = new LogicGatesTree(false);
        LogicGates rightGate = new LogicGatesTree(true);
        gate.assemble(Operator.AND, leftGate, rightGate);

        String expected = "(false, AND, true)";
        assertEquals(expected, gate.toString());
    }

    /**
     * Tests implementation of equals method.
     */
    @Test
    public final void testEquals() {
        LogicGates gate = new LogicGatesTree();
        LogicGates gateCopy = gate.newInstance();

        assertEquals(true, gate.equals(gateCopy));
    }

    /**
     * Tests implementation of hashCode method.
     */
    @Test
    public final void testHashCode() {
        LogicGates gate = new LogicGatesTree(false);
        LogicGates gateCopy = new LogicGatesTree(false);

        assertEquals(gate.hashCode(), gateCopy.hashCode());
    }

    /**
     * Tests implementation of operator method.
     */
    @Test
    public final void testOperator() {
        LogicGates leftSide = new LogicGatesTree(true);
        LogicGates rightSide = new LogicGatesTree(false);
        LogicGates gate = new LogicGatesTree();
        gate.assemble(Operator.AND, leftSide, rightSide);

        assertEquals(Operator.AND, gate.operator());
    }

    /**
     * Tests implementation of replaceOperator method.
     */
    @Test
    public final void testReplaceOperator() {
        LogicGates leftSide = new LogicGatesTree(true);
        LogicGates rightSide = new LogicGatesTree(false);
        LogicGates gate = new LogicGatesTree();
        gate.assemble(Operator.AND, leftSide, rightSide);
        Operator op = gate.replaceOperator(Operator.OR);

        assertEquals(Operator.AND, op);
        assertEquals(Operator.OR, gate.operator());
    }

    /**
     * Tests implementation of replaceInput method.
     */
    @Test
    public final void testReplaceInput() {
        LogicGates leftSide = new LogicGatesTree(true);
        LogicGates rightSide = new LogicGatesTree(false);
        LogicGates gate = new LogicGatesTree();
        gate.assemble(Operator.AND, leftSide, rightSide);
        LogicGates newRight = new LogicGatesTree(true);

        LogicGates oldRight = gate.replaceInput(newRight, false);

        assertEquals(false, oldRight.compute());
        assertEquals(true, gate.compute());
    }
}
