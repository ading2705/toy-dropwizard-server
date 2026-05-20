import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestHello {

    @Test
    public void testFoo() {
        int result = 5 + 5 * 2;
        assertEquals(result, 15);
    }


    @Test
    public void testBar(){
        int lab = 1 + 1;
        assertEquals(lab, 2);
    }
}