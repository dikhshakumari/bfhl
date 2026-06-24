package com.dikhsha.bfhl;

import com.dikhsha.bfhl.dto.ApiRequest;
import com.dikhsha.bfhl.dto.ApiResponse;
import com.dikhsha.bfhl.service.impl.BfhlServiceImpl;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BfhlServiceTest {

    private BfhlServiceImpl service = new BfhlServiceImpl();

    @Test
    public void testExampleA() {
        // Input: ["a", "1", "334", "4", "R", "$"]
        ApiRequest request = new ApiRequest(new String[]{"a", "1", "334", "4", "R", "$"});
        ApiResponse response = service.processArray(request);

        assertTrue(response.isSuccess());
        assertEquals("dikhsha_kumari_25102004", response.getUserId());
        assertEquals("1", response.getOddNumbers().get(0));
        assertEquals(2, response.getEvenNumbers().size());
        assertEquals("339", response.getSum());
        assertEquals("Ra", response.getConcatString());
    }

    @Test
    public void testExampleB() {
        // Input: ["2", "a", "y", "4", "&", "-", "*", "5", "92", "b"]
        ApiRequest request = new ApiRequest(new String[]{"2", "a", "y", "4", "&", "-", "*", "5", "92", "b"});
        ApiResponse response = service.processArray(request);

        assertTrue(response.isSuccess());
        assertEquals("5", response.getOddNumbers().get(0));
        assertEquals(3, response.getEvenNumbers().size());
        assertEquals("103", response.getSum());
        assertEquals("ByA", response.getConcatString());
    }

    @Test
    public void testExampleC() {
        // Input: ["A", "ABCD", "DOE"]
        ApiRequest request = new ApiRequest(new String[]{"A", "ABCD", "DOE"});
        ApiResponse response = service.processArray(request);

        assertTrue(response.isSuccess());
        assertTrue(response.getOddNumbers().isEmpty());
        assertTrue(response.getEvenNumbers().isEmpty());
        assertEquals("0", response.getSum());
        assertEquals("EoDdCbAa", response.getConcatString());
    }
}
