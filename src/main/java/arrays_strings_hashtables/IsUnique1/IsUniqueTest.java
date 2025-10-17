package arrays_strings_hashtables.IsUnique1;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class IsUniqueTest {

    @Test
    public void isUniqueTest(){
        assertTrue(IsUniqueOptimo.IsUniqueOptimized("abcde"));
        assertTrue(IsUniqueOptimo.IsUniqueOptimized("abaaacde"));
        assertFalse(IsUniqueOptimo.IsUniqueOptimized("adcbed"));
    }
}
