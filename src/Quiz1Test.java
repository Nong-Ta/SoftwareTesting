import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class Quiz1Test {

    @Test
    public void test01() {
        Quiz1 obj = new Quiz1();
        assertEquals("NORMAL", obj.formulaTwo(100, 70));
    }
}