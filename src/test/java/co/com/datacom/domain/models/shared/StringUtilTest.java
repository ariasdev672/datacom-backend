package co.com.datacom.domain.models.shared;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StringUtilTest {
    
    @Test
    void shouldReturnTrueWhenStringIsNull() {
        assertTrue(StringUtil.isEmpty((String) null));
    }
    
    @Test
    void shouldReturnTrueWhenStringIsEmpty() {
        assertTrue(StringUtil.isEmpty(""));
    }
    
    @Test
    void shouldReturnFalseWhenStringIsValid() {
        assertFalse(StringUtil.isEmpty("valid"));
    }
    
    @Test
    void shouldReturnTrueWhenAnyStringIsNull() {
        assertTrue(StringUtil.isEmpty("valid", null, "another"));
    }
    
    @Test
    void shouldReturnTrueWhenAnyStringIsEmpty() {
        assertTrue(StringUtil.isEmpty("valid", "", "another"));
    }
    
    @Test
    void shouldReturnFalseWhenAllStringsAreValid() {
        assertFalse(StringUtil.isEmpty("valid", "another", "third"));
    }
} 