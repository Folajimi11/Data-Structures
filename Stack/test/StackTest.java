import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestTemplate;

import static org.junit.jupiter.api.Assertions.*;

public class StackTest {

   Stack stack;

   @BeforeEach
    public void setUp(){
       stack = new Stack();
   }

   @Test
    public void testThatMyStackIsEmpty_WhenICheck(){
       assertTrue(stack.isEmpty());
   }

   @Test
   public void testThatWhenIPushToMyStack_TheSizeIncreases(){
       stack.push("fuhad");
       assertEquals(1, stack.size());
   }

    @Test
    public void testThatICanPushAValue_InsideAnEmptyStack(){
        assertTrue(stack.isEmpty());
        stack.push("Fuhad");
        assertFalse(stack.isEmpty());
    }

   @Test
    public void testThatICanPeek_AndLookTheLastValueInsideMyStack(){
       assertTrue(stack.isEmpty());
       stack.push("fuhad");
       stack.push("David");
       assertEquals("David",  stack.peek());
       assertFalse(stack.isEmpty());
   }

   @Test
    public void testThatICanPushMoreThanAValueToMyStack(){
       assertTrue(stack.isEmpty());
       stack.push("Fuhad");
       stack.push("David");
       stack.push("Vision");
       assertFalse(stack.isEmpty());
   }

    @Test
    public void testThatICanPush3ValuesToMyStack_AndICanPopFromTheStack(){
        stack.push("Fuhad");
        stack.push("David");
        stack.push("Vision");
        assertEquals("Vision", stack.pop());
    }

    @Test
    public void testThat_ThatYouCanPushAndPopName(){
        assertTrue(stack.isEmpty());
        stack.push("Fuhad");
        assertFalse(stack.isEmpty());
        stack.pop();
        assertTrue(stack.isEmpty());
    }

    @Test
    public void testThatICanSearchForAValueInMyStack_UsingTheIndex(){
        stack.push("Fuhad");
        stack.push("David");
        stack.push("Vision");

        assertEquals("Vision",stack.searchAtIndex(2));
    }

    @Test
    public void testThatICanSearchForTheIndexOfAValue_InMyStack(){
        stack.push("Fuhad");
        stack.push("David");
        stack.push("Vision");
        assertEquals(1, stack.indexOf("David"));
    }

}