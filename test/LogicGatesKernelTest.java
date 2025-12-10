import static org.junit.Assert.assertEquals;

import org.junit.Test;

import components.logicgates.LogicGates;
import components.logicgates.LogicGatesKernel.Operator;
import components.logicgates.LogicGatesTree;

/**
 * Junit testing of LogicGates kernel methods.
 *
 * @author Parker Marcum
 */
public abstract class LogicGatesKernelTest {

    /**
     * Tests implementation of newInstance method.
     */
    @Test
    public final void testNewInstance() {
        LogicGates lGate = new LogicGatesTree();
        LogicGates lGateCopy = lGate.newInstance();

        assertEquals(lGate, lGateCopy);
    }

    /**
     * Tests implementation of assemble method.
     */
    @Test
    public final void testAssemble() {
        LogicGates leftSide = new LogicGatesTree(true);
        LogicGates rightSide = new LogicGatesTree(false);
        LogicGates lGate = new LogicGatesTree();
        lGate.assemble(Operator.AND, leftSide, rightSide);

        LogicGates leftSide2 = new LogicGatesTree(true);
        LogicGates rightSide2 = new LogicGatesTree(false);
        LogicGates lGate2 = new LogicGatesTree();
        lGate2.assemble(Operator.AND, leftSide2, rightSide2);

        assertEquals(lGate2, lGate);
    }

    /**
     * Tests implementation of disassemble method.
     */
    @Test
    public final void testDisassemble() {
        LogicGates leftSide = new LogicGatesTree(true);
        LogicGates rightSide = new LogicGatesTree(false);
        LogicGates lGate = new LogicGatesTree();
        lGate.assemble(Operator.AND, leftSide, rightSide);
        lGate.disassemble(leftSide, rightSide);

        LogicGates lGate2 = lGate.newInstance();

        assertEquals(lGate2, lGate);
    }

    /**
     * Tests implementation of compute method.
     */
    @Test
    public final void testCompute() {
        LogicGates leftSide = new LogicGatesTree(true);
        LogicGates rightSide = new LogicGatesTree(false);
        LogicGates lGate = new LogicGatesTree();
        LogicGates leftSide2 = new LogicGatesTree(true);
        LogicGates rightSide2 = new LogicGatesTree(false);
        LogicGates rGate = new LogicGatesTree();
        lGate.assemble(Operator.AND, leftSide, rightSide);
        rGate.assemble(Operator.XOR, leftSide2, rightSide2);
        LogicGates gate = new LogicGatesTree();
        gate.assemble(Operator.OR, lGate, rGate);

        boolean correctAns = true;

        assertEquals(correctAns, gate.compute());
    }

    /**
     * Tests implementation of size method.
     */
    @Test
    public final void testSize() {
        LogicGates leftSide = new LogicGatesTree(true);
        LogicGates rightSide = new LogicGatesTree(false);
        LogicGates gate = new LogicGatesTree();
        gate.assemble(Operator.AND, leftSide, rightSide);

        final int expected = 3;
        assertEquals(expected, gate.size());
    }

    /**
     * Tests implementation of height method.
     */
    @Test
    public final void testHeight() {
        LogicGates leftSide = new LogicGatesTree(true);
        LogicGates rightSide = new LogicGatesTree(false);
        LogicGates gate = new LogicGatesTree();
        gate.assemble(Operator.AND, leftSide, rightSide);

        final int expected = 2;
        assertEquals(expected, gate.size());
    }
}
