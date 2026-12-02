import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ArrayListTest {
    private ArrayList names;
    @BeforeEach
    public void startWith() {
        names = new ArrayList();
    }
    @Test
    public void testThat_NewListIsEmpty() {
        assertTrue(names.isEmpty());
        assertEquals(0, names.size());
    }

    @Test
    public void testThat_YouCanAddAName() {
        names.add("Ademide");
        assertFalse(names.isEmpty());
        assertEquals(1, names.size());
        assertEquals("Ademide", names.get(0));
    }

    @Test
    public void testThat_NamesStayInTheOrderTheyWereAdded() {
        names.add("Ademide");
        names.add("Lademi");
        names.add("Raman");
        assertEquals("Ademide", names.get(0));
        assertEquals("Lademi", names.get(1));
        assertEquals("Raman", names.get(2));
    }

    @Test
    public void testThat_YouCanAddMoreThanFourValues() {
        String[] letters = {"Ade", "Bole", "Cole", "David", "Efe", "Fola"};

        for (int index = 0; index < letters.length; index++) {
            names.add(letters[index]);
        }

        assertEquals(6, names.size());
        assertEquals("Ade", names.get(0));
        assertEquals("Fola", names.get(5));
    }

    @Test
    public void testThat_GetWithInvalidIndexThrows() {
        assertThrows(IndexOutOfBoundsException.class, () -> names.get(0));
        names.add("Ademide");
        assertThrows(IndexOutOfBoundsException.class, () -> names.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> names.get(1));
    }
    @Test
    public void testThat_AddAtIndexShiftsLaterNamesToTheRight() {
        names.add("Ade");
        names.add("Cole");
        names.add(1, "Bola");
        assertEquals(3, names.size());
        assertEquals("Ade", names.get(0));
        assertEquals("Bola", names.get(1));
        assertEquals("Cole", names.get(2));
    }
    @Test
    public void testThat_AddAtIndexEqualToSizeAppends() {
        names.add("Ade");
        names.add(1, "Bola");
        assertEquals("Bola", names.get(1));
    }

    @Test
    public void testThat_AddAtIndexWorksWhenTheArrayIsAlreadyFull() {
        names.add("Ade");
        names.add("Bole");
        names.add("Cole");
        names.add("David");
        names.add(0, "Zoe");
        assertEquals(5, names.size());
        assertEquals("Zoe", names.get(0));
        assertEquals("David", names.get(4));
    }

    @Test
    public void testThat_RemovedSlotCannotBeReadAnymore() {
        names.add("Ade");
        names.remove(0);
        assertThrows(IndexOutOfBoundsException.class, () -> names.get(0));
    }

    @Test
    public void testThat_IndexOfAndContainsFindNames() {
        names.add("Ademide");
        names.add("Tolani");
        assertEquals(1, names.indexOf("Tolani"));
        assertEquals(-1, names.indexOf("Tade"));
        assertTrue(names.contains("Ademide"));
        assertFalse(names.contains("Tade"));
    }

    @Test
    public void testThat_ListAllowsDuplicatesAndNull() {
        names.add(null);
        names.add("Ade");
        names.add("Ade");
        assertEquals(3, names.size());
        assertTrue(names.contains(null));
        assertEquals(1, names.indexOf("Ade"));
    }
}